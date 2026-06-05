package com.arya.netflixapp.ui.movieDetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arya.netflixapp.domain.model.Movie
import com.arya.netflixapp.domain.model.Review
import com.arya.netflixapp.domain.model.Video
import com.arya.netflixapp.useCase.usecase_interface.GetMovieDetailUseCase
import com.arya.netflixapp.useCase.usecase_interface.GetMovieReviewsUseCase
import com.arya.netflixapp.useCase.usecase_interface.GetMovieVideosUseCase
import com.arya.netflixapp.useCase.usecase_interface.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    private val getMovieDetailUseCase: GetMovieDetailUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    private val getMovieVideosUseCase: GetMovieVideosUseCase,
    private val getMovieReviewsUseCase: GetMovieReviewsUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val movieId: Int = savedStateHandle["movieId"] ?: -1

    private val _movie = MutableStateFlow<Movie?>(null)
    val movie: StateFlow<Movie?> = _movie.asStateFlow()

    private val _videos = MutableStateFlow<List<Video>>(emptyList())
    val videos: StateFlow<List<Video>> = _videos.asStateFlow()

    private val _reviews = MutableStateFlow<List<Review>>(emptyList())
    val reviews: StateFlow<List<Review>> = _reviews.asStateFlow()

    init {
        loadMovieDetail()
        loadVideos()
        loadReviews()
    }

    private fun loadMovieDetail() {
        if (movieId != -1) {
            viewModelScope.launch {
                getMovieDetailUseCase(movieId).collect {
                    _movie.value = it
                }
            }
        }
    }

    private fun loadVideos() {
        if (movieId != -1) {
            viewModelScope.launch {
                getMovieVideosUseCase(movieId).collect {
                    _videos.value = it
                }
            }
        }
    }

    private fun loadReviews() {
        if (movieId != -1) {
            viewModelScope.launch {
                getMovieReviewsUseCase(movieId).collect {
                    _reviews.value = it
                }
            }
        }
    }

    fun toggleFavorite() {
        _movie.value?.let { movie ->
            viewModelScope.launch {
                toggleFavoriteUseCase(movie)
            }
        }
    }
}
