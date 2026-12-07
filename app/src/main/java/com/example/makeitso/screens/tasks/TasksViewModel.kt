
/*
 * Copyright 2022 Google LLC
 *
 * Licensed under the Apache License, Version 2.0
 */

package com.example.makeitso.screens.tasks

import androidx.compose.runtime.mutableStateOf
import com.example.makeitso.EDIT_TASK_SCREEN
import com.example.makeitso.SETTINGS_SCREEN
import com.example.makeitso.TASK_ID
import com.example.makeitso.model.Task
import com.example.makeitso.model.service.ConfigurationService
import com.example.makeitso.model.service.LogService
import com.example.makeitso.model.service.StorageService
import com.example.makeitso.screens.MakeItSoViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class TasksViewModel @Inject constructor(
  logService: LogService,
  private val storageService: StorageService,
  private val configurationService: ConfigurationService
) : MakeItSoViewModel(logService) {

  val options = mutableStateOf<List<String>>(listOf())

  val tasks = storageService.tasks

  fun loadTaskOptions() {
    launchCatching {
      configurationService.fetchConfiguration()
      options.value = TaskActionOption.getOptions(
        configurationService.isShowTaskEditButtonConfig
      )
    }
  }

  fun onTaskCheckChange(task: Task) {
    launchCatching {
      storageService.update(task.copy(completed = !task.completed))
    }
  }

  fun onAddClick(openScreen: (String) -> Unit) =
    openScreen(EDIT_TASK_SCREEN)

  fun onSettingsClick(openScreen: (String) -> Unit) =
    openScreen(SETTINGS_SCREEN)

  fun onTaskActionClick(
    openScreen: (String) -> Unit,
    task: Task,
    action: String
  ) {
    when (TaskActionOption.getByTitle(action)) {
      TaskActionOption.EditTask ->
        openScreen("$EDIT_TASK_SCREEN?$TASK_ID={${task.id}}")

      TaskActionOption.ToggleFlag ->
        onFlagTaskClick(task)

      TaskActionOption.DeleteTask ->
        onDeleteTaskClick(task)
    }
  }

  private fun onFlagTaskClick(task: Task) {
    launchCatching {
      storageService.update(task.copy(flag = !task.flag))
    }
  }

  private fun onDeleteTaskClick(task: Task) {
    launchCatching {
      storageService.delete(task.id)
    }
  }
}
