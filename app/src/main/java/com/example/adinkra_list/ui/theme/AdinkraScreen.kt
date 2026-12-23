package com.example.adinkra_list.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdinkraScreen(
    viewModel: AdinkraViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()

    val primaryGlow = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
    val secondaryGlow = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.35f)
    val backgroundBase = MaterialTheme.colorScheme.background

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .drawBehind {
                drawRect(color = backgroundBase)
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(primaryGlow, secondaryGlow, backgroundBase),
                        center = Offset(size.width * 0.85f, size.height * 0.08f),
                        radius = size.maxDimension * 0.75f,
                    ),
                )
            },
        containerColor = androidx.compose.ui.graphics.Color.Transparent,
        contentWindowInsets = WindowInsets.safeDrawing,
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter,
        ) {
            val isExpandedScreen = maxWidth >= 600.dp

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp),
            ) {
                AdinkraHeader(
                    searchQuery = uiState.searchQuery,
                    filteredCount = uiState.filteredSymbols.size,
                    totalCount = uiState.totalCount,
                    onSearchQueryChange = viewModel::onSearchQueryChange,
                    onClearSearch = viewModel::onClearSearch,
                )

                LazyColumn(
                    state = listState,
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("adinkra_lazy_column"),
                    contentPadding = PaddingValues(
                        start = if (isExpandedScreen) 24.dp else 16.dp,
                        end = if (isExpandedScreen) 24.dp else 16.dp,
                        top = 8.dp,
                        bottom = 24.dp,
                    ),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    if (uiState.searchQuery.isBlank()) {
                        item(key = "intro_card") {
                            DocumentIntroCard(
                                isExpanded = uiState.isIntroExpanded,
                                onToggleExpand = viewModel::onToggleIntro,
                            )
                        }

                        item(key = "list_section_header") {
                            SectionHeadingRow(
                                title = stringResource(R.string.doc_list_heading),
                                countLabel = stringResource(
                                    R.string.results_count_format,
                                    uiState.filteredSymbols.size,
                                    uiState.totalCount,
                                ),
                            )
                        }
                    }

                    if (uiState.filteredSymbols.isEmpty()) {
                        item(key = "empty_search_state") {
                            EmptySearchCard(onReset = viewModel::onClearSearch)
                        }
                    } else {
                        items(
                            items = uiState.filteredSymbols,
                            key = { symbol -> symbol.number },
                        ) { symbol ->
                            AdinkraSymbolCard(
                                symbol = symbol,
                                onClick = { viewModel.onSelectSymbol(symbol) },
                            )
                        }
                    }
                }
            }
        }
    }

    val selected = uiState.selectedSymbol
    if (selected != null) {
        val currentIndex = uiState.filteredSymbols.indexOfFirst { it.number == selected.number }
        val hasPrevious = currentIndex > 0
        val hasNext = currentIndex in 0 until uiState.filteredSymbols.lastIndex

        ModalBottomSheet(
            onDismissRequest = viewModel::onDismissSymbolDetail,
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface,
        ) {
            SymbolDetailSheetContent(
                symbol = selected,
                totalCount = uiState.totalCount,
                hasPrevious = hasPrevious,
                hasNext = hasNext,
                onPrevious = viewModel::onNavigatePreviousSymbol,
                onNext = viewModel::onNavigateNextSymbol,
                onClose = viewModel::onDismissSymbolDetail,
            )
        }
    }


    @Composable
    private fun AdinkraHeader(
        searchQuery: String,
        filteredCount: Int,
        totalCount: Int,
        onSearchQueryChange: (String) -> Unit,
        onClearSearch: () -> Unit,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                // Linea 224
                Row()
            }
        }
    }
}