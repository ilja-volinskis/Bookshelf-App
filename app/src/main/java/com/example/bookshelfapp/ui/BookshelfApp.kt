package com.example.bookshelfapp.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bookshelfapp.R
import com.example.bookshelfapp.ui.model.BookshelfUiState
import com.example.bookshelfapp.ui.model.BookshelfViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookshelfApp() {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
    Scaffold(
        topBar = {
            BookshelfTopApp(scrollBehavior)
        },
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection)
    ) {
        Surface(
            modifier = Modifier.fillMaxSize()
        ) {
            val bookshelfViewModel: BookshelfViewModel = viewModel(factory = BookshelfViewModel.Factory)
            BookshelfHomeScreen(
                uiState = bookshelfViewModel.uiState,
                retryAction = { bookshelfViewModel.getAllBooksInfo("satire novel") },
                contentPadding = it,
                modifier = Modifier
            )
        }
    }
}

@Composable
fun BookshelfHomeScreen(
    uiState: BookshelfUiState,
    retryAction: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    when (uiState) {
        is BookshelfUiState.Error -> BookshelfErrorScreen(
            retryAction = retryAction,
            modifier = modifier.fillMaxSize()
        )
        is BookshelfUiState.Loading -> BookshelfLoadingScreen(
            modifier = modifier.fillMaxSize()
        )
        is BookshelfUiState.Success -> BookshelfList(
            volumes = uiState.data,
            modifier = modifier
                .fillMaxWidth()
                .padding(contentPadding)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookshelfTopApp(
    scrollBehavior: TopAppBarScrollBehavior,
    modifier: Modifier = Modifier
) {
    CenterAlignedTopAppBar(
        scrollBehavior = scrollBehavior,
        title = {
            Text(
                text = stringResource(R.string.bookshelf),
                style = MaterialTheme.typography.headlineSmall
            )
        },
        modifier = modifier
    )
}