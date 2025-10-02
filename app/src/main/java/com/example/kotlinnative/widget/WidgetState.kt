package com.example.kotlinnative.widget

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import com.example.kotlinnative.basic.api.StateApi

/**
 * A generic UI handler for displaying different UI states (Loading, Success, Error).
 *
 * @param state The current state of the API request (Loading, Success, or Error).
 * @param onLoading UI to show while loading (default: CircularProgressIndicator).
 * @param onSuccess UI to show when the request succeeds, with the returned data.
 * @param onError UI to show when the request fails, with the error code.
 *
 * Example:
 * ```
 * WidgetState(
 *     state = loginState,
 *     onSuccess = { data -> Text("Welcome ${data.username}") },
 *     onError = { code -> Text("Error code: $code", color = Color.Red) }
 * )
 * ```
 */

@Composable
fun <T> WidgetState(
    state: StateApi<T>,
    onLoading: @Composable () -> Unit = { CircularProgressIndicator() },
    onSuccess: @Composable (T) -> Unit,
    onError: @Composable (Int) -> Unit
) {
    when (state) {
        is StateApi.Error -> onError(state.code)
        StateApi.Loading -> onLoading()
        is StateApi.Success -> onSuccess(state.data)
    }
}
