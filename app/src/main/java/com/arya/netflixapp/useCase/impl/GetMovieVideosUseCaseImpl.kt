package com.arya.netflixapp.useCase.impl

import com.arya.netflixapp.domain.model.Video
import com.arya.netflixapp.repository.repo_interface.MovieRepository
import com.arya.netflixapp.useCase.usecase_interface.GetMovieVideosUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMovieVideosUseCaseImpl @Inject constructor(
    private val repository: MovieRepository
) : GetMovieVideosUseCase {
    override fun invoke(id: Int): Flow<List<Video>> {
        return repository.getMovieVideos(id)
    }
}
