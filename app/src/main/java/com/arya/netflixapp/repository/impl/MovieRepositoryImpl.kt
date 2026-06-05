package com.arya.netflixapp.repository.impl

import android.util.Log
import com.arya.netflixapp.BuildConfig
import com.arya.netflixapp.data.local.FavoriteMovieDao
import com.arya.netflixapp.data.local.MovieDao
import com.arya.netflixapp.data.mapper.toDomain
import com.arya.netflixapp.data.mapper.toEntity
import com.arya.netflixapp.data.mapper.toFavoriteEntity
import com.arya.netflixapp.data.remote.MovieApiService
import com.arya.netflixapp.domain.model.Genre
import com.arya.netflixapp.domain.model.Movie
import com.arya.netflixapp.domain.model.Review
import com.arya.netflixapp.domain.model.Video
import com.arya.netflixapp.repository.repo_interface.MovieRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class)
class MovieRepositoryImpl @Inject constructor(
    private val apiService: MovieApiService,
    private val movieDao: MovieDao,
    private val favoriteMovieDao: FavoriteMovieDao
) : MovieRepository {

    private val token = "Bearer ${BuildConfig.TMDB_API_KEY}"

    override fun getMovies(page: Int): Flow<List<Movie>> {
        val limit = 20 * page
        return movieDao.getMovies(limit, 0).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getMoviesByGenre(genreId: Int, page: Int): Flow<List<Movie>> {
        val limit = 20 * page
        return movieDao.getMoviesByGenre(genreId, limit, 0).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun fetchAndStoreMovies(page: Int) {
        Log.d("MovieRepository", "Fetching movies page $page")
        try {
            val response = apiService.getPopularMovies(token = token, page = page)
            val entities = response.results.mapIndexed { index, dto ->
                val sortOrder = (page - 1) * 20 + index
                dto.toEntity(sortOrder)
            }
            movieDao.insertMovies(entities)
        } catch (e: Exception) {
            Log.e("MovieRepository", "Fetch failed", e)
            throw e
        }
    }

    override suspend fun fetchAndStoreMoviesByGenre(genreId: Int, page: Int) {
        Log.d("MovieRepository", "Fetching movies for genre $genreId page $page")
        try {
            val response = apiService.discoverMovies(token = token, genreId = genreId, page = page)
            val entities = response.results.mapIndexed { index, dto ->
                val sortOrder = (page - 1) * 20 + index
                dto.toEntity(sortOrder)
            }
            movieDao.insertMovies(entities)
        } catch (e: Exception) {
            Log.e("MovieRepository", "Fetch by genre failed", e)
            throw e
        }
    }

    override fun getMovieDetail(id: Int): Flow<Movie?> {
        return movieDao.getMovieById(id).flatMapLatest { movieEntity ->
            if (movieEntity != null) {
                favoriteMovieDao.isFavorite(id).map { isFav ->
                    movieEntity.toDomain().copy(isFavorite = isFav)
                }
            } else {
                favoriteMovieDao.getAllFavorites().map { favorites ->
                    favorites.find { it.id == id }?.toDomain()
                }
            }
        }
    }

    override fun isFavorite(id: Int): Flow<Boolean> {
        return favoriteMovieDao.isFavorite(id)
    }

    override suspend fun toggleFavorite(movie: Movie) {
        val isFav = favoriteMovieDao.isFavorite(movie.id).first()
        if (isFav) {
            favoriteMovieDao.deleteFavorite(movie.toFavoriteEntity())
        } else {
            favoriteMovieDao.insertFavorite(movie.toFavoriteEntity())
        }
    }

    override fun getFavoriteMovies(): Flow<List<Movie>> {
        return favoriteMovieDao.getAllFavorites().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getMovieVideos(id: Int): Flow<List<Video>> = flow {
        try {
            val response = apiService.getMovieVideos(id, token)
            emit(response.results.map { it.toDomain() })
        } catch (e: Exception) {
            emit(emptyList())
        }
    }

    override fun getMovieReviews(id: Int): Flow<List<Review>> = flow {
        try {
            val response = apiService.getMovieReviews(id, token)
            emit(response.results.map { it.toDomain() })
        } catch (e: Exception) {
            emit(emptyList())
        }
    }

    override fun getGenres(): Flow<List<Genre>> = flow {
        val response = apiService.getGenres(token)
        emit(response.genres.map { it.toDomain() })
    }
}
