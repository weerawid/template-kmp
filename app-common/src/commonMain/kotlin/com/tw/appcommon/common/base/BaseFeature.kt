package com.tw.appcommon.common.base

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder

interface BaseFeature {
  fun registerFeature(navBuilder: NavGraphBuilder, navController: NavController)
}