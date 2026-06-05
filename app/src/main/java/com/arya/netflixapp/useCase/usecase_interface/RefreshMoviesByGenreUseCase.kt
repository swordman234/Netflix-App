package com.arya.netflixapp.useCase.usecase_interface

interface RefreshMoviesByGenreUseCase {
    suspend operator fun invoke(genreId: Int, page: Int)
}
