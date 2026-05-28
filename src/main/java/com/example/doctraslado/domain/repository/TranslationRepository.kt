package com.example.doctraslado.domain.repository

interface TranslationRepository {
    suspend fun translateText(text: String): String
}