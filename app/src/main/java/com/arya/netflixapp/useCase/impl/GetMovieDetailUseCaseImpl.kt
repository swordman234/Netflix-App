package com.arya.netflixapp.useCase.impl

import com.arya.netflixapp.domain.model.Movie
import com.arya.netflixapp.repository.repo_interface.MovieRepository
import com.arya.netflixapp.useCase.usecase_interface.GetMovieDetailUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMovieDetailUseCaseImpl @Inject constructor(
    private val repository: MovieRepository
) : GetMovieDetailUseCase {
    override fun invoke(id: Int): Flow<Movie?> {
        return repository.getMovieDetail(id)
    }
}
