package com.jlbit.dragonballwiki.ui.viewmodel

import android.util.Log
import android.widget.Toast
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jlbit.dragonballwiki.data.repository.CharacterRepositoryImpl
import com.jlbit.dragonballwiki.domain.model.Character
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(private val characterRepositoryImpl: CharacterRepositoryImpl): ViewModel() {
    // Exposing the list of users as a state
    private val _characters = mutableStateOf<List<Character>>(emptyList())
    val characters: State<List<Character>> = _characters

    private val _loading = mutableStateOf(false)
    val loading: State<Boolean> = _loading

    private val _error = mutableStateOf<String?>(null)
    val error: State<String?> = _error

    fun getCharacters() {
        viewModelScope.launch {
            _loading.value = true

            try {
                _characters.value = characterRepositoryImpl.getCharacters()
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }
}