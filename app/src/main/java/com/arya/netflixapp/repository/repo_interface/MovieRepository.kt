package com.arya.netflixapp.repository.repo_interface

import com.arya.netflixapp.domain.model.Genre
import com.arya.netflixapp.domain.model.Movie
import com.arya.netflixapp.domain.model.Review
import com.arya.netflixapp.domain.model.Video
import kotlinx.coroutines.flow.Flow

interface MovieRepository {
    fun getMovies(page: Int): Flow<List<Movie>>
    fun getMoviesByGenre(genreId: Int, page: Int): Flow<List<Movie>>
    suspend fun fetchAndStoreMovies(page: Int)
    suspend fun fetchAndStoreMoviesByGenre(genreId: Int, page: Int)
    fun getMovieDetail(id: Int): Flow<Movie?>
    fun isFavorite(id: Int): Flow<Boolean>
    suspend fun toggleFavorite(movie: Movie)
    fun getFavoriteMovies(): Flow<List<Movie>>
    fun getMovieVideos(id: Int): Flow<List<Video>>
    fun getMovieReviews(id: Int): Flow<List<Review>>
    fun getGenres(): Flow<List<Genre>>
}
