package com.arya.netflixapp.useCase.impl

import com.arya.netflixapp.repository.repo_interface.MovieRepository
import com.arya.netflixapp.useCase.usecase_interface.RefreshMoviesByGenreUseCase
import javax.inject.Inject

class RefreshMoviesByGenreUseCaseImpl @Inject constructor(
    private val repository: MovieRepository
) : RefreshMoviesByGenreUseCase {
    override suspend fun invoke(genreId: Int, page: Int) {
        repository.fetchAndStoreMoviesByGenre(genreId, page)
    }
}
