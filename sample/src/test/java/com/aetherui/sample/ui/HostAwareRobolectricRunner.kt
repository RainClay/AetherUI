//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.sample.ui

import org.junit.runners.model.FrameworkMethod
import org.robolectric.RobolectricTestRunner

/**
 * Robolectric's native graphics runtime does not support Linux aarch64. On that host
 * the screenshot suite has no children, so it is reported as skipped instead of failing
 * inside Robolectric's environment setup. On x86_64/macOS it runs normally.
 */
class HostAwareRobolectricRunner(testClass: Class<*>) : RobolectricTestRunner(testClass) {
    override fun getChildren(): MutableList<FrameworkMethod> {
        if (isUnsupportedHost()) return mutableListOf()
        return super.getChildren()
    }

    private fun isUnsupportedHost(): Boolean {
        val os = System.getProperty("os.name").orEmpty().lowercase()
        val arch = System.getProperty("os.arch").orEmpty().lowercase()
        return os.contains("linux") && (arch == "aarch64" || arch == "arm64")
    }
}
