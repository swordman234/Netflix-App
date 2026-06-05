package com.arya.netflixapp.useCase.usecase_interface

import com.arya.netflixapp.domain.model.Movie
import kotlinx.coroutines.flow.Flow

interface GetMoviesUseCase {
    operator fun invoke(genreId: Int?, page: Int): Flow<List<Movie>>
}
