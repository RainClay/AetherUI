//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.sample.ui

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File
import java.io.FileOutputStream
import kotlin.math.abs

@RunWith(HostAwareRobolectricRunner::class)
@Config(sdk = [35], qualifiers = "w411dp-h891dp-xxhdpi")
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class StyleScreenshotTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun winUiLight() = capture("winui_light", styleIndex = 0, themeMode = 1)

    @Test
    fun material3Light() = capture("m3_light", styleIndex = 1, themeMode = 1)

    @Test
    fun miuixLight() = capture("miuix_light", styleIndex = 2, themeMode = 1)

    @Test
    fun miuixDark() = capture("miuix_dark", styleIndex = 2, themeMode = 2)

    private fun capture(name: String, styleIndex: Int, themeMode: Int) {
        val state = SampleUiState().apply {
            tab = 0
            this.styleIndex = styleIndex
            this.themeMode = themeMode
            topBarBlur = false
        }
        composeRule.setContent { AetherSampleApp(state) }
        composeRule.waitForIdle()

        val actual = composeRule.onRoot().captureToImage().asAndroidBitmap()
        val workingDir = File(System.getProperty("user.dir") ?: ".")
        val moduleDir = if (File(workingDir, "src/test").exists()) workingDir else File(workingDir, "sample")
        val dir = File(moduleDir, "src/test/screenshots").apply { mkdirs() }
        val baselineFile = File(dir, "$name.png")
        if (!baselineFile.exists()) {
            FileOutputStream(baselineFile).use { actual.compress(Bitmap.CompressFormat.PNG, 100, it) }
            println("Recorded screenshot baseline: ${baselineFile.absolutePath}")
            return
        }

        val expected = BitmapFactory.decodeFile(baselineFile.absolutePath)
        assertEquals("$name width", expected.width, actual.width)
        assertEquals("$name height", expected.height, actual.height)
        val diff = pixelDiffRatio(expected, actual, tolerance = 8)
        assertTrue("$name pixel diff ratio=$diff", diff <= 0.004f)
    }

    private fun pixelDiffRatio(expected: Bitmap, actual: Bitmap, tolerance: Int): Float {
        var changed = 0
        val width = expected.width
        val height = expected.height
        for (y in 0 until height) {
            for (x in 0 until width) {
                val a = expected.getPixel(x, y)
                val b = actual.getPixel(x, y)
                val dr = abs((a shr 16 and 0xFF) - (b shr 16 and 0xFF))
                val dg = abs((a shr 8 and 0xFF) - (b shr 8 and 0xFF))
                val db = abs((a and 0xFF) - (b and 0xFF))
                if (dr > tolerance || dg > tolerance || db > tolerance) changed++
            }
        }
        return changed.toFloat() / (width * height).toFloat()
    }
}
