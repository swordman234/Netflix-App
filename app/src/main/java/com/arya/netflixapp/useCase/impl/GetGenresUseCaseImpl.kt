package com.arya.netflixapp.useCase.impl

import com.arya.netflixapp.domain.model.Genre
import com.arya.netflixapp.repository.repo_interface.MovieRepository
import com.arya.netflixapp.useCase.usecase_interface.GetGenresUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetGenresUseCaseImpl @Inject constructor(
    private val repository: MovieRepository
) : GetGenresUseCase {
    override fun invoke(): Flow<List<Genre>> {
        return repository.getGenres()
    }
}
