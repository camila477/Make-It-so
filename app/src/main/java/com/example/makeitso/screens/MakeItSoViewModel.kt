
/*
 * Copyright 2022 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 */

package com.example.makeitso.screens

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.makeitso.common.snackbar.SnackbarManager
import com.example.makeitso.common.snackbar.SnackbarMessage.Companion.toSnackbarMessage
import com.example.makeitso.model.service.LogService
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

open class MakeItSoViewModel(private val logService: LogService) : ViewModel() {

  fun launchCatching(
    snackbar: Boolean = true,
    block: suspend CoroutineScope.() -> Unit
  ) =
    viewModelScope.launch(
      CoroutineExceptionHandler { _, throwable ->

        // Mostrar el error completo en Logcat
        Log.e(
          "MAKE_IT_SO_ERROR",
          "Error durante la operación: ${throwable.message}",
          throwable
        )

        if (snackbar) {
          SnackbarManager.showMessage(throwable.toSnackbarMessage())
        }

        logService.logNonFatalCrash(throwable)
      },
      block = block
    )
}
