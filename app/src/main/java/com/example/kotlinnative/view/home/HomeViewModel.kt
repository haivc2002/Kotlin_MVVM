package com.example.kotlinnative.view.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import com.example.kotlinnative.basic.BaseViewModel

class HomeViewModel : BaseViewModel() {
    var count by mutableIntStateOf(0)
        private set

    fun increaseCount() {
        count++
    }

    fun decreaseCount() {
        count--
    }
}