package com.github.ilovegamecoding.intellijcodexp.collection

import com.github.ilovegamecoding.intellijcodexp.CodeXPBundle
import com.github.ilovegamecoding.intellijcodexp.domain.CodeXPGrowthPolicy
import com.github.ilovegamecoding.intellijcodexp.domain.collection.CollectionKind
import com.github.ilovegamecoding.intellijcodexp.domain.collection.CollectionOutcome
import com.github.ilovegamecoding.intellijcodexp.enums.Event
import com.github.ilovegamecoding.intellijcodexp.models.CodeXPState
import com.github.ilovegamecoding.intellijcodexp.presentation.collection.CodeXPCollectionPanel
import com.github.ilovegamecoding.intellijcodexp.presentation.collection.CollectionDisplaySnapshot
import com.github.ilovegamecoding.intellijcodexp.presentation.collection.CollectionFilter
import com.github.ilovegamecoding.intellijcodexp.presentation.dashboard.CodeXPDashboardController
import com.github.ilovegamecoding.intellijcodexp.presentation.dashboard.CodeXPDashboardPanel
import com.github.ilovegamecoding.intellijcodexp.services.CodeXPCollectionCoordinator
import com.github.ilovegamecoding.intellijcodexp.services.CodeXPService
import com.github.ilovegamecoding.intellijcodexp.services.FileCollectionPersistence
import com.github.ilovegamecoding.intellijcodexp.services.MemoryCollectionPersistence
import com.intellij.openapi.util.Disposer
import com.intellij.openapi.util.JDOMUtil
import com.intellij.testFramework.fixtures.BasePlatformTestCase
import com.intellij.util.xmlb.XmlSerializer
import java.awt.Component
import java.awt.Container
import java.io.IOException
import java.nio.file.Files
import javax.swing.JButton
import javax.swing.JTextArea
import javax.swing.KeyStroke

class CollectionMarkAllTest : BasePlatformTestCase() {
    fun testRealLegacyBatchCommitsOnceAndSurvivesReloadWithoutChangingRewards() {
        val legacyXml = javaClass.getResource("/upgrade/v2.2.0/codexp-2.2.0-legacy175.xml")!!.readText()
        val legacy = XmlSerializer.deserialize(JDOMUtil.load(legacyXml).getChild("component"), CodeXPState::class.java)
        val directory = Files.createTempDirectory("codexp-mark-all")
        var writes = 0
        val storage = FileCollectionPersistence(directory) { writes++ }
        val coordinator = CodeXPCollectionCoordinator(storage)
        val profile = coordinator.load(legacy)
        val seal = coordinator.snapshot().entries.first { it.owned && it.kind == CollectionKind.CREST }
        coordinator.equip(coordinator.snapshot().session, seal.kind, seal.id)
        val before = coordinator.snapshot()
        val record = storage.load()!!
        assertTrue(before.unseenCount >= 2)
        assertNotNull(before.migrationNotice)
        writes = 0
        assertEquals(CollectionOutcome.APPLIED, coordinator.acknowledgeAll(before.session, before.unseenIds()).outcome)
        assertEquals(1, writes)
        val after = storage.load()!!
        assertEquals(record.collection.copy(unseenIds = mutableSetOf()), after.collection)
        assertEquals(record.checkpoint.xp, after.checkpoint.xp)
        assertEquals(record.migration, after.migration)
        assertEquals(CollectionOutcome.UNCHANGED, coordinator.acknowledgeAll(before.session, before.unseenIds()).outcome)
        assertEquals(1, writes)
        val restarted = CodeXPCollectionCoordinator(FileCollectionPersistence(directory))
        restarted.load(profile)
        assertEquals(0, restarted.snapshot().unseenCount)
        assertEquals(before.migrationNotice, restarted.snapshot().migrationNotice)
    }

    fun testKeyboardBatchKeepsSearchFilterAndSelectionAndUpdatesBothDashboardViews() {
        val service = CodeXPService(MemoryCollectionPersistence())
        val scope = Disposer.newDisposable()
        try {
            service.loadState(CollectionProductFixtures.profile(175, 310))
            val first = CodeXPDashboardPanel { false }
            val second = CodeXPDashboardPanel { false }
            val panel = CodeXPCollectionPanel(service)
            Disposer.register(scope, panel)
            CodeXPDashboardController(service, first, scope, panel::apply).apply {
                isCollectionVisible = { true }
                initialize()
            }
            CodeXPDashboardController(service, second, scope).initialize()
            first.visibilityChanged(true)
            second.visibilityChanged(true)
            val seal = service.collectionSnapshot().entries.first { it.owned }
            panel.search.text = seal.name
            panel.filter.selectedItem = CollectionFilter.OWNED
            panel.grid.selectedIndex = 0
            assertTrue(service.collectionSnapshot().entries.any { it.kind == CollectionKind.TITLE && it.unseen })
            assertTrue(first.newCollectionButton.isVisible && second.newCollectionButton.isVisible)
            assertTrue(panel.markAll.isFocusable)
            for (stroke in listOf("pressed ENTER", "released ENTER")) {
                val action = panel.markAll.getInputMap(javax.swing.JComponent.WHEN_FOCUSED).get(KeyStroke.getKeyStroke(stroke))
                panel.markAll.actionMap
                    .get(action)
                    .actionPerformed(java.awt.event.ActionEvent(panel.markAll, 0, stroke))
            }
            assertEquals(0, service.collectionSnapshot().unseenCount)
            assertFalse(first.newCollectionButton.isVisible || second.newCollectionButton.isVisible || panel.markAll.isVisible)
            assertTrue(panel.crestTab.isSelected)
            assertEquals(seal.name, panel.search.text)
            assertEquals(CollectionFilter.OWNED, panel.filter.selectedItem)
            assertEquals(seal.id, panel.grid.selectedValue.id)
            assertTrue(messages(panel).contains(CodeXPBundle.message("collection.mark.all.done")))
        } finally {
            Disposer.dispose(scope)
            Disposer.dispose(service)
        }
    }

    fun testBatchUsesRenderedIdsAndAnotherUnlockRestoresTheBadge() {
        val service = CodeXPService(MemoryCollectionPersistence())
        val panel = CodeXPCollectionPanel(service)
        val dashboard = CodeXPDashboardPanel { false }
        try {
            service.loadState(CodeXPState())
            panel.apply(service.collectionSnapshot())
            assertFalse(panel.markAll.isVisible)
            reach(service, 5)
            val two = service.collectionSnapshot()
            assertEquals(2, two.unseenCount)
            panel.apply(two.copy(readOnly = true))
            assertFalse(panel.markAll.isVisible)
            panel.apply(two)
            assertTrue(panel.markAll.isVisible)
            reach(service, 10)
            panel.markAll.doClick(0)
            val remaining = service.collectionSnapshot()
            assertEquals(setOf("crest.wings.level"), remaining.unseenIds())
            assertFalse(panel.markAll.isVisible)
            dashboard.applyCollection(remaining)
            assertEquals(CodeXPBundle.message("collection.new.count", "1"), dashboard.newCollectionButton.text)
            service.acknowledgeCollection(remaining.session, remaining.unseenIds().single())
            panel.apply(service.collectionSnapshot())
            assertFalse(panel.markAll.isVisible)
            reach(service, 15)
            dashboard.applyCollection(service.collectionSnapshot())
            assertTrue(dashboard.newCollectionButton.isVisible)
            assertEquals(CodeXPBundle.message("collection.new.count", "1"), dashboard.newCollectionButton.text)
        } finally {
            panel.dispose()
            dashboard.dispose()
            Disposer.dispose(service)
        }
    }

    fun testFailedWriteKeepsIdsAndSelectionAndCanRetryWithoutDismissingMigration() {
        var fail = false
        val directory = Files.createTempDirectory("codexp-mark-all-failure")
        val storage = FileCollectionPersistence(directory) { if (fail) throw IOException("Injected before the commit pointer") }
        val service = CodeXPService(storage)
        val panel = CodeXPCollectionPanel(service)
        try {
            service.loadState(CollectionProductFixtures.profile(175, 310))
            panel.apply(service.collectionSnapshot())
            panel.grid.selectedIndex = 0
            val selected = panel.grid.selectedValue.id
            val before = service.collectionSnapshot()
            val pointer = Files.readString(directory.resolve("current.xml"))
            fail = true
            panel.markAll.doClick(0)
            val failed = service.collectionSnapshot()
            assertEquals(pointer, Files.readString(directory.resolve("current.xml")))
            assertEquals(before.unseenIds(), failed.unseenIds())
            assertSame(before.session, failed.session)
            assertEquals(selected, panel.grid.selectedValue.id)
            assertTrue(panel.markAll.isVisible)
            assertTrue(messages(panel).any { CodeXPBundle.message("collection.mark.all.failed") in it })
            fail = false
            panel.markAll.doClick(0)
            assertEquals(0, service.collectionSnapshot().unseenCount)
            assertEquals(before.migrationNotice, service.collectionSnapshot().migrationNotice)
            assertFalse(panel.markAll.isVisible)
        } finally {
            panel.dispose()
            Disposer.dispose(service)
        }
    }

    fun testDismissingMigrationLeavesUnseenItemsAndAResetRejectsAnOldBatch() {
        val service = CodeXPService(MemoryCollectionPersistence())
        val panel = CodeXPCollectionPanel(service)
        try {
            service.loadState(CollectionProductFixtures.profile(175, 310))
            val initial = service.collectionSnapshot()
            panel.apply(initial)
            descendants(panel).filterIsInstance<JButton>().single { it.text == CodeXPBundle.message("collection.migration.acknowledge") }.doClick(0)
            assertEquals(initial.unseenIds(), service.collectionSnapshot().unseenIds())
            assertTrue(panel.markAll.isVisible)
            assertNull(service.collectionSnapshot().migrationNotice)
            assertTrue(service.resetAllExceptNickname())
            assertEquals(CollectionOutcome.STALE_SESSION, service.acknowledgeAllCollection(initial.session, initial.unseenIds()).outcome)
            assertEquals(1, service.collectionSnapshot().unseenCount)
        } finally {
            panel.dispose()
            Disposer.dispose(service)
        }
    }

    private fun reach(
        service: CodeXPService,
        level: Int,
    ) {
        service.state.xp = CodeXPGrowthPolicy.xpAtLevel(level) - 1
        service.eventOccurred(Event.TYPING, null)
    }

    private fun CollectionDisplaySnapshot.unseenIds(): Set<String> = entries.filter { it.unseen }.mapTo(mutableSetOf()) { it.id }

    private fun messages(panel: CodeXPCollectionPanel): List<String> = descendants(panel).filterIsInstance<JTextArea>().map { it.text }

    private fun descendants(container: Container): List<Component> = container.components.flatMap { listOf(it) + if (it is Container) descendants(it) else emptyList() }
}
