package com.example.swiggymachineround.domain.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.swiggymachineround.data.model.Movie
import com.example.swiggymachineround.data.network.MovieApi

const val PARAM_I = "tt3896198"
const val PARAM_API_KEY = "e18cc4b2"
//class MoviePagingSource(private val api: MovieApi): PagingSource<Int, Movie>() {
//    override fun getRefreshKey(state: PagingState<Int, Movie>): Int? {
//        return state.anchorPosition?.let { anchor ->
//            val curr = state.closestPageToPosition(anchor)
//            curr?.prevKey?.plus(1) ?: curr?.nextKey?.minus(1)
//        }
//    }
//
//    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Movie> {
//        val page = params.key
//        return try {
//            val movie = api.getMovies(PARAM_I, PARAM_API_KEY)
//            LoadResult.Page(
//                listOf(movie),
//                prevKey = if(page == 1) null else page?.minus(1),
//                nextKey = if(movie == null) null else page?.plus(1)
//            )
//
//        } catch (e: Exception) {
//            LoadResult.Error(e.)
//        }
//    }
//}