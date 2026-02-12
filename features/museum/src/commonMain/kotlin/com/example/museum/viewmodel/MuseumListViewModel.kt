package com.example.museum.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.common.base.BaseViewModel
import com.example.museum.data.repository.MuseumRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MuseumListViewModel(val museumRepository: MuseumRepository): BaseViewModel<MuseumListState, MuseumListEffect, MuseumListIntent, MuseumListResult>(MuseumListState()) {
    override fun handleIntent(intent: MuseumListIntent) {
        when (intent) {
            is MuseumListIntent.Load -> {
                updateState(MuseumListResult.Loading)
                loadData()
            }

            is MuseumListIntent.Click -> {
                emitEffect(MuseumListEffect.NavigateToDetail(intent.objectId))
                emitEffect(MuseumListEffect.ShowToast(intent.objectId.toString()))
            }
        }
    }

    override fun reduce(
        oldState: MuseumListState,
        result: MuseumListResult
    ): MuseumListState = MuseumListReducer.reduce(oldState, result)

    fun loadData() {
        viewModelScope.launch {
            museumRepository.getObjects()
                .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()).collect {
                    updateState(MuseumListResult.Loaded(it))
                }
        }
    }


}