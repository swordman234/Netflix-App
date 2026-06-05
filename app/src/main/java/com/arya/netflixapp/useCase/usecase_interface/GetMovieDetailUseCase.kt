package com.arya.netflixapp.useCase.usecase_interface

import com.arya.netflixapp.domain.model.Movie
import kotlinx.coroutines.flow.Flow

interface GetMovieDetailUseCase {
    operator fun invoke(id: Int): Flow<Movie?>
}
