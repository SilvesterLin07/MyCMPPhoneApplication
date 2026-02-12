package com.example.museum.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.museum.data.model.MuseumObject
import com.example.museum.viewmodel.MuseumListEffect
import com.example.museum.viewmodel.MuseumListIntent
import com.example.museum.viewmodel.MuseumListViewModel
import kotlinx.coroutines.launch
import mycmpphoneapplication.common.generated.resources.Res
import mycmpphoneapplication.common.generated.resources.no_data_available
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel


@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun MuseumListScreen(
    viewModel : MuseumListViewModel = koinViewModel(),
    navigateToDetails: (objectId: Int) -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.handleIntent(MuseumListIntent.Load)
    }

    val snackBarState = remember {
        SnackbarHostState()
    }

    val scope = rememberCoroutineScope()
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel.effect) {
        viewModel.effect.collect { effect ->
            when(effect) {
                is MuseumListEffect.NavigateToDetail -> {
                    navigateToDetails(effect.objectId)
                }

                is MuseumListEffect.ShowToast -> {
                    snackBarState.showSnackbar(effect.content)
                }
            }
        }
    }

    Scaffold(snackbarHost = { SnackbarHost(snackBarState) }) {
        if (state.loading) {
            LoadingIndicator()
        }
        if (state.objects.isNotEmpty()) {
            AnimatedContent(state.objects.isNotEmpty()) { objectsAvailable ->
                if (objectsAvailable) {
                    MuseumGrid(
                        list = state.objects,
                        onItemClicked = { id ->
                            scope.launch {
                                viewModel.handleIntent(MuseumListIntent.Click(id))
                            }
                        },
                    )
                } else {
                    EmptyScreenContent(Modifier.fillMaxSize())
                }
            }
        } else {
            EmptyScreenContent()
        }
    }
}

@Composable
fun MuseumGrid(list: List<MuseumObject>, onItemClicked: (objectId: Int) -> Unit, modifier: Modifier = Modifier) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(180.dp),
        modifier = modifier.fillMaxSize(),
        contentPadding = WindowInsets.safeDrawing.asPaddingValues(),
    ) {
        items(items = list, key = { item: MuseumObject -> item.objectID }) { item: MuseumObject ->
            MuseumCard(item, onItemClicked = { onItemClicked(item.objectID) })
        }
    }
}

@Composable
fun MuseumCard(item: MuseumObject, onItemClicked: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.padding(8.dp).clickable {
        onItemClicked() }) {
        AsyncImage(
            model = item.primaryImageSmall,
            contentDescription = item.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxWidth().aspectRatio(1f).background(Color.LightGray))

        Spacer(Modifier.height(2.dp))

        Text(item.title, style = MaterialTheme.typography.titleMedium)
        Text(item.artistDisplayName, style = MaterialTheme.typography.bodyMedium)
        Text(item.objectDate, style = MaterialTheme.typography.bodySmall)
    }
}

@Preview
@OptIn(ExperimentalResourceApi::class)
@Composable
fun EmptyScreenContent(
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Text(stringResource(Res.string.no_data_available))
    }
}
