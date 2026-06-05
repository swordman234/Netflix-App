package com.arya.netflixapp.useCase.impl

import com.arya.netflixapp.domain.model.Movie
import com.arya.netflixapp.repository.repo_interface.MovieRepository
import com.arya.netflixapp.useCase.usecase_interface.GetMoviesUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMoviesUseCaseImpl @Inject constructor(
    private val repository: MovieRepository
) : GetMoviesUseCase {
    override fun invoke(genreId: Int?, page: Int): Flow<List<Movie>> {
        return if (genreId == null) {
            repository.getMovies(page)
        } else {
            repository.getMoviesByGenre(genreId, page)
        }
    }
}
