package com.example.kotlinnative.basic

import androidx.lifecycle.ViewModel

abstract class BaseViewModel : ViewModel() {

    lateinit var overlay: OverlayInterface
}


