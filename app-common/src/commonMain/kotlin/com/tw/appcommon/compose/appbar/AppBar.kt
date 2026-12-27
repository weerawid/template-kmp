package com.tw.appcommon.compose.appbar

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.tw.appcommon.compose.text.AppText
import com.tw.appcommon.resources.Res
import com.tw.appcommon.resources.ic_chevron_back
import com.tw.appcommon.utils.extensions.invert
import com.tw.appcommon.utils.theme.AppStatusBar
import com.tw.appcommon.utils.theme.GetThemeColor
import com.tw.appcommon.utils.theme.colorBlack01
import com.tw.appcommon.utils.theme.colorIvory03
import com.tw.appcommon.utils.theme.spacing2
import com.tw.appcommon.utils.theme.spacing4
import com.tw.appcommon.utils.theme.spacingNull
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

enum class AppBarType {
  NONE,
  LEADING,
  TRAILING,
  BOTH;

  fun isLeading() = this == LEADING
  fun isTrailing() = this == TRAILING
  fun isBoth() = this == TRAILING
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppToolsBar(
  title: String = "",
  appBarType: AppBarType = AppBarType.NONE,
  leading: @Composable (()-> Unit)? = null,
  leadingIcon: DrawableResource? = null,
  leadingColor: Color? = null,
  containerColor: Color? = null,
  scrolledContainerColor: Color? = null,
  navigationIconContentColor: Color? = null,
  titleContentColor: Color? = null,
  actionIconContentColor: Color? = null,
  onClickLeadingButton: (() -> Unit)? = null
) {
  val colorScheme = GetThemeColor()
  val appContainerColor = containerColor ?: colorScheme.primary

  AppStatusBar(appContainerColor)

  TopAppBar(
    title = { AppText(text = title) },
    colors = TopAppBarColors(
      containerColor = appContainerColor,
      scrolledContainerColor = scrolledContainerColor ?: appContainerColor,
      navigationIconContentColor = navigationIconContentColor ?: titleContentColor ?: colorScheme.onPrimary,
      titleContentColor = titleContentColor ?: colorScheme.onPrimary,
      actionIconContentColor = actionIconContentColor ?: titleContentColor ?: colorScheme.onPrimary
    ),
    navigationIcon = {
      if (appBarType.isLeading()) {
        leading?.let { content ->
          Box(modifier = Modifier.padding(spacing4, spacingNull)) {
            content.invoke()
          }
        } ?: Box(
          modifier = Modifier.padding(spacing2, spacingNull),
        ) {
          IconButton(
            colors = IconButtonDefaults.iconButtonColors(
              containerColor = Color.Transparent,
              disabledContainerColor = Color.Transparent
            ),
            onClick = { onClickLeadingButton?.invoke() }
          ) {
            Icon(
              painter = painterResource(leadingIcon ?: Res.drawable.ic_chevron_back),
              contentDescription = "Back",
              tint = leadingColor ?: containerColor?.invert() ?: leadingColor ?: colorIvory03
            )
          }
        }
      }
    }
  )
}

@Composable
@Preview(showBackground = true)
fun Preview() {
  AppToolsBar(
    title = "Test",
    appBarType = AppBarType.LEADING,
//    leadingIcon = R.drawable.ic_left_arrow,
//    leading = @Composable {
//      AppLogo(modifier = Modifier.width(imageSize40))
//    }
  )
}