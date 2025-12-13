package com.example.amator_bitlik.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.amator_bitlik.data.model.Listing
import com.example.amator_bitlik.data.repository.ListingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ListingDetailUiState(
    val listing: Listing? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

class ListingDetailViewModel : ViewModel() {

    private val repository = ListingRepository()

    private val _uiState = MutableStateFlow(ListingDetailUiState())
    val uiState: StateFlow<ListingDetailUiState> = _uiState.asStateFlow()

    fun loadListingDetail(id: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            repository.getListingDetail(id)
                .onSuccess { listing ->
                    _uiState.value = _uiState.value.copy(
                        listing = listing,
                        isLoading = false,
                        error = null
                    )
                }
                .onFailure { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = exception.message ?: "Bilinmeyen bir hata oluştu"
                    )
                }
        }
    }

    fun retry(id: Int) {
        loadListingDetail(id)
    }
}

