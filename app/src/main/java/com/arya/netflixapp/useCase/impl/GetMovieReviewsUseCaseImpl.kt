package com.arya.netflixapp.useCase.impl

import com.arya.netflixapp.domain.model.Review
import com.arya.netflixapp.repository.repo_interface.MovieRepository
import com.arya.netflixapp.useCase.usecase_interface.GetMovieReviewsUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMovieReviewsUseCaseImpl @Inject constructor(
    private val repository: MovieRepository
) : GetMovieReviewsUseCase {
    override fun invoke(id: Int): Flow<List<Review>> {
        return repository.getMovieReviews(id)
    }
}
