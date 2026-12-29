package com.tw.appcommon.utils.view.button

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.snapshots.Snapshot
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ButtonStateHolderTest {
  @Test
  fun followsRequiredFieldsUntilCancelled() = runTest {
    val fields = List(4) { mutableStateOf("") }
    val button = ButtonStateHolder("") { fields.all { it.value.isNotBlank() } }
    assertFalse(button.isEnabled)
    val job = launch(start = CoroutineStart.UNDISPATCHED) { button.observeEnabled() }
    fun update(index: Int, value: String) {
      fields[index].value = value
      Snapshot.sendApplyNotifications()
      testScheduler.runCurrent()
    }
    try {
      fields.indices.forEach { update(it, "a") }
      assertTrue(button.isEnabled)
      update(1, "")
      assertFalse(button.isEnabled)
      update(1, " ")
      assertFalse(button.isEnabled)
      update(1, "b")
      assertTrue(button.isEnabled)
    } finally {
      job.cancel()
    }
    update(1, "")
    assertTrue(button.isEnabled)
  }

  @Test
  fun preservesManualStateWithoutCondition() = runTest {
    val button = ButtonStateHolder("")
    button.setViewEnabled(false)
    button.observeEnabled()
    assertFalse(button.isEnabled)
  }
}
