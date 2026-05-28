package com.example.doctraslado.domain.usecase

import com.example.doctranslado.domain.repository.TranslationRepository
import javax.inject.Inject

class TranslateTextUseCase @Inject constructor(
    private val repository: TranslationRepository
) {

    suspend operator fun invoke(text: String): String {
        return repository.translateText(text)
    }
}