package com.tw.appcommon.utils

import android.os.CountDownTimer

class Countdown(
  private var totalSeconds: Long,
  private var interval: Long = 1
) {
  private var onTick: ((seconds: Long) -> Unit)? = null
  private var onComplete: (() -> Unit)? = null

  private val countDownTimer = object : CountDownTimer(totalSeconds, interval) {
    override fun onTick(millisUntilFinished: Long) {
      onTick?.invoke(millisUntilFinished)
    }

    override fun onFinish() {
      onComplete?.invoke()
    }
  }


  fun start(
    onStart: (() -> Unit) = { /* do nothing */ },
    onTick: (seconds: Long) -> Unit,
    onComplete: () -> Unit
  ) {
    this.onTick = onTick
    this.onComplete = onComplete

    onStart.invoke()
    countDownTimer.start()
  }

  fun stop() {
    countDownTimer.cancel()
  }

  fun setTotalSeconds(seconds: Long) = apply {
    this.totalSeconds = seconds
  }

  fun setInterval(interval: Long) = apply {
    this.interval = interval
  }
}
