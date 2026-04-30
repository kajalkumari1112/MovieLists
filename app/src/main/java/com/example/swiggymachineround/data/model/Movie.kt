package com.example.swiggymachineround.data.model

data class Movie(
    val Title: String ?= null,
    val Year: String ?= null,
    val Rated: String?= null,
    val Genre: String?= null,
    val Director: String?= null,
    val Writer: String?= null,
    val Language: String?= null,
    val Poster: String?= null,
    val imdbRating: String?= null,
    val imdbID: String,
    val Plot: String?= null,
    val Released: String?= null,
    val Runtime: String?= null,
    val Actors: String?= null
)

data class SearchData(
    val Search: List<Search> ?= null,
    val totalResults: String?= null,
    val Response: String?= null
)

data class Search(
    val Title: String ?= null,
    val Year: String ?= null,
    val imdbID: String,
    val Poster: String?= null,
)
