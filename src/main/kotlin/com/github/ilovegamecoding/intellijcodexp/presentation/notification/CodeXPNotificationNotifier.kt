package com.github.ilovegamecoding.intellijcodexp.presentation.notification

import com.github.ilovegamecoding.intellijcodexp.CodeXPBundle
import com.github.ilovegamecoding.intellijcodexp.domain.CodeXPGrowthPolicy
import com.github.ilovegamecoding.intellijcodexp.domain.collection.CollectionContentItem
import com.github.ilovegamecoding.intellijcodexp.models.CodeXPChallenge
import com.github.ilovegamecoding.intellijcodexp.presentation.collection.unlockCaption
import com.github.ilovegamecoding.intellijcodexp.presentation.dashboard.CodeXPDashboardRoot
import com.intellij.notification.NotificationAction
import com.intellij.notification.NotificationGroup
import com.intellij.notification.NotificationGroupManager
import com.intellij.notification.NotificationType
import com.intellij.openapi.project.Project
import com.intellij.openapi.util.text.StringUtil

object CodeXPNotificationNotifier {
    private val notificationGroup: NotificationGroup =
        NotificationGroupManager.getInstance().getNotificationGroup("CodeXP")

    private fun notify(
        title: String,
        content: String,
        project: Project? = null,
        unlocks: List<CollectionContentItem> = emptyList(),
    ) {
        if (project?.isDisposed == true) return
        val caption = unlocks.unlockCaption(notification = true)
        val body = if (caption == null) content else StringUtil.escapeXmlEntities(content) + "<br>" + StringUtil.escapeXmlEntities(caption)
        val notification = notificationGroup.createNotification(title, body, NotificationType.INFORMATION)
        val target = unlocks.firstOrNull()?.definition?.id
        if (project != null && target != null) {
            notification.addAction(
                NotificationAction.createSimpleExpiring(CodeXPBundle.message("collection.unlock.open")) {
                    CodeXPDashboardRoot.activate(project) { it.openCollectionItem(target) }
                },
            )
        }
        notification.notify(project)
    }

    fun notifyChoiceCredits(
        count: Long,
        project: Project?,
    ) {
        notify(CodeXPBundle.message("notification.choice.title"), CodeXPBundle.message("effects.choice.earned", count), project)
    }

    internal fun notifyChallengeComplete(
        codeXPChallenge: CodeXPChallenge,
        project: Project?,
        unlocks: List<CollectionContentItem>,
    ) {
        notify(
            CodeXPBundle.message("notification.challenge.completed.title", codeXPChallenge.name),
            CodeXPBundle.message("notification.challenge.completed.content", codeXPChallenge.rewardXP),
            project,
            unlocks,
        )
    }

    internal fun notifyLevelUp(
        nickname: String,
        level: Int,
        xpToNextLevel: Long,
        project: Project?,
        unlocks: List<CollectionContentItem>,
    ) {
        notify(
            CodeXPBundle.message("notification.level.up.title"),
            if (level >= CodeXPGrowthPolicy.MAX_LEVEL) {
                CodeXPBundle.message("notification.level.max.content", nickname, level)
            } else {
                CodeXPBundle.message("notification.level.up.content", nickname, level, xpToNextLevel)
            },
            project,
            unlocks,
        )
    }
}
