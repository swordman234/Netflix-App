package com.arya.netflixapp.useCase.usecase_interface

interface RefreshMoviesUseCase {
    suspend operator fun invoke(page: Int)
}
