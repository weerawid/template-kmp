package com.tw.features.home

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.tw.appcommon.common.base.BaseFeature
import com.tw.features.home.ui.signin.SignInRoute
import com.tw.features.home.ui.signin.SignInRouteScreen
import com.tw.features.home.ui.home.HomeRoute
import com.tw.features.home.ui.home.HomeRouteScreen
import com.tw.features.home.ui.signup.SignUpRoute
import com.tw.features.home.ui.signup.SignUpRouteScreen

object HomeFeature : BaseFeature {

  override fun registerFeature(navBuilder: NavGraphBuilder, navController: NavController) {
    navBuilder.signInScreen()
    navBuilder.homeScreen()
    navBuilder.signUpScreen()
  }


  private fun NavGraphBuilder.homeScreen() {
    composable<HomeRoute> { entry ->
      HomeRouteScreen()
    }
  }

  private fun NavGraphBuilder.signInScreen() {
    composable<SignInRoute> { entry ->
      val route = entry.toRoute<SignInRoute>()
      SignInRouteScreen(route.userHash)
    }
  }

  private fun NavGraphBuilder.signUpScreen() {
    composable<SignUpRoute> { entry ->
      SignUpRouteScreen()
    }
  }
}
