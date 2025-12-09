package com.yeditepe.acm31sec2project.week10.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yeditepe.acm31sec2project.week10.database.WordDatabase
import com.yeditepe.acm31sec2project.week10.database.WordEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class UIState{
    LOADING,
    SUCCESS,
    ERROR
}
class WordViewModel(context: Context): ViewModel() {
    private var _uiState = MutableStateFlow<UIState>(UIState.LOADING)
    val uiState = _uiState.asStateFlow()

    private val wordDAO = WordDatabase.getInstance(context).wordDao()

    private var _words = MutableStateFlow<List<WordEntity>>(emptyList())
    val words = _words.asStateFlow()

    init {
        wordDAO.insertWords(
            WordEntity(0, "Kotlin"),
            WordEntity(0, "Java"),
            WordEntity(0, "C++"),
        )
        getAllWords()
    }
    private fun getAllWords() {
            viewModelScope.launch {
                _words.value = wordDAO.getAllWords()
                _uiState.value= UIState.SUCCESS
        }


    }

}