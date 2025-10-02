package com.example.kotlinnative.view.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.example.kotlinnative.basic.BaseViewModel
import com.example.kotlinnative.basic.api.ApiResult
import com.example.kotlinnative.basic.api.RepositoryApi
import com.example.kotlinnative.basic.printInfo
import com.example.kotlinnative.model.response.Data
import kotlinx.coroutines.launch

class LoginViewModel : BaseViewModel() {

    val loginState = mutableStateOf<Data?>(null)
    var phone by mutableStateOf("0865831896")
    var password by mutableStateOf("123456")

    fun onLogin() {
        viewModelScope.launch {
            overlay.dialogLoading()
            val response = RepositoryApi().loginApi(phone, password)
            overlay.dismiss()
            when (response) {
                is ApiResult.Success -> {
                    loginState.value = response.value.data
                    overlay.snackBar("Đăng nhập thành công")
                }
                is ApiResult.Failure -> {
                    printInfo(response.errorCode.toString())
                }
            }
        }
    }

}
