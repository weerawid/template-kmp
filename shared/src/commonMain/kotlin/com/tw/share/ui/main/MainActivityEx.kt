package com.tw.share.ui.main

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import org.jetbrains.compose.resources.painterResource
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.ic_app_logo
import com.tw.appcommon.utils.theme.imageSize128
import com.tw.appcommon.utils.theme.spacing5
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun DisplayFullScreenError(
  onClickTryAgainButton: (()-> Unit)
) {
  Box(
    modifier = Modifier.fillMaxSize(),
    contentAlignment = Alignment.Center
  ) {
    Column {
      Text("โหลดภาษาไม่สำเร็จ")
      Button(
        modifier = Modifier.padding(top = spacing5),
        onClick = onClickTryAgainButton
      ) {
        Text("ลองอีกครั้ง")
      }
    }
  }
}

@Composable
fun DisplayFullScreenLoading() {
  Box(
    modifier = Modifier.fillMaxSize(),
    contentAlignment = Alignment.Center
  ) {
    CircularProgressIndicator()
  }
}

@Composable
fun DisplaySplashScreen() {
  Box(
    modifier = Modifier.fillMaxSize(),
    contentAlignment = Alignment.Center
  ) {
    Image(
      painter = painterResource(Res.drawable.ic_app_logo),
      contentDescription = "application logo temp",
      contentScale = ContentScale.Crop,
      modifier = Modifier
        .width(imageSize128)
        .height(imageSize128)
    )
  }
}


@Composable
@Preview
fun previewDisplayFullScreenError() {
  DisplayFullScreenError {  }
}

@Composable
@Preview
fun previewDisplaySplashScreen() {
  DisplaySplashScreen()
}

