package com.arya.netflixapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MovieDao {
    @Query("SELECT * FROM movies ORDER BY sortOrder ASC LIMIT :limit OFFSET :offset")
    fun getMovies(limit: Int, offset: Int): Flow<List<MovieEntity>>

    @Query("SELECT * FROM movies WHERE genreIds LIKE '%' || :genreId || '%' ORDER BY sortOrder ASC LIMIT :limit OFFSET :offset")
    fun getMoviesByGenre(genreId: Int, limit: Int, offset: Int): Flow<List<MovieEntity>>

    @Query("SELECT * FROM movies WHERE id = :id")
    fun getMovieById(id: Int): Flow<MovieEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovies(movies: List<MovieEntity>)

    @Query("DELETE FROM movies")
    suspend fun deleteAllMovies()
}
