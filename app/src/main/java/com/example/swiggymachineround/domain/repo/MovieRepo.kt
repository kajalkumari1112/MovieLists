package com.example.swiggymachineround.domain.repo

import com.example.swiggymachineround.data.model.Movie
import com.example.swiggymachineround.data.network.MovieApi
import javax.inject.Inject

const val PARAM_I = "tt3896198"
const val PARAM_API_KEY = "e18cc4b2"
class MovieRepo @Inject constructor(private val api: MovieApi) {

    suspend fun getMovies(): Result<List<Movie>> {
        return try {
            val movies = api.getMovies(PARAM_I, PARAM_API_KEY)
            if(movies != null) {
                Result.success(listOf(movies))
            }else {
                Result.failure(Exception("No movies found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getMovieDetail(imdbId: String): Result<Movie> {
        return try {
            val movie = api.getMovieDetail(imdbId, PARAM_API_KEY)
            if(movie != null) {
                Result.success(movie)
            }else {
                Result.failure(Exception("No movies found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getSearchResult(query: String): Result<List<Movie>> {
        return try {
            val searchData = api.getSearchResults(query, PARAM_API_KEY)
            val movies = searchData?.Search?.map { searchData->
                Movie(
                    Title = searchData.Title,
                    Year = searchData.Year,
                    imdbID = searchData.imdbID,
                    Poster = searchData.Poster
                )
            }
            if(!movies.isNullOrEmpty()) {
                Result.success(movies)
            }else {
                Result.failure(Exception("No movies found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }


}