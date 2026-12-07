
/*
 * Copyright 2022 Google LLC
 *
 * Licensed under the Apache License, Version 2.0.
 */

package com.example.makeitso.common.ext

import android.util.Patterns
import java.util.regex.Pattern

private const val MIN_PASS_LENGTH = 6
private const val PASS_PATTERN = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=\\S+$).{4,}$"

fun String.isValidEmail(): Boolean {
  val email = this.trim()
  return email.isNotBlank() &&
          Patterns.EMAIL_ADDRESS.matcher(email).matches()
}

fun String.isValidPassword(): Boolean {
  return this.isNotBlank() &&
          this.length >= MIN_PASS_LENGTH &&
          Pattern.compile(PASS_PATTERN).matcher(this).matches()
}

fun String.passwordMatches(repeated: String): Boolean {
  return this == repeated
}

fun String.idFromParameter(): String {
  return this.substring(1, this.length - 1)
}
