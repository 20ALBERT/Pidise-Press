package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CatalogRepository
import com.example.data.CommentRepository
import com.example.data.PidiseDatabase
import com.example.data.ReaderComment
import com.example.model.AppLanguage
import com.example.model.AppTab
import com.example.model.BookFilter
import com.example.model.PidiseUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PidiseViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = CatalogRepository(application.applicationContext)
    private val commentRepository = CommentRepository(
        PidiseDatabase.getInstance(application.applicationContext).readerCommentDao(),
    )

    private val _uiState = MutableStateFlow(
        PidiseUiState(
            language = repository.loadLanguage(),
            bookmarkedIds = repository.loadBookmarkedIds(),
            books = repository.getBooks(),
            authors = repository.getAuthors(),
            faqs = repository.getFaqs(),
            stats = repository.getStats(),
        ),
    )
    val uiState: StateFlow<PidiseUiState> = _uiState.asStateFlow()

    val comments: StateFlow<List<ReaderComment>> = commentRepository.allComments
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList(),
        )

    private val _commentBookTarget = MutableStateFlow(CommentRepository.GENERAL_BOOK_ID)
    val commentBookTarget: StateFlow<String> = _commentBookTarget.asStateFlow()

    fun toggleLanguage() {
        _uiState.update { state ->
            val next = state.language.toggled()
            repository.saveLanguage(next)
            state.copy(language = next)
        }
    }

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(activeTab = tab, selectedBookId = null) }
    }

    fun selectFilter(filter: BookFilter) {
        _uiState.update { it.copy(activeFilter = filter) }
    }

    fun openBookDetail(bookId: String) {
        _uiState.update { it.copy(selectedBookId = bookId) }
    }

    fun closeBookDetail() {
        _uiState.update { it.copy(selectedBookId = null) }
    }

    fun openCommentsForBook(bookId: String) {
        _commentBookTarget.value = bookId
        _uiState.update { it.copy(activeTab = AppTab.COMMENTS, selectedBookId = null) }
    }

    fun setCommentBookTarget(bookId: String) {
        _commentBookTarget.value = bookId
    }

    fun toggleBookmark(bookId: String) {
        _uiState.update { state ->
            val updated = state.bookmarkedIds.toMutableSet().apply {
                if (!add(bookId)) remove(bookId)
            }.toSet()
            repository.saveBookmarkedIds(updated)
            state.copy(bookmarkedIds = updated)
        }
    }

    fun toggleFaq(faqId: String) {
        _uiState.update { state ->
            val next = if (state.expandedFaqId == faqId) null else faqId
            state.copy(expandedFaqId = next)
        }
    }

    fun addComment(
        bookId: String,
        authorName: String,
        message: String,
        rating: Int,
        onSaved: () -> Unit = {},
    ) {
        val cleanMessage = message.trim()
        if (cleanMessage.isEmpty()) return
        val fallbackName = if (_uiState.value.language == AppLanguage.EN) "Reader" else "Lecteur"
        val cleanName = authorName.trim().ifEmpty { fallbackName }
        viewModelScope.launch {
            commentRepository.addComment(
                bookId = bookId,
                authorName = cleanName,
                message = cleanMessage,
                rating = rating,
            )
            onSaved()
        }
    }

    fun deleteComment(id: Long, onDeleted: () -> Unit = {}) {
        viewModelScope.launch {
            commentRepository.deleteComment(id)
            onDeleted()
        }
    }
}
