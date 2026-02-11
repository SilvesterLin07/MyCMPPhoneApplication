package com.example.museum.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.common.base.BaseViewModel
import com.example.museum.data.model.MuseumObject
import com.example.museum.data.repository.MuseumRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class MuseumDetailViewModel(private val museumRepository: MuseumRepository): BaseViewModel() {
    fun getObject(objectId: Int): StateFlow<MuseumObject?> {
        return museumRepository.getObjectById(objectId).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
    }
}