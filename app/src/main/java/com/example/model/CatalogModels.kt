package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.vector.ImageVector

enum class AppLanguage(val code: String, val label: String) {
    EN("EN", "English"),
    FR("FR", "Français");

    fun toggled(): AppLanguage = if (this == EN) FR else EN
}

enum class BookFilter {
    ALL,
    ENGLISH,
    FRENCH,
}

enum class AppTab {
    BOOKS,
    AUTHORS,
    COMMENTS,
    FAQ,
}

data class LocalizedText(
    val en: String,
    val fr: String,
) {
    fun get(language: AppLanguage): String = when (language) {
        AppLanguage.EN -> en
        AppLanguage.FR -> fr
    }
}

data class BookPillar(
    val icon: ImageVector,
    val title: LocalizedText,
    val description: LocalizedText,
)

data class Book(
    val id: String,
    val title: String,
    val shortTitle: String,
    val subtitle: LocalizedText,
    val bookLanguage: AppLanguage,
    val languageBadge: LocalizedText,
    val isbn13: String,
    val isbnRaw: String,
    val publicationYear: String,
    val publisher: String,
    val authors: String,
    val amazonUrl: String,
    @DrawableRes val coverRes: Int,
    val synopsis: LocalizedText,
    val audience: LocalizedText,
    val pillars: List<BookPillar>,
)

data class Author(
    val id: String,
    val initials: String,
    val name: String,
    val role: LocalizedText,
    val bio: LocalizedText,
    val highlights: List<LocalizedText>,
)

data class FaqItem(
    val id: String,
    val question: LocalizedText,
    val answer: LocalizedText,
)

data class PublisherStat(
    val value: String,
    val label: LocalizedText,
)

data class PidiseUiState(
    val language: AppLanguage = AppLanguage.EN,
    val activeTab: AppTab = AppTab.BOOKS,
    val activeFilter: BookFilter = BookFilter.ALL,
    val selectedBookId: String? = null,
    val bookmarkedIds: Set<String> = emptySet(),
    val expandedFaqId: String? = "order",
    val books: List<Book> = emptyList(),
    val authors: List<Author> = emptyList(),
    val faqs: List<FaqItem> = emptyList(),
    val stats: List<PublisherStat> = emptyList(),
) {
    val filteredBooks: List<Book>
        get() = when (activeFilter) {
            BookFilter.ALL -> books
            BookFilter.ENGLISH -> books.filter { it.bookLanguage == AppLanguage.EN }
            BookFilter.FRENCH -> books.filter { it.bookLanguage == AppLanguage.FR }
        }

    val selectedBook: Book?
        get() = books.firstOrNull { it.id == selectedBookId }
}
