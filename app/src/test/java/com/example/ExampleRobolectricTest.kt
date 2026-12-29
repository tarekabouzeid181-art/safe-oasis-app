package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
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
    assertEquals("Safe Oasis", appName)
  }

  @Test
  fun `emotion islands and foundational feelings are complete`() {
    assertEquals(4, com.example.data.model.EmotionIsland.entries.size)
    assertEquals(5, com.example.data.model.FOUNDATIONAL_FEELINGS_4_7.size)
    assertEquals(6, com.example.data.model.ALL_AFFIRMATION_CARDS.size)
  }
}
