package com.example.doctraslado.domain.repository

import com.example.doctranslate.data.remote.TranslationApi
import com.example.doctranslate.domain.repository.TranslationRepository
import javax.inject.Inject

class TranslationRepositoryImpl @Inject constructor(
    private val api: TranslationApi
) : TranslationRepository {

    override suspend fun translateText(text: String): String {

        val response = api.translate(
            text = text,
            source = "es",
            target = "en"
        )

        return response.translatedText
    }
}