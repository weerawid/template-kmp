package com.tw.share.di

import com.tw.appdomain.domainComponent
import com.tw.features.home.featureHomeModule
import com.tw.share.sharedModule
import org.koin.dsl.module

val featureModule =  module {
  includes(domainComponent)
  includes(sharedModule)
  
  includes(featureHomeModule)
}