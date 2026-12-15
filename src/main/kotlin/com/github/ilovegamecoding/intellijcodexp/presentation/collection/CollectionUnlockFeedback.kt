package com.github.ilovegamecoding.intellijcodexp.presentation.collection

import com.github.ilovegamecoding.intellijcodexp.CodeXPBundle
import com.github.ilovegamecoding.intellijcodexp.domain.collection.CollectionContentItem
import com.github.ilovegamecoding.intellijcodexp.domain.collection.CollectionKind
import com.github.ilovegamecoding.intellijcodexp.domain.collection.CollectionRoute

internal fun List<CollectionContentItem>.forVisibleCelebrations(
    level: Boolean,
    challenge: Boolean,
): List<CollectionContentItem> =
    if (isEmpty() || (level && challenge)) {
        this
    } else {
        filter {
            (it.route == CollectionRoute.LEVEL && level) || (it.route == CollectionRoute.CHALLENGE && challenge)
        }
    }

internal fun List<CollectionContentItem>.unlockCaption(notification: Boolean = false): String? =
    when (size) {
        0 -> {
            null
        }

        1 -> {
            val item = first().definition
            val key = if (item.kind == CollectionKind.CREST) "collection.unlock.crest" else "collection.unlock.title"
            CodeXPBundle.message(key, item.displayName)
        }

        else -> {
            CodeXPBundle.message(if (notification) "collection.unlock.notification.multiple" else "collection.unlock.multiple", size)
        }
    }
