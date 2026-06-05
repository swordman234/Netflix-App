package com.arya.netflixapp.useCase.usecase_interface

import com.arya.netflixapp.domain.model.Genre
import kotlinx.coroutines.flow.Flow

interface GetGenresUseCase {
    operator fun invoke(): Flow<List<Genre>>
}
