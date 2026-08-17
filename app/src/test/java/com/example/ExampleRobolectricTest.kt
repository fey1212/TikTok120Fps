package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.model.EnhancementConfig
import com.example.data.model.PresetProfile
import com.example.util.MediaInspector
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("TikTok HD Uploader Pro", appName)
    }

    @Test
    fun `verify demo sample items availability`() {
        val samples = MediaInspector.sampleItems
        assertTrue(samples.isNotEmpty())
        assertEquals(3, samples.size)
        assertNotNull(samples.find { it.name.contains("Tokyo") })
    }

    @Test
    fun `verify preset configurations`() {
        val config4K = EnhancementConfig(
            aiVideoEnhance = true,
            upscale4K = true,
            targetBitrateMbps = 50,
            overrideOriginal = true,
            selectedPreset = PresetProfile.TIKTOK_4K_ULTRA
        )
        assertEquals(50, config4K.targetBitrateMbps)
        assertTrue(config4K.upscale4K)
        assertTrue(config4K.overrideOriginal)
    }
}

