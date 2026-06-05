package com.arya.netflixapp.ui.movieList

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arya.netflixapp.domain.model.Genre
import com.arya.netflixapp.domain.model.Movie
import com.arya.netflixapp.useCase.usecase_interface.GetGenresUseCase
import com.arya.netflixapp.useCase.usecase_interface.GetMoviesUseCase
import com.arya.netflixapp.useCase.usecase_interface.RefreshMoviesByGenreUseCase
import com.arya.netflixapp.useCase.usecase_interface.RefreshMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.retry
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieListViewModel @Inject constructor(
    private val getMoviesUseCase: GetMoviesUseCase,
    private val refreshMoviesUseCase: RefreshMoviesUseCase,
    private val refreshMoviesByGenreUseCase: RefreshMoviesByGenreUseCase,
    private val getGenresUseCase: GetGenresUseCase
) : ViewModel() {

    private val _selectedGenreId = MutableStateFlow<Int?>(null)
    private val _currentPage = MutableStateFlow(1)  // Fix 1: page is now reactive

    private val _genres = MutableStateFlow<List<Genre>>(emptyList())
    val genres: StateFlow<List<Genre>> = _genres.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val movies: StateFlow<List<Movie>> = combine(_selectedGenreId, _currentPage) { genreId, page ->
        Pair(genreId, page)  // Fix 2: flow now reacts to both genre AND page changes
    }.flatMapLatest { (genreId, page) ->
        getMoviesUseCase(genreId, page)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        loadGenres()
        fetchMoviesFromApi()  // Fix 3: just fetch once on init, Room handles the rest
    }

    private fun loadGenres() {
        viewModelScope.launch {
            getGenresUseCase()
                .retry(2) // retry up to 2 times on exception
                .catch { emit(emptyList()) }
                .filter { it.isNotEmpty() } // don't overwrite good data with empty
                .collect {
                    _genres.value = it
                }
        }
    }

    // Fix 4: removed observeMovies() entirely — no more race condition

    private fun fetchMoviesFromApi() {
        if (_isLoading.value) return
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val genreId = _selectedGenreId.value
                val page = _currentPage.value
                if (genreId == null) {
                    refreshMoviesUseCase(page)
                } else {
                    refreshMoviesByGenreUseCase(genreId, page)
                }
            } catch (e: Exception) {
                Log.e("MovieListViewModel", "Fetch failed", e)
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadNextPage() {
        if (_isLoading.value) return
        _currentPage.value++  // Fix 5: updating StateFlow triggers flatMapLatest automatically
        fetchMoviesFromApi()
    }

    fun selectGenre(genre: Genre?) {
        if (_selectedGenreId.value == genre?.id) return
        _selectedGenreId.value = genre?.id
        _currentPage.value = 1
        fetchMoviesFromApi()
    }
}