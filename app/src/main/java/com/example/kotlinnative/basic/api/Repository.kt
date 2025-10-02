package com.example.kotlinnative.basic.api

import com.example.kotlinnative.model.response.ModelLogin
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface Repository {
    @FormUrlEncoded
    @POST("loginParentApi")
    suspend fun login(
        @Field("phone") phone: String,
        @Field("password") password: String
    ) : Response<ModelLogin>
}