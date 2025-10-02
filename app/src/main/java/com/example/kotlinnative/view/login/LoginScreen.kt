package com.example.kotlinnative.view.login

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.overscroll
import androidx.compose.foundation.rememberOverscrollEffect
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.kotlinnative.basic.BaseView
import com.example.kotlinnative.basic.printInfo
import com.example.kotlinnative.widget.VerticalOverscroll
import com.example.kotlinnative.widget.WidgetListView

class LoginScreen : BaseView<LoginViewModel>() {
    companion object {
        const val ROUTER: String = "LoginScreen"
    }

    @SuppressLint("RememberReturnType")
    @Composable
    override fun BuildRender() {

        WidgetListView(
//            onRefresh = {
//                printInfo("khfshf")
//            }
        ) {
            item { Box(modifier = Modifier.fillMaxWidth().height(100.dp).background(Color.Blue)) {
                Text("index: ")
            }}
            item { Box(modifier = Modifier.fillMaxWidth().height(100.dp).background(Color.Blue)) {
                Text("index: ")
            } }
            item { Box(modifier = Modifier.fillMaxWidth().height(100.dp).background(Color.Blue)) {
                Text("index: ")
            }}
            item { Box(modifier = Modifier.fillMaxWidth().height(100.dp).background(Color.Blue)) {
                Text("index: ")
            } }
            item { Box(modifier = Modifier.fillMaxWidth().height(100.dp).background(Color.Blue)) {
                Text("index: ")
            } }
            item { Box(modifier = Modifier.fillMaxWidth().height(100.dp).background(Color.Blue)) {
                Text("index: ")
            } }
            item { Box(modifier = Modifier.fillMaxWidth().height(100.dp).background(Color.Blue)) {
                Text("index: ")
            } }
            item { Box(modifier = Modifier.fillMaxWidth().height(100.dp).background(Color.Blue)) {
                Text("index: ")
            } }
            item { Box(modifier = Modifier.fillMaxWidth().height(100.dp).background(Color.Blue)) {
                Text("index: ")
            } }
            item { Box(modifier = Modifier.fillMaxWidth().height(100.dp).background(Color.Blue)) {
                Text("index: ")
            } }
            item { Box(modifier = Modifier.fillMaxWidth().height(100.dp).background(Color.Blue)) {
                Text("index: ")
            } }
            item { Box(modifier = Modifier.fillMaxWidth().height(100.dp).background(Color.Blue)) {
                Text("Bottom")
                Text("Center")
                Text("Top")
            }}

        }


//        Surface(
//            modifier = Modifier.fillMaxSize(),
//            color = MaterialTheme.colorScheme.background
//        ) {
//            Column(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .verticalScroll(scrollState)  // cho phép cuộn
//                    .overscroll(overscrollEffect)
//                    .scrollable(
//                        orientation = Orientation.Vertical,
//                        reverseDirection = true,
//                        state = listState,
//                        overscrollEffect = overscrollEffect
//                    )
//                    .padding(16.dp),
//                horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//
//                Spacer(modifier = Modifier.height(800.dp))
//                Text(
//                    text = "Login",
//                    style = MaterialTheme.typography.headlineMedium,
//                    modifier = Modifier.padding(bottom = 32.dp)
//                )
//
//                OutlinedTextField(
//                    value = viewModel.phone,
//                    onValueChange = { viewModel.phone = it },
//                    label = { Text("Phone") },
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(bottom = 16.dp)
//                )
//
//                OutlinedTextField(
//                    value = viewModel.password,
//                    onValueChange = { viewModel.password = it },
//                    label = { Text("Password") },
//                    visualTransformation = PasswordVisualTransformation(),
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(bottom = 16.dp)
//                )
//
//                Button(
//                    onClick = { viewModel.onLogin() },
//                    modifier = Modifier.fillMaxWidth()
//                ) {
//                    Text("Login")
//                }
//            }
//        }
    }

}