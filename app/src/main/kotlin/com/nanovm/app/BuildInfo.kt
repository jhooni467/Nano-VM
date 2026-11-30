package com.nanovm.app

/** Texto que identifica la compilación (versión y commit) para verificar de dónde viene un APK. */
internal fun buildLabel(versionName: String, gitSha: String): String = "v$versionName · $gitSha"
