package com.arya.netflixapp.data.mapper

import com.arya.netflixapp.data.local.FavoriteMovieEntity
import com.arya.netflixapp.data.local.MovieEntity
import com.arya.netflixapp.data.remote.GenreDto
import com.arya.netflixapp.data.remote.MovieDto
import com.arya.netflixapp.data.remote.ReviewDto
import com.arya.netflixapp.data.remote.VideoDto
import com.arya.netflixapp.domain.model.Genre
import com.arya.netflixapp.domain.model.Movie
import com.arya.netflixapp.domain.model.Review
import com.arya.netflixapp.domain.model.Video

fun MovieDto.toEntity(sortOrder: Int): MovieEntity {
    return MovieEntity(
        id = id,
        title = title ?: "",
        overview = overview ?: "",
        posterPath = posterPath ?: "",
        backdropPath = backdropPath ?: "",
        releaseDate = releaseDate ?: "",
        voteAverage = voteAverage ?: 0.0,
        genreIds = genreIds?.joinToString(",") ?: "",
        sortOrder = sortOrder
    )
}

fun MovieEntity.toDomain(): Movie {
    return Movie(
        id = id,
        title = title,
        overview = overview,
        posterPath = posterPath,
        backdropPath = backdropPath,
        releaseDate = releaseDate,
        voteAverage = voteAverage,
        genreIds = if (genreIds.isEmpty()) emptyList() else genreIds.split(",").map { it.toInt() },
        isFavorite = false
    )
}

fun FavoriteMovieEntity.toDomain(): Movie {
    return Movie(
        id = id,
        title = title,
        overview = overview,
        posterPath = posterPath,
        backdropPath = backdropPath,
        releaseDate = releaseDate,
        voteAverage = voteAverage,
        genreIds = if (genreIds.isEmpty()) emptyList() else genreIds.split(",").map { it.toInt() },
        isFavorite = true
    )
}

fun Movie.toFavoriteEntity(): FavoriteMovieEntity {
    return FavoriteMovieEntity(
        id = id,
        title = title,
        overview = overview,
        posterPath = posterPath,
        backdropPath = backdropPath,
        releaseDate = releaseDate,
        voteAverage = voteAverage,
        genreIds = genreIds.joinToString(",")
    )
}

fun VideoDto.toDomain(): Video {
    return Video(
        key = key,
        name = name,
        site = site,
        type = type
    )
}

fun ReviewDto.toDomain(): Review {
    return Review(
        author = author,
        content = content,
        id = id
    )
}

fun GenreDto.toDomain(): Genre {
    return Genre(
        id = id,
        name = name
    )
}
