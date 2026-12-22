package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CommentRepository
import com.example.data.ReaderComment
import com.example.model.AppLanguage
import com.example.model.Book
import com.example.model.PidiseUiState
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.theme.EditorialSerif
import com.example.ui.theme.PidiseGold
import com.example.ui.theme.PidiseGoldLight
import com.example.ui.theme.PidiseNavy
import java.text.DateFormat
import java.util.Date
import java.util.Locale

private const val FILTER_ALL = "all"

@Composable
fun CommentsScreen(
    uiState: PidiseUiState,
    comments: List<ReaderComment>,
    selectedBookTarget: String,
    onSelectBookTarget: (String) -> Unit,
    onAddComment: (bookId: String, authorName: String, message: String, rating: Int) -> Unit,
    onDeleteComment: (Long) -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val language = uiState.language
    var activeFilter by rememberSaveable { mutableStateOf(FILTER_ALL) }
    var authorName by rememberSaveable { mutableStateOf("") }
    var message by rememberSaveable { mutableStateOf("") }
    var rating by rememberSaveable { mutableIntStateOf(5) }
    var showEmptyError by remember { mutableStateOf(false) }

    val filteredComments = remember(comments, activeFilter) {
        if (activeFilter == FILTER_ALL) {
            comments
        } else {
            comments.filter { it.bookId == activeFilter }
        }
    }

    val bookLabel: (String) -> String = remember(uiState.books, language) {
        { id ->
            when (id) {
                CommentRepository.GENERAL_BOOK_ID ->
                    if (language == AppLanguage.EN) "General" else "Général"
                else -> uiState.books.firstOrNull { it.id == id }?.shortTitle ?: id
            }
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        item(key = "comments_header") {
            EditorialSectionHeader(
                eyebrow = if (language == AppLanguage.EN) {
                    "READER COMMENTS"
                } else {
                    "AVIS DES LECTEURS"
                },
                title = if (language == AppLanguage.EN) {
                    "Share your thoughts."
                } else {
                    "Partagez votre avis."
                },
                subtitle = if (language == AppLanguage.EN) {
                    "Leave reflections, questions, or reading notes about either Pidise Press book."
                } else {
                    "Laissez vos réflexions, questions ou notes de lecture sur les ouvrages Pidise Press."
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 840.dp),
            )
        }

        // Honest local-storage notice since Firebase setup was declined
        item(key = "local_notice") {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.secondaryContainer,
                border = BorderStroke(
                    1.dp,
                    MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f),
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 840.dp),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Info,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.size(18.dp),
                    )
                    Text(
                        text = if (language == AppLanguage.EN) {
                            "Comments are saved locally on this device only. Cloud sync for sharing comments between readers isn't enabled."
                        } else {
                            "Les commentaires sont enregistrés uniquement sur cet appareil. La synchronisation cloud entre lecteurs n'est pas activée."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                    )
                }
            }
        }

        // Write a Comment Composer Card
        item(key = "comment_composer") {
            CommentComposerCard(
                books = uiState.books,
                language = language,
                selectedBookTarget = selectedBookTarget,
                onSelectBookTarget = onSelectBookTarget,
                authorName = authorName,
                onAuthorNameChange = { authorName = it.take(CommentRepository.MAX_NAME_LENGTH) },
                message = message,
                onMessageChange = {
                    message = it.take(CommentRepository.MAX_MESSAGE_LENGTH)
                    if (showEmptyError && it.isNotBlank()) showEmptyError = false
                },
                rating = rating,
                onRatingChange = { rating = it },
                showEmptyError = showEmptyError,
                onSubmit = {
                    if (message.trim().isEmpty()) {
                        showEmptyError = true
                    } else {
                        onAddComment(selectedBookTarget, authorName, message, rating)
                        message = ""
                        rating = 5
                        showEmptyError = false
                        val savedMsg = if (language == AppLanguage.EN) {
                            "Comment saved on this device."
                        } else {
                            "Commentaire enregistré sur cet appareil."
                        }
                        onShowMessage(savedMsg)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 840.dp),
            )
        }

        // Filter chips + count header
        item(key = "comments_filter_row") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 840.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = if (language == AppLanguage.EN) {
                            "SAVED COMMENTS (${filteredComments.size})"
                        } else {
                            "COMMENTAIRES (${filteredComments.size})"
                        },
                        style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 0.9.sp),
                        color = MaterialTheme.colorScheme.secondary,
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    val filterOptions = buildList {
                        add(FILTER_ALL to if (language == AppLanguage.EN) "All" else "Tous")
                        uiState.books.forEach { book ->
                            add(book.id to book.shortTitle)
                        }
                        add(
                            CommentRepository.GENERAL_BOOK_ID to
                                if (language == AppLanguage.EN) "General" else "Général",
                        )
                    }
                    filterOptions.forEach { (key, label) ->
                        FilterChip(
                            selected = activeFilter == key,
                            onClick = { activeFilter = key },
                            label = {
                                Text(
                                    text = label,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                            ),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("comment_filter_$key"),
                        )
                    }
                }
            }
        }

        // Empty state or list of comments
        if (filteredComments.isEmpty()) {
            item(key = "comments_empty") {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 840.dp),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp, vertical = 34.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.surfaceVariant),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ChatBubbleOutline,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(24.dp),
                            )
                        }
                        Text(
                            text = if (language == AppLanguage.EN) {
                                "No comments yet"
                            } else {
                                "Aucun commentaire pour le moment"
                            },
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center,
                        )
                        Text(
                            text = if (language == AppLanguage.EN) {
                                "Use the form above to add your first reading note, review, or question."
                            } else {
                                "Utilisez le formulaire ci-dessus pour ajouter votre première note ou question."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                    }
                }
            }
        } else {
            items(items = filteredComments, key = { it.id }) { comment ->
                CommentCard(
                    comment = comment,
                    bookLabel = bookLabel(comment.bookId),
                    language = language,
                    onDelete = {
                        onDeleteComment(comment.id)
                        val msg = if (language == AppLanguage.EN) {
                            "Comment deleted."
                        } else {
                            "Commentaire supprimé."
                        }
                        onShowMessage(msg)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 840.dp),
                )
            }
        }
    }
}

@Composable
private fun CommentComposerCard(
    books: List<Book>,
    language: AppLanguage,
    selectedBookTarget: String,
    onSelectBookTarget: (String) -> Unit,
    authorName: String,
    onAuthorNameChange: (String) -> Unit,
    message: String,
    onMessageChange: (String) -> Unit,
    rating: Int,
    onRatingChange: (Int) -> Unit,
    showEmptyError: Boolean,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shadowElevation = 1.dp,
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text(
                text = if (language == AppLanguage.EN) "Write a Comment" else "Écrire un commentaire",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )

            // Topic / Book Selector
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = if (language == AppLanguage.EN) "ABOUT" else "SUJET",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    val targets = buildList {
                        add(
                            CommentRepository.GENERAL_BOOK_ID to
                                if (language == AppLanguage.EN) "General" else "Général",
                        )
                        books.forEach { book ->
                            add(book.id to book.shortTitle)
                        }
                    }
                    targets.forEach { (id, label) ->
                        val selected = selectedBookTarget == id
                        val bg by animateColorAsState(
                            targetValue = if (selected) {
                                MaterialTheme.colorScheme.secondaryContainer
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant
                            },
                            label = "target_bg",
                        )
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = bg,
                            border = BorderStroke(
                                1.dp,
                                if (selected) {
                                    MaterialTheme.colorScheme.secondary
                                } else {
                                    MaterialTheme.colorScheme.outlineVariant
                                },
                            ),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .clickable(role = Role.RadioButton) { onSelectBookTarget(id) }
                                .testTag("comment_target_$id"),
                        ) {
                            Box(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (selected) {
                                        MaterialTheme.colorScheme.onSecondaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                }
            }

            // Star Rating Selector
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = if (language == AppLanguage.EN) "Rating:" else "Note :",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(end = 6.dp),
                )
                (1..5).forEach { star ->
                    IconButton(
                        onClick = { onRatingChange(star) },
                        modifier = Modifier.testTag("comment_star_$star"),
                    ) {
                        Icon(
                            imageVector = if (star <= rating) {
                                Icons.Rounded.Star
                            } else {
                                Icons.Rounded.StarBorder
                            },
                            contentDescription = "$star / 5",
                            tint = if (star <= rating) {
                                PidiseGold
                            } else {
                                MaterialTheme.colorScheme.outline
                            },
                            modifier = Modifier.size(26.dp),
                        )
                    }
                }
            }

            OutlinedTextField(
                value = authorName,
                onValueChange = onAuthorNameChange,
                singleLine = true,
                label = {
                    Text(
                        if (language == AppLanguage.EN) "Your name (optional)" else "Votre nom (optionnel)",
                    )
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.secondary,
                    focusedLabelColor = MaterialTheme.colorScheme.secondary,
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("comment_name_input"),
            )

            OutlinedTextField(
                value = message,
                onValueChange = onMessageChange,
                minLines = 3,
                maxLines = 6,
                isError = showEmptyError,
                label = {
                    Text(
                        if (language == AppLanguage.EN) "Your comment" else "Votre commentaire",
                    )
                },
                supportingText = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = if (showEmptyError) {
                                if (language == AppLanguage.EN) {
                                    "Please enter a comment before posting."
                                } else {
                                    "Veuillez saisir un commentaire."
                                }
                            } else {
                                ""
                            },
                        )
                        Text(text = "${message.length}/${CommentRepository.MAX_MESSAGE_LENGTH}")
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.secondary,
                    focusedLabelColor = MaterialTheme.colorScheme.secondary,
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("comment_message_input"),
            )

            Button(
                onClick = onSubmit,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                ),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 13.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("comment_submit_button"),
            ) {
                Text(
                    text = if (language == AppLanguage.EN) "Post Comment" else "Publier",
                    style = MaterialTheme.typography.labelLarge,
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.Send,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
    }
}

@Composable
private fun CommentCard(
    comment: ReaderComment,
    bookLabel: String,
    language: AppLanguage,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val initials = remember(comment.authorName) {
        comment.authorName
            .split(" ")
            .filter { it.isNotBlank() }
            .take(2)
            .joinToString("") { it.first().uppercaseChar().toString() }
            .ifEmpty { "R" }
    }
    val formattedDate = remember(comment.createdAtMillis, language) {
        val locale = if (language == AppLanguage.FR) Locale.FRENCH else Locale.US
        DateFormat.getDateInstance(DateFormat.MEDIUM, locale)
            .format(Date(comment.createdAtMillis))
    }

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier.testTag("comment_card_${comment.id}"),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(PidiseNavy),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = initials,
                        fontFamily = EditorialSerif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = PidiseGoldLight,
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = comment.authorName,
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.SemiBold,
                        ),
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = formattedDate,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.testTag("delete_comment_${comment.id}"),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Delete,
                        contentDescription = if (language == AppLanguage.EN) {
                            "Delete comment"
                        } else {
                            "Supprimer le commentaire"
                        },
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    (1..5).forEach { star ->
                        Icon(
                            imageVector = if (star <= comment.rating) {
                                Icons.Rounded.Star
                            } else {
                                Icons.Rounded.StarBorder
                            },
                            contentDescription = null,
                            tint = if (star <= comment.rating) {
                                PidiseGold
                            } else {
                                MaterialTheme.colorScheme.outline
                            },
                            modifier = Modifier.size(16.dp),
                        )
                    }
                }
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                ) {
                    Text(
                        text = bookLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            Text(
                text = comment.message,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}
