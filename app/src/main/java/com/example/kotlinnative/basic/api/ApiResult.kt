package com.example.kotlinnative.basic.api

sealed class ApiResult<out T> {

    data class Success<T>(val value: T) : ApiResult<T>()

    data class Failure(val errorCode: Int, val message: String? = null) : ApiResult<Nothing>()

    companion object {
        const val IS_OK = 1
        const val IS_ERROR = -555
        const val IS_HTTP = -444
        const val IS_NOT_CONNECT = -111
        const val IS_TIME_OUT = -222
        const val IS_DUE_SERVER = -333
        const val TOKEN_EXPIRATION = 401
    }
}

sealed class StateApi<out T> {
    
    data object Loading : StateApi<Nothing>()
    
    data class Success<T>(val data: T) : StateApi<T>()
    
    data class Error(val code: Int, val message: String? = null) : StateApi<Nothing>()
}

