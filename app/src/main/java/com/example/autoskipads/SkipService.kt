package com.example.autoskipads

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class SkipService : AccessibilityService() {

    private val skipIds = listOf(
        "com.google.android.youtube:id/skip_ad_button",
        "com.google.android.youtube:id/skip_ad_button_container",
        "com.google.android.apps.youtube.music:id/skip_ad_button",
        "com.google.android.apps.youtube.music:id/skip_ad_button_container"
    )

    private val skipTexts = listOf("Skip", "Skip ad", "Skip ads", "Skip Ad", "Skip Ads")

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        val root = rootInActiveWindow ?: return

        for (id in skipIds) {
            val nodes = root.findAccessibilityNodeInfosByViewId(id)
            if (nodes != null && nodes.isNotEmpty()) {
                if (clickNode(nodes[0])) return
            }
        }

        for (text in skipTexts) {
            val nodes = root.findAccessibilityNodeInfosByText(text)
            if (nodes != null) {
                for (node in nodes) {
                    if (clickNode(node)) return
                }
            }
        }
    }

    private fun clickNode(node: AccessibilityNodeInfo?): Boolean {
        var current = node
        while (current != null) {
            if (current.isClickable) {
                return current.performAction(AccessibilityNodeInfo.ACTION_CLICK)
            }
            current = current.parent
        }
        return false
    }

    override fun onInterrupt() {}
}
