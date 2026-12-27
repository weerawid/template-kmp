package com.tw.apptemplate.ui.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.tw.appcommon.di.AndroidAppAction
import com.tw.appdata.repository.localize.LocalizeRepositoryImpl
import com.tw.appdomain.repository.LocalizeRepository
import com.tw.apptemplate.ui.action.CommonAction
import com.tw.share.App
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

class MainActivity : ComponentActivity() {


	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		enableEdgeToEdge()

		setContent {
			App {
				androidContext(this@MainActivity)
				modules(
					module {
						singleOf(::CommonAction) bind AndroidAppAction::class
					}
				)
			}
		}
	}
}


