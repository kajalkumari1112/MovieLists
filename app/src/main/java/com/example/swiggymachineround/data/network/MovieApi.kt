package com.example.swiggymachineround.data.network

import com.example.swiggymachineround.data.model.Movie
import com.example.swiggymachineround.data.model.SearchData
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieApi {

    @GET(".")
    suspend fun getMovies(@Query("i") i: String,@Query("apikey") apikey: String): Movie?

    @GET(".")
    suspend fun getMovieDetail(@Query("i") imdbID: String, @Query("apikey") apikey: String): Movie?

    @GET(".")
    suspend fun getSearchResults(@Query("s") s: String, @Query("apikey") apikey: String): SearchData?
}