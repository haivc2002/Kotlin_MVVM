package com.example.kotlinnative.router

import android.annotation.SuppressLint
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController

object NavigationManager {
    @SuppressLint("StaticFieldLeak")
    private var navController: NavHostController? = null

    fun setNavController(nav: NavHostController) { navController = nav }

    fun pushNamed(routeName: String, arguments: Map<String, Any>? = null) {
        val nav = navController ?: throw IllegalStateException("NavController not initialized")
        var route = routeName
        arguments?.let { args ->
            val queryParams = args.map { "${it.key}=${it.value}" }.joinToString("&")
            route = "$routeName?$queryParams"
        }
        nav.navigate(route)
    }

    fun pushReplacementNamed(routeName: String, arguments: Map<String, Any>? = null) {
        val nav = navController ?: throw IllegalStateException("NavController not initialized")
        var route = routeName
        arguments?.let { args ->
            val queryParams = args.map { "${it.key}=${it.value}" }.joinToString("&")
            route = "$routeName?$queryParams"
        }
        nav.navigate(route) {
            popUpTo(nav.currentDestination?.route ?: "") {
                inclusive = true
            }
        }
    }

    fun pushNamedAndRemoveUntil(
        routeName: String,
        predicate: String? = null,
        arguments: Map<String, Any>? = null
    ) {
        val nav = navController ?: throw IllegalStateException("NavController not initialized")
        var route = routeName
        arguments?.let { args ->
            val queryParams = args.map { "${it.key}=${it.value}" }.joinToString("&")
            route = "$routeName?$queryParams"
        }
        nav.navigate(route) {
            if (predicate == null) {
                popUpTo(0)
            } else {
                popUpTo(predicate) {
                    inclusive = false
                }
            }
        }
    }

    fun popAndPushNamed(routeName: String, arguments: Map<String, Any>? = null) {
        val nav = navController ?: throw IllegalStateException("NavController not initialized")
        nav.popBackStack()
        pushNamed(routeName, arguments)
    }

    fun pop(result: Map<String, Any>? = null) {
        val nav = navController ?: throw IllegalStateException("NavController not initialized")
        nav.popBackStack()
    }

    fun popUntil(routeName: String) {
        val nav = navController ?: throw IllegalStateException("NavController not initialized")
        nav.popBackStack(routeName, inclusive = false)
    }

    fun canPop(): Boolean {
        val nav = navController ?: return false
        return nav.previousBackStackEntry != null
    }

    fun maybePop(): Boolean {
        val nav = navController ?: return false
        return if (nav.previousBackStackEntry != null) {
            nav.popBackStack()
            true
        } else {
            false
        }
    }

    fun pushNamedSingleTop(routeName: String, arguments: Map<String, Any>? = null) {
        val nav = navController ?: throw IllegalStateException("NavController not initialized")
        var route = routeName
        arguments?.let { args ->
            val queryParams = args.map { "${it.key}=${it.value}" }.joinToString("&")
            route = "$routeName?$queryParams"
        }
        nav.navigate(route) {
            launchSingleTop = true
        }
    }

    fun clearStackAndPushNamed(routeName: String, arguments: Map<String, Any>? = null) {
        pushNamedAndRemoveUntil(routeName, predicate = null, arguments)
    }
}

val LocalNavController = compositionLocalOf<NavHostController> { error("No NavController provided") }

@Composable
fun BaseNavigation(
    startPage: String,
    builder: NavGraphBuilder.() -> Unit
) {
    val navController = rememberNavController()
    NavigationManager.setNavController(navController) // Inject vào NavigationManager
    CompositionLocalProvider(LocalNavController provides navController) {
        NavHost(
            navController = navController,
            startDestination = startPage,
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { fullWidth -> fullWidth },
                    animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing)
                )
            },
            exitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { fullWidth -> -fullWidth / 3 },
                    animationSpec = tween(300, easing = FastOutSlowInEasing)
                ) + fadeOut(
                    targetAlpha = 0.8f,
                    animationSpec = tween(300)
                )
            },
            popEnterTransition = {
                slideInHorizontally(
                    initialOffsetX = { fullWidth -> -fullWidth / 3 },
                    animationSpec = tween(300, easing = FastOutSlowInEasing)
                ) + fadeIn(
                    initialAlpha = 0.8f,
                    animationSpec = tween(300)
                )
            },
            popExitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { fullWidth -> fullWidth },
                    animationSpec = tween(300, easing = FastOutSlowInEasing)
                )
            }
        ) { builder() }
    }
}
