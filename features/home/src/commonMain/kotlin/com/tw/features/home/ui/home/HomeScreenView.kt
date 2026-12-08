package com.tw.features.home.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.ic_network_transaction
import com.tw.appcommon.utils.theme.GetThemeColor
import com.tw.appcommon.utils.theme.imageSize48
import com.tw.appcommon.utils.theme.spacing3
import com.tw.appcommon.utils.theme.spacing4
import com.tw.appcommon.utils.theme.spacing5
import com.tw.appcommon.utils.theme.spacing6
import com.tw.appcommon.utils.theme.spacing7
import com.tw.appcommon.utils.theme.spacing10
import com.tw.appcommon.utils.theme.textSizeBody
import com.tw.appcommon.utils.theme.textSizeH1
import com.tw.appcommon.utils.theme.textSizeH3
import com.tw.appcommon.utils.theme.textSizeSmall
import com.tw.features.home.ui.auth.AuthScreenView
import com.tw.features.home.ui.auth.AuthUiModel
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HomeRouteScreen()  {
  val vm: HomeViewModel = koinViewModel()

  val state by vm.uiState.collectAsStateWithLifecycle()

  LaunchedEffect(vm) {
    vm.initialize()
  }

  HomeScreenView(
    state = state,
  )
}

@Composable
fun HomeScreenView(
  state: HomeUiModel,
) {
  val colors = GetThemeColor()
  var passwordVisible by remember { mutableStateOf(false) }
  val focusManager = LocalFocusManager.current

  Scaffold(
    modifier = Modifier
    .fillMaxSize(),
    containerColor = colors.secondary,

    bottomBar = {
      Row(
        modifier = Modifier
          .padding(start = spacing4, end = spacing4, bottom = spacing4)
          .clip(CircleShape)
          .background(
            Brush.verticalGradient(
              colors = listOf(
                Color.White.copy(alpha = 0.25f), // ด้านบนสว่างกว่าเล็กน้อย
                Color.White.copy(alpha = 0.10f)  // ด้านล่างโปร่งใสกว่า
              )
            )
          )
          .border(
            width = 1.dp,
            brush = Brush.verticalGradient(
              colors = listOf(
                Color.White.copy(alpha = 0.5f),
                Color.Transparent
              )
            ),
            shape = CircleShape
          )
      ) {
        val menuList = listOf("Test", "Test1", "Test2", "Test3", "Test4")

        menuList.onEach {
          NavigationBarItem(
            selected = false,
            onClick = {  },
            icon = {
              Icon(

                painter = painterResource(Res.drawable.ic_network_transaction),
                contentDescription = ""
              )
            }
          )
        }
      }
    }
  ){}
}


@Composable
@Preview(showBackground = true)
private fun Preview() {
  HomeScreenView(
    state = HomeUiModel(),
  )
}