package com.arya.netflixapp.useCase.usecase_interface

import com.arya.netflixapp.domain.model.Review
import kotlinx.coroutines.flow.Flow

interface GetMovieReviewsUseCase {
    operator fun invoke(id: Int): Flow<List<Review>>
}
