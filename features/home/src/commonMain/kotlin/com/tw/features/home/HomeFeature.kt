package com.tw.features.home

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.tw.appcommon.common.base.BaseFeature
import com.tw.features.home.ui.auth.AuthRoute
import com.tw.features.home.ui.auth.AuthRouteScreen
import com.tw.features.home.ui.home.HomeRoute
import com.tw.features.home.ui.home.HomeRouteScreen

object HomeFeature : BaseFeature {

  override fun registerFeature(navBuilder: NavGraphBuilder, navController: NavController) {
    navBuilder.authScreen()
    navBuilder.homeScreen()
  }


  private fun NavGraphBuilder.homeScreen() {
    composable<HomeRoute> { entry ->
      HomeRouteScreen()
    }
  }

  private fun NavGraphBuilder.authScreen() {
    composable<AuthRoute> { entry ->
      val route = entry.toRoute<AuthRoute>()
      AuthRouteScreen(route.userHash)
    }
  }
}
