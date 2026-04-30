package com.example.swiggymachineround.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.swiggymachineround.presentation.uistate.MovieDetailUiState
import com.example.swiggymachineround.presentation.viewmodel.MovieViewModel

@Composable
fun DetailScreen(modifier: Modifier, imdbId: String, vm: MovieViewModel = hiltViewModel(), navigateBack: ()-> Unit) {
    LaunchedEffect(Unit) {
        vm.getMovieDetail(imdbId)
    }


    val movieDetailUiState by vm.movieDetailUiState.collectAsStateWithLifecycle()
    val state = movieDetailUiState

    when(state) {
        is MovieDetailUiState.Loading -> {
            Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is MovieDetailUiState.Error -> {
            Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(state.message)
            }
        }

        is MovieDetailUiState.Success -> {
            Column(modifier.fillMaxSize()) {
                val movie = state.movie
                Row {
                    IconButton(onClick = { navigateBack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                    Spacer(Modifier.width(16.dp))
                    Text(movie.Title ?: "Title")
                }
                Spacer(Modifier.height(20.dp))

                AsyncImage(
                    model = movie.Poster,
                    contentDescription = "Movie Poster",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth().height(200.dp)
                )

                Spacer(Modifier.height(10.dp))

                Text(movie.Plot ?: "", fontSize = 12.sp)

                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    Text(movie.Rated ?: "", fontSize = 14.sp)
                    Text(movie.Year ?: "", fontSize = 14.sp)
                    Text(movie.Language ?: "", fontSize = 14.sp)
                }
            }
        }
    }

}