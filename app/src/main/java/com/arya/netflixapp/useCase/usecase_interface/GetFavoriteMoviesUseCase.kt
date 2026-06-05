package com.arya.netflixapp.useCase.usecase_interface

import com.arya.netflixapp.domain.model.Movie
import kotlinx.coroutines.flow.Flow

interface GetFavoriteMoviesUseCase {
    operator fun invoke(): Flow<List<Movie>>
}
