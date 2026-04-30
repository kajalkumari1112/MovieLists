package com.example.swiggymachineround.presentation.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.swiggymachineround.data.model.Movie
import com.example.swiggymachineround.presentation.uistate.MovieListUiState
import com.example.swiggymachineround.presentation.viewmodel.MovieViewModel

@Composable
fun HomeScreen(modifier: Modifier, vm: MovieViewModel = hiltViewModel(), navigateToDetail: (String) -> Unit) {

    LaunchedEffect(Unit) {
        vm.getMovieList()
    }

    val listUiState by vm.movieListUiState.collectAsStateWithLifecycle()
    var query by remember { mutableStateOf("") }
    val state = listUiState

    when(state) {
        is MovieListUiState.Loading -> {
            Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is MovieListUiState.Error -> {
            Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(state.message)
            }
        }
        is MovieListUiState.Success -> {
            Column(modifier.fillMaxSize()) {
                Text("Movies", fontWeight = FontWeight.Bold, fontSize = 24.sp, modifier = Modifier.padding(16.dp))
                Spacer(Modifier.height(20.dp))

                OutlinedTextField(
                    value = query,
                    onValueChange = {
                        query = it
                        vm.updateQuery(query)
                    },
                    label = {
                        Text("Search Movies")
                    },
                    modifier = Modifier.padding(bottom = 16.dp, start = 16.dp)
                )
                Spacer(Modifier.height(20.dp))

                LazyColumn {
                    items(state.movies, key = {it.imdbID}) { movie ->
                        MovieCard(movie, navigateToDetail)
                    }
                }
            }
        }
    }
}

@Composable
fun MovieCard(movie: Movie, navigateToDetail: (String) -> Unit) {
    Card(Modifier.fillMaxWidth().padding(20.dp)
        .clickable {
            navigateToDetail(movie.imdbID)
        },
        elevation = CardDefaults.cardElevation(4.dp)) {
        AsyncImage(
            model = movie.Poster,
            contentDescription = "Movie Poster",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxWidth().height(200.dp)
        )

        Spacer(Modifier.height(10.dp))

        Text(movie.Title ?: "", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        Text(movie.Plot ?: "", fontSize = 12.sp, maxLines = 3, overflow = TextOverflow.Ellipsis)

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Text(movie.Rated ?: "", fontSize = 14.sp)
            Text(movie.Year ?: "", fontSize = 14.sp)
            Text(movie.Language ?: "", fontSize = 14.sp)
        }
    }
}