package com.tw.appcommon.utils.memory

import android.content.Context
import com.tw.appcommon.utils.memory.model.PrefValue
import com.tw.appcommon.utils.memory.model.Prefs
import com.tw.appcommon.utils.memory.model.prefValue

actual class UserPrefs(context: Context): Prefs(context, "user_prefs") {
  actual var userHash: PrefValue<String> = this.prefValue("app_user_hash")
}
