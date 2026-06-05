package com.arya.netflixapp.useCase.usecase_interface

import com.arya.netflixapp.domain.model.Movie

interface ToggleFavoriteUseCase {
    suspend operator fun invoke(movie: Movie)
}
