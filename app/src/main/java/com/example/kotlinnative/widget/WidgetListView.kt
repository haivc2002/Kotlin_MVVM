package com.example.kotlinnative.widget

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.EaseOutQuad
import androidx.compose.animation.core.tween
import androidx.compose.foundation.OverscrollEffect
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.overscroll
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.Velocity
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.roundToInt
import kotlin.math.sign
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun WidgetListView(
    modifier: Modifier = Modifier,
    padding: PaddingValues = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
    onRefresh: (suspend () -> Unit)? = null,
    content: LazyListScope.() -> Unit
) {
    val scope = rememberCoroutineScope()
    var refreshing by remember { mutableStateOf(false) }

    val coroScope = rememberCoroutineScope()
    val listState = rememberLazyListState()
    val overscrollEffect = remember(coroScope) { VerticalOverscroll(coroScope) }

    val pullRefreshState = rememberPullRefreshState(refreshing, {
        if (onRefresh != null) {
            scope.launch {
                refreshing = true
                onRefresh()
                refreshing = false
            }
        }
    })

    Box(modifier = modifier) {
        LazyColumn(
            contentPadding = padding,
            state = listState,
            userScrollEnabled = false,
            modifier = Modifier.fillMaxWidth()
                .overscroll(overscrollEffect)
                .pullRefresh(pullRefreshState)
                .scrollable(
                    orientation = Orientation.Vertical,
                    reverseDirection = true,
                    state = listState,
                    overscrollEffect = overscrollEffect
                ),
            content = content
        )

        if (onRefresh != null) {
            PullRefreshIndicator(
                refreshing = refreshing,
                state = pullRefreshState,
                modifier = Modifier.align(Alignment.TopCenter)
            )
        }
    }
}

class VerticalOverscroll(private val scope: CoroutineScope, private val resistance: Float = 0.2f) :
    OverscrollEffect {
    // Here I use a state because for my app I use the overscroll value to
    // further customize other elements in the list, but you can remove that
    // and have a normal `var ... = Animatable(0f)` if you don't need it
    private var overscrollY by mutableStateOf(Animatable(0f))

    // Ignore small deltas (< 0.5) as this usually comes from floating
    // point rounding issues and can cause scrolling to lock up
    private fun Float.isDeltaValid(): Boolean = abs(this) > 0.5

    override fun applyToScroll(
        delta: Offset,
        source: NestedScrollSource,
        performScroll: (Offset) -> Offset
    ): Offset {
        val deltaY = delta.y

        val sameDirection = sign(deltaY) == sign(overscrollY.value)

        val undoOverscrollDelta =
        // When scrolling the opposite direction of the overscroll
            // subtract from the overscroll first before scrolling
            if (overscrollY.value.isDeltaValid() && !sameDirection) {
                val oldOverscrollY = overscrollY.value
                val newOverscrollY = overscrollY.value + deltaY

                // If all the overscroll is done and we're now scrolling, clamp the overscroll
                // and return the remaining delta
                if (sign(oldOverscrollY) != sign(newOverscrollY)) {
                    scope.launch { overscrollY.snapTo(0f) }
                    deltaY + oldOverscrollY
                }
                // If there is still overscroll subtract from it and return the full
                // delta so that no scrolling occurs
                else {
                    scope.launch { overscrollY.snapTo(overscrollY.value + deltaY * resistance) }
                    deltaY
                }
            } else {
                0f
            }

        val adjustedDelta = deltaY - undoOverscrollDelta
        val scrolledDelta = performScroll(Offset(0f, adjustedDelta)).y
        val overscrollDelta = adjustedDelta - scrolledDelta

        if (overscrollDelta.isDeltaValid() && source == NestedScrollSource.Drag) {
            scope.launch { overscrollY.snapTo(overscrollY.value + overscrollDelta * resistance) }
        }

        return Offset(0f, undoOverscrollDelta + scrolledDelta)
    }

    override suspend fun applyToFling(
        velocity: Velocity,
        performFling: suspend (Velocity) -> Velocity
    ) {
        val consumed = performFling(velocity)
        val remaining = velocity - consumed

        overscrollY.animateTo(
            targetValue = 0f,
            initialVelocity = remaining.y,
            animationSpec = tween(durationMillis = 500, easing = EaseOutQuad)
        )
    }

    override val isInProgress: Boolean
        get() = overscrollY.value != 0f

    @Deprecated(
        "This has been replaced with `node`. If you are calling this property to render overscroll, use Modifier.overscroll() instead. If you are implementing OverscrollEffect, override `node` instead to render your overscroll.",
        replaceWith = ReplaceWith(
            "Modifier.overscroll(this)",
            "androidx.compose.foundation.overscroll"
        ),
        level = DeprecationLevel.ERROR
    )
    override val effectModifier: Modifier =
        Modifier.offset { IntOffset(x = 0, y = overscrollY.value.roundToInt()) }
}
