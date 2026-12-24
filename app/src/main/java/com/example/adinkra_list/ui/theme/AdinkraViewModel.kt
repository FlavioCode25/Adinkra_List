package com.example.adinkra_list.ui.theme


import androidx.lifecycle.ViewModel
import com.example.adinkra_list.data.AdinkraRepository
import com.example.adinkra_list.model.AdinkraSymbol
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class AdinkraUiState(
    val searchQuery: String = "",
    val filteredSymbols: List<AdinkraSymbol> = AdinkraRepository.symbols,
    val totalCount: Int = AdinkraRepository.symbols.size,
    val selectedSymbol: AdinkraSymbol? = null,
    val isIntroExpanded: Boolean = false,
)

class AdinkraViewModel : ViewModel() {

    private val allSymbols = AdinkraRepository.symbols

    private val _uiState = MutableStateFlow(AdinkraUiState())
    val uiState: StateFlow<AdinkraUiState> = _uiState.asStateFlow()

    fun onSearchQueryChange(query: String) {
        val trimmed = query.trim()
        val filtered = if (trimmed.isEmpty()) {
            allSymbols
        } else {
            allSymbols.filter { symbol ->
                (symbol.name.contains(trimmed, ignoreCase = true)) ||
                        (symbol.meaning.contains(trimmed, ignoreCase = true)) ||
                        (symbol.number.toString() == trimmed) ||
                        ("#${symbol.number}".contains(trimmed, ignoreCase = true))
            }
        }
        _uiState.update {
            it.copy(
                searchQuery = query,
                filteredSymbols = filtered,
            )
        }
    }

    fun onClearSearch() {
        onSearchQueryChange("")
    }

    fun onToggleIntro() {
        _uiState.update { it.copy(isIntroExpanded = !it.isIntroExpanded) }
    }

    fun onSelectSymbol(symbol: AdinkraSymbol) {
        _uiState.update { it.copy(selectedSymbol = symbol) }
    }

    fun onDismissSymbolDetail() {
        _uiState.update { it.copy(selectedSymbol = null) }
    }

    fun onNavigatePreviousSymbol() {
        val current = _uiState.value.selectedSymbol ?: return
        val list = _uiState.value.filteredSymbols
        val idx = list.indexOfFirst { it.number == current.number }
        if (idx > 0) {
            _uiState.update { it.copy(selectedSymbol = list[idx - 1]) }
        }
    }

    fun onNavigateNextSymbol() {
        val current = _uiState.value.selectedSymbol ?: return
        val list = _uiState.value.filteredSymbols
        val idx = list.indexOfFirst { it.number == current.number }
        if (idx in (0 until list.lastIndex)) {
            _uiState.update { it.copy(selectedSymbol = list[idx + 1]) }
        }
    }
}