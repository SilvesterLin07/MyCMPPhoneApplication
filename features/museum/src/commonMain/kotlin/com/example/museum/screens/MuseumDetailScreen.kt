package com.example.museum.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.museum.data.model.MuseumObject
import com.example.museum.viewmodel.MuseumDetailIntent
import com.example.museum.viewmodel.MuseumDetailViewModel
import mycmpphoneapplication.common.generated.resources.Res as CommonRes
import mycmpphoneapplication.common.generated.resources.*
import mycmpphoneapplication.features.museum.generated.resources.Res
import mycmpphoneapplication.features.museum.generated.resources.*
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun MuseumDetailScreen(
    objectId: Int,
    viewModel: MuseumDetailViewModel = koinViewModel(),
    navigateBack: () -> Unit,
) {
    LaunchedEffect(Unit) {
        viewModel.handleIntent(MuseumDetailIntent.LoadData(objectId))
    }

    val state by viewModel.state.collectAsStateWithLifecycle()
    if (state.loading) {
        LoadingIndicator()
    }
    AnimatedContent(state.detail != null) { available ->
        if (available) {
            MuseumDetails(state.detail!!, navigateBack)
        } else {
            EmptyScreenContent()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MuseumDetails(details: MuseumObject, navigateBack: () -> Unit) {
    val scrollState = rememberScrollState()
    Scaffold(topBar = {
        TopAppBar(title = {}, navigationIcon = {
            IconButton(onClick = navigateBack) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    "back"
                )
            }
        })
    }, modifier = Modifier.windowInsetsPadding(WindowInsets.systemBars)) { paddingValues ->
        Column(modifier = Modifier.verticalScroll(scrollState, true)) {
            AsyncImage(model = details.primaryImage,
                contentDescription = details.title,
                contentScale = ContentScale.FillWidth,
                modifier = Modifier.fillMaxWidth().aspectRatio(1f).background(Color.LightGray)
            )
            SelectionContainer {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(details.title, style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(6.dp))
                    LabeledInfo(stringResource(Res.string.label_title), details.title)
                    LabeledInfo(stringResource(Res.string.label_artist), details.artistDisplayName)
                    LabeledInfo(stringResource(Res.string.label_date), details.objectDate)
                    LabeledInfo(stringResource(Res.string.label_dimensions), details.dimensions)
                    LabeledInfo(stringResource(Res.string.label_medium), details.medium)
                    LabeledInfo(stringResource(Res.string.label_department), details.department)
                    LabeledInfo(stringResource(Res.string.label_repository), details.repository)
                    LabeledInfo(stringResource(Res.string.label_credits), details.creditLine)
                }
            }
        }
    }
}

@Composable
fun LabeledInfo(label: String, data: String, modifier: Modifier = Modifier) {
    Column(modifier.padding(4.dp)) {
        Spacer(Modifier.height(6.dp))
        Text(buildAnnotatedString {
            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("$label:")
            }
            append(data)
        })
    }
}