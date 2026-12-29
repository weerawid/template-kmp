package com.tw.appcommon.common.base

import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.single
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import kotlin.test.*

class BaseViewModelTest {
  private class TestViewModel : BaseViewModel() {
    suspend fun load(block: suspend () -> Int) =
      flow { emit(block()) }.withLoading().single()
  }

  @Test
  fun loadingFollowsCollection() = runTest {
    val vm = TestViewModel()
    assertFalse(vm.isLoading.value)
    assertEquals(1, vm.load {
      assertTrue(vm.isLoading.value)
      1
    })
    assertFalse(vm.isLoading.value)

    assertFailsWith<IllegalStateException> { vm.load { error("failed") } }
    assertFalse(vm.isLoading.value)

    val job = launch(start = CoroutineStart.UNDISPATCHED) {
      vm.load { awaitCancellation() }
    }
    assertTrue(vm.isLoading.value)
    job.cancelAndJoin()
    assertFalse(vm.isLoading.value)
  }
}
