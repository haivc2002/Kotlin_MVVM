package com.example.kotlinnative.basic.api

import androidx.datastore.core.IOException
import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import okhttp3.OkHttpClient
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.jackson.JacksonConverterFactory
import java.net.SocketTimeoutException
import java.net.UnknownHostException

object ApiClient {
    private const val BASE_URL = "https://topcam.ai.vn/apis/"

    private val client = OkHttpClient.Builder()
        .addInterceptor(PrettyLogger(
            tag = "API_CALL",
            showRequest = true,
            showRequestHeader = false,
            showRequestBody = true,
            showResponseBody = true,
            showResponseHeader = false,
            showError = true,
            compact = false
        )).build()

    val apiService: Repository by lazy {
        val mapper = ObjectMapper()
            .registerKotlinModule()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(JacksonConverterFactory.create(mapper))
            .build()
            .create(Repository::class.java)
    }

    suspend fun <T> safeApiCall(
        apiCall: suspend () -> Response<T>
    ): ApiResult<T> {
        return try {
            val response = apiCall()
            if (response.isSuccessful) {
                response.body()?.let {
                    ApiResult.Success(it)
                } ?: ApiResult.Failure(
                    ApiResult.IS_ERROR, "Empty body"
                )
            } else {
                ApiResult.Failure(response.code(), response.message())
            }
        } catch (e: SocketTimeoutException) {
            ApiResult.Failure(ApiResult.IS_TIME_OUT, e.message)
        } catch (e: UnknownHostException) {
            ApiResult.Failure(ApiResult.IS_NOT_CONNECT, e.message)
        } catch (e: IOException) {
            ApiResult.Failure(ApiResult.IS_DUE_SERVER, e.message)
        } catch (e: Exception) {
            ApiResult.Failure(ApiResult.IS_ERROR, e.message)
        }
    }
}