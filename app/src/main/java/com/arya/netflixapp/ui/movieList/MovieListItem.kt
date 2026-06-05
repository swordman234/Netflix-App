package com.arya.netflixapp.ui.movieList

import com.arya.netflixapp.domain.model.Movie

sealed class MovieListItem {
    data class MovieItem(val movie: Movie) : MovieListItem()
    object LoadingItem : MovieListItem()
}
