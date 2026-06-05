package com.arya.netflixapp.ui.favoriteMovies

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arya.netflixapp.domain.model.Movie
import com.arya.netflixapp.useCase.usecase_interface.GetFavoriteMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class FavoriteMoviesViewModel @Inject constructor(
    private val getFavoriteMoviesUseCase: GetFavoriteMoviesUseCase
) : ViewModel() {

    val favoriteMovies: StateFlow<List<Movie>> = getFavoriteMoviesUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}
