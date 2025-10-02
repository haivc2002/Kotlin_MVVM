package com.example.kotlinnative.basic.api

import com.example.kotlinnative.basic.api.ApiClient.safeApiCall
import com.example.kotlinnative.model.response.ModelLogin

class RepositoryApi {
    suspend fun loginApi(phone: String, password: String): ApiResult<ModelLogin> {
        return safeApiCall {
            ApiClient.apiService.login(phone, password)
        }
    }
}