package com.arya.netflixapp.useCase.usecase_interface

import com.arya.netflixapp.domain.model.Video
import kotlinx.coroutines.flow.Flow

interface GetMovieVideosUseCase {
    operator fun invoke(id: Int): Flow<List<Video>>
}
