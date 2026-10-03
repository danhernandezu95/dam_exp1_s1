package com.dhpackage.myrrss

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.robolectric.RobolectricTestRunner
import org.junit.runner.RunWith

@RunWith(RobolectricTestRunner::class)
class AndroidContextTest {

    @Test
    fun applicationContext_debeEstarDisponible() {
        val context =
            ApplicationProvider.getApplicationContext<Context>()

        assertNotNull(context)
        assertTrue(context.packageName.isNotEmpty())
    }
}