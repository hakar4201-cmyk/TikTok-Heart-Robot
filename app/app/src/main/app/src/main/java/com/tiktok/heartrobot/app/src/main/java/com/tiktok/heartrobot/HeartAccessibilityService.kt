package com.tiktok.heartrobot

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class HeartAccessibilityService : AccessibilityService() {

    private var running = false

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (!running) return
        if (event?.eventType != AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED) return

        val root = rootInActiveWindow ?: return
        findLikes(root)
    }

    private fun findLikes(node: AccessibilityNodeInfo) {
        val description = node.contentDescription?.toString()?.lowercase() ?: ""

        if (description == "like" || description == "إعجاب") {
            if (node.isClickable) {
                node.performAction(AccessibilityNodeInfo.ACTION_CLICK)
            }
        }

        for (i in 0 until node.childCount) {
            node.getChild(i)?.let { findLikes(it) }
        }
    }

    override fun onInterrupt() {}

    override fun onServiceConnected() {
        running = true
    }
}
