package com.arya.netflixapp.useCase.impl

import com.arya.netflixapp.domain.model.Movie
import com.arya.netflixapp.repository.repo_interface.MovieRepository
import com.arya.netflixapp.useCase.usecase_interface.ToggleFavoriteUseCase
import javax.inject.Inject

class ToggleFavoriteUseCaseImpl @Inject constructor(
    private val repository: MovieRepository
) : ToggleFavoriteUseCase {
    override suspend fun invoke(movie: Movie) {
        repository.toggleFavorite(movie)
    }
}
