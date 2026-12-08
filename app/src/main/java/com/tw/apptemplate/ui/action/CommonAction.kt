package com.tw.apptemplate.ui.action

import com.tw.appcommon.di.AndroidAppAction
import com.tw.apptemplate.BuildConfig

class CommonAction: AndroidAppAction {
  override fun getFlavor(): String = BuildConfig.FLAVOR
}