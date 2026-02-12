package com.example.museum.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.common.base.BaseViewModel
import com.example.museum.data.repository.MuseumRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MuseumDetailViewModel(private val museumRepository: MuseumRepository)
    : BaseViewModel<MuseumDetailState, MuseumDetailEffect, MuseumDetailIntent, MuseumDetailResult>(
    MuseumDetailState()) {

    override fun handleIntent(intent: MuseumDetailIntent) {
        when (intent) {
            is MuseumDetailIntent.LoadData -> {
                updateState(MuseumDetailResult.Loading)
                loadData(intent.objectId)
            }
        }
    }

    override fun reduce(
        oldState: MuseumDetailState,
        result: MuseumDetailResult
    ): MuseumDetailState = MuseumDetailReducer.reduce(oldState, result)

    fun loadData(objectId: Int) {
        viewModelScope.launch {
            museumRepository.getObjectById(objectId).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null).collect {
                it?.let { detail -> updateState(MuseumDetailResult.Loaded(detail)) }
            }
        }
    }
}