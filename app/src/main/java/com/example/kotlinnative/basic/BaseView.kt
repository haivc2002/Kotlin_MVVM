package com.example.kotlinnative.basic

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlin.reflect.full.createInstance

abstract class BaseView<T : ViewModel> {
    lateinit var viewModel: T
    lateinit var overlay: OverlayInterface

    @Composable
    abstract fun BuildRender()
}

@Composable
inline fun <reified T : ViewModel, reified S : BaseView<T>> ConfigureView() {
    val viewModel: T = viewModel()
    val view: S = S::class.createInstance()
    val overlay = remember { OverlayInterface() }

    view.viewModel = viewModel
    view.overlay = overlay
    if (viewModel is BaseViewModel) {
        viewModel.overlay = overlay
    }

    CompositionLocalProvider(OverlayInterface().localOverlayManager provides overlay) {
        Box(Modifier.fillMaxSize()) {
            view.BuildRender()
            overlay.overlays.forEach { content -> content() }
        }
    }
}
