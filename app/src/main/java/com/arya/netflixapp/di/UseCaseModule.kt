package com.arya.netflixapp.di

import com.arya.netflixapp.useCase.impl.GetGenresUseCaseImpl
import com.arya.netflixapp.useCase.impl.GetMovieDetailUseCaseImpl
import com.arya.netflixapp.useCase.impl.GetMovieReviewsUseCaseImpl
import com.arya.netflixapp.useCase.impl.GetMovieVideosUseCaseImpl
import com.arya.netflixapp.useCase.impl.GetMoviesUseCaseImpl
import com.arya.netflixapp.useCase.impl.RefreshMoviesByGenreUseCaseImpl
import com.arya.netflixapp.useCase.impl.RefreshMoviesUseCaseImpl
import com.arya.netflixapp.useCase.impl.ToggleFavoriteUseCaseImpl
import com.arya.netflixapp.useCase.impl.GetFavoriteMoviesUseCaseImpl
import com.arya.netflixapp.useCase.usecase_interface.GetGenresUseCase
import com.arya.netflixapp.useCase.usecase_interface.GetMovieDetailUseCase
import com.arya.netflixapp.useCase.usecase_interface.GetMovieReviewsUseCase
import com.arya.netflixapp.useCase.usecase_interface.GetMovieVideosUseCase
import com.arya.netflixapp.useCase.usecase_interface.GetMoviesUseCase
import com.arya.netflixapp.useCase.usecase_interface.RefreshMoviesByGenreUseCase
import com.arya.netflixapp.useCase.usecase_interface.RefreshMoviesUseCase
import com.arya.netflixapp.useCase.usecase_interface.ToggleFavoriteUseCase
import com.arya.netflixapp.useCase.usecase_interface.GetFavoriteMoviesUseCase
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped

@Module
@InstallIn(ViewModelComponent::class)
abstract class UseCaseModule {

    @Binds
    @ViewModelScoped
    abstract fun bindGetMoviesUseCase(
        getMoviesUseCaseImpl: GetMoviesUseCaseImpl
    ): GetMoviesUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindRefreshMoviesUseCase(
        refreshMoviesUseCaseImpl: RefreshMoviesUseCaseImpl
    ): RefreshMoviesUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindRefreshMoviesByGenreUseCase(
        refreshMoviesByGenreUseCaseImpl: RefreshMoviesByGenreUseCaseImpl
    ): RefreshMoviesByGenreUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindGetMovieDetailUseCase(
        getMovieDetailUseCaseImpl: GetMovieDetailUseCaseImpl
    ): GetMovieDetailUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindToggleFavoriteUseCase(
        toggleFavoriteUseCaseImpl: ToggleFavoriteUseCaseImpl
    ): ToggleFavoriteUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindGetMovieVideosUseCase(
        getMovieVideosUseCaseImpl: GetMovieVideosUseCaseImpl
    ): GetMovieVideosUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindGetMovieReviewsUseCase(
        getMovieReviewsUseCaseImpl: GetMovieReviewsUseCaseImpl
    ): GetMovieReviewsUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindGetGenresUseCase(
        getGenresUseCaseImpl: GetGenresUseCaseImpl
    ): GetGenresUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindGetFavoriteMoviesUseCase(
        getFavoriteMoviesUseCaseImpl: GetFavoriteMoviesUseCaseImpl
    ): GetFavoriteMoviesUseCase
}
