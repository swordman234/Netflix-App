package com.arya.netflixapp.useCase.impl

import com.arya.netflixapp.domain.model.Movie
import com.arya.netflixapp.repository.repo_interface.MovieRepository
import com.arya.netflixapp.useCase.usecase_interface.GetFavoriteMoviesUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetFavoriteMoviesUseCaseImpl @Inject constructor(
    private val repository: MovieRepository
) : GetFavoriteMoviesUseCase {
    override fun invoke(): Flow<List<Movie>> {
        return repository.getFavoriteMovies()
    }
}
