package com.frzy.control.core

import android.os.Build

fun Boolean.requireApi(minApi: Int): Boolean {
    return if (Build.VERSION.SDK_INT >= minApi) this else false
}

fun <T> T?.orElse(default: T): T = this ?: default
