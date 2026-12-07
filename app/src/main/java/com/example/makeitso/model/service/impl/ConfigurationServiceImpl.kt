
/*
Copyright 2022 Google LLC

Licensed under the Apache License, Version 2.0 (the "License");
*/

package com.example.makeitso.model.service.impl

import com.example.makeitso.BuildConfig
import com.example.makeitso.R.xml as AppConfig
import com.example.makeitso.model.service.ConfigurationService
import com.example.makeitso.model.service.trace
import com.google.firebase.Firebase
import com.google.firebase.remoteconfig.get
import com.google.firebase.remoteconfig.remoteConfig
import com.google.firebase.remoteconfig.remoteConfigSettings
import javax.inject.Inject
import kotlinx.coroutines.tasks.await

class ConfigurationServiceImpl @Inject constructor() : ConfigurationService {

  private val remoteConfig
    get() = Firebase.remoteConfig

  init {
    if (BuildConfig.DEBUG) {
      val configSettings = remoteConfigSettings {
        minimumFetchIntervalInSeconds = 0
      }

      remoteConfig.setConfigSettingsAsync(configSettings)
    }

    remoteConfig.setDefaultsAsync(AppConfig.remote_config_defaults)
  }

  override suspend fun fetchConfiguration(): Boolean =
    trace(FETCH_CONFIG_TRACE) {
      remoteConfig.fetchAndActivate().await()
    }

  override val isShowTaskEditButtonConfig: Boolean
    get() = remoteConfig[SHOW_TASK_EDIT_BUTTON_KEY].asBoolean()

  companion object {
    private const val SHOW_TASK_EDIT_BUTTON_KEY = "SHOW_TASK_EDIT_BUTTON_KEY"
    private const val FETCH_CONFIG_TRACE = "fetchConfig"
  }
}
