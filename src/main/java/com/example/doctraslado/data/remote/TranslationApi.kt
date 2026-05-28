package com.example.doctraslado.data.remote

import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface TranslationApi {

    @FormUrlEncoded
    @POST("translate")
    suspend fun translate(
        @Field("q") text: String,
        @Field("source") source: String,
        @Field("target") target: String,
        @Field("format") format: String = "text"
    ): TranslationResponse
}