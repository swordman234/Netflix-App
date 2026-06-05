package com.arya.netflixapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Path
import retrofit2.http.Query

interface MovieApiService {
    @GET("movie/popular")
    suspend fun getPopularMovies(
        @Header("Authorization") token: String,
        @Query("page") page: Int = 1
    ): MovieResponse

    @GET("discover/movie")
    suspend fun discoverMovies(
        @Header("Authorization") token: String,
        @Query("with_genres") genreId: Int,
        @Query("page") page: Int = 1
    ): MovieResponse

    @GET("movie/{movie_id}/videos")
    suspend fun getMovieVideos(
        @Path("movie_id") movieId: Int,
        @Header("Authorization") token: String
    ): VideoResponse

    @GET("movie/{movie_id}/reviews")
    suspend fun getMovieReviews(
        @Path("movie_id") movieId: Int,
        @Header("Authorization") token: String
    ): ReviewResponse

    @GET("genre/movie/list")
    suspend fun getGenres(
        @Header("Authorization") token: String
    ): GenreResponse
}
