package com.example.swiggymachineround.presentation.uistate

import com.example.swiggymachineround.data.model.Movie

sealed class MovieListUiState {
    object Loading: MovieListUiState()
    data class Success(val movies: List<Movie>): MovieListUiState()
    data class Error(val message: String): MovieListUiState()
}

sealed class MovieDetailUiState {
    object Loading: MovieDetailUiState()
    data class Success(val movie: Movie): MovieDetailUiState()
    data class Error(val message: String): MovieDetailUiState()
}