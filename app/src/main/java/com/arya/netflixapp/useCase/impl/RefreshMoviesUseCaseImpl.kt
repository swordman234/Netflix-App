package com.arya.netflixapp.useCase.impl

import com.arya.netflixapp.repository.repo_interface.MovieRepository
import com.arya.netflixapp.useCase.usecase_interface.RefreshMoviesUseCase
import javax.inject.Inject

class RefreshMoviesUseCaseImpl @Inject constructor(
    private val repository: MovieRepository
) : RefreshMoviesUseCase {
    override suspend fun invoke(page: Int) {
        repository.fetchAndStoreMovies(page)
    }
}
