package com.tw.share

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import com.tw.features.home.HomeFeature
import com.tw.features.home.ui.auth.AuthRoute

@Composable
fun AppNavHost(navController: NavHostController, userHash: String?) {
  NavHost(navController, startDestination = AuthRoute(userHash = null)) {
    HomeFeature.registerFeature(this, navController)
  }
}
