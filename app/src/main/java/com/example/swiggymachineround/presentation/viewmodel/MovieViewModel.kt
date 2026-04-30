package com.example.swiggymachineround.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.swiggymachineround.domain.repo.MovieRepo
import com.example.swiggymachineround.presentation.uistate.MovieDetailUiState
import com.example.swiggymachineround.presentation.uistate.MovieListUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
@HiltViewModel
class MovieViewModel @Inject constructor(private val repo: MovieRepo): ViewModel() {

    private val _movieListUiState = MutableStateFlow<MovieListUiState>(MovieListUiState.Loading)
    val movieListUiState = _movieListUiState.asStateFlow()

    private val _movieDetailUiState = MutableStateFlow<MovieDetailUiState>(MovieDetailUiState.Loading)
    val movieDetailUiState = _movieDetailUiState.asStateFlow()

    private val _query = MutableStateFlow("")

    init {
        viewModelScope.launch {
            _query.debounce(300)
                .distinctUntilChanged()
                .flatMapLatest {
                    flow {
                        emit(MovieListUiState.Loading)
                        val result = repo.getSearchResult(it)
                        result.fold(
                            onSuccess = {
                                emit(MovieListUiState.Success(it))
                            },
                            onFailure = { e ->
                                emit(MovieListUiState.Error(e.localizedMessage ?: "Something went wrong"))
                            }
                        )
                    }
                }.flowOn(Dispatchers.IO)
                .collect {
                    _movieListUiState.value = it
                }
        }
    }


    fun getMovieList() {
        _movieListUiState.value = MovieListUiState.Loading
        viewModelScope.launch {
            val result = repo.getMovies()
            result.fold(
                onSuccess = { movies ->
                    _movieListUiState.value = MovieListUiState.Success(movies)
                },
                onFailure = { e ->
                    _movieListUiState.value = MovieListUiState.Error(e.localizedMessage ?: "Something went wrong")
                }
            )
        }
    }

    fun getMovieDetail(imdbId: String) {
        _movieDetailUiState.value = MovieDetailUiState.Loading
        viewModelScope.launch {
            val result = repo.getMovieDetail(imdbId = imdbId)
            result.fold(
                onSuccess = { movie ->
                    _movieDetailUiState.value = MovieDetailUiState.Success(movie)
                },
                onFailure = { e ->
                    _movieDetailUiState.value = MovieDetailUiState.Error(e.localizedMessage ?: "Something went wrong")
                }
            )
        }
    }

    fun updateQuery(query: String) {
        _query.value = query
    }


}
