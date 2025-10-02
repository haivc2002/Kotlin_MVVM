package com.example.kotlinnative.router

import androidx.compose.runtime.Composable
import androidx.navigation.compose.composable
import com.example.kotlinnative.basic.ConfigureView
import com.example.kotlinnative.view.home.HomeScreen
import com.example.kotlinnative.view.home.HomeViewModel
import com.example.kotlinnative.view.login.LoginScreen
import com.example.kotlinnative.view.login.LoginViewModel

@Composable
fun AppNavigation() {
    BaseNavigation(startPage = LoginScreen.ROUTER) {
        composable(LoginScreen.ROUTER) {
            ConfigureView<LoginViewModel, LoginScreen>()
        }
        composable(HomeScreen.ROUTER) {
            ConfigureView<HomeViewModel, HomeScreen>()
        }
    }
}