package com.tw.appcommon.compose.logo

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.ic_app_logo
import com.tw.appcommon.resources.ic_badge_logo_dark
import com.tw.appcommon.resources.ic_badge_logo_light
import com.tw.appcommon.utils.theme.cornerRadius2
import com.tw.appcommon.utils.ExtensionUtils.orDark
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview


@Composable
fun AppLogo(modifier: Modifier = Modifier) {
  Icon(
    modifier = modifier.clip(RoundedCornerShape(cornerRadius2)),
    painter = painterResource(Res.drawable.ic_app_logo),
    contentDescription = "Badge Logo",
    tint = Color.Unspecified
  )
}

@Composable
fun AppBadgeLogo(modifier: Modifier = Modifier) {
  val drawableBade = Res.drawable.ic_badge_logo_light orDark Res.drawable.ic_badge_logo_dark

  Icon(
    modifier = modifier.clip(RoundedCornerShape(cornerRadius2)),
    painter = painterResource(drawableBade),
    contentDescription = "Badge Logo",
    tint = Color.Unspecified
  )
}

@Composable
@Preview(showBackground = true, backgroundColor = 0)
fun PreviewAppLogo() {
  AppLogo()
}

@Composable
@Preview(showBackground = true, backgroundColor = 0)
fun PreviewAppBadgeLogo() {
  AppBadgeLogo()
}