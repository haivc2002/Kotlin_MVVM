package com.example.kotlinnative.basic

import android.util.Log
import com.example.kotlinnative.res.MyConfig

fun printInfo(message: String) {
    Log.i(MyConfig.DEFAULT_TAG, message)
}

fun printError(message: String) {
    Log.e(MyConfig.DEFAULT_TAG, message)
}