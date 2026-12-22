package com.example.ui.components

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.Book
import com.example.ui.theme.EditorialSerif
import com.example.ui.theme.PidiseGold
import com.example.ui.theme.PidiseGoldLight
import com.example.ui.theme.PidiseNavy
import kotlinx.coroutines.delay

fun openExternalUrl(context: Context, url: String, onError: () -> Unit = {}) {
    if (!url.startsWith("https://")) {
        onError()
        return
    }
    try {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            addCategory(Intent.CATEGORY_BROWSABLE)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        cm?.setPrimaryClip(ClipData.newPlainText("Amazon link", url))
        onError()
    }
}

fun shareBook(context: Context, book: Book, language: AppLanguage) {
    val label = if (language == AppLanguage.EN) "Read more & order on Amazon" else "Découvrir et commander sur Amazon"
    val message = buildString {
        appendLine(book.title)
        appendLine(book.authors)
        appendLine("ISBN-13: ${book.isbn13}")
        appendLine()
        appendLine("$label: ${book.amazonUrl}")
    }
    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, book.title)
        putExtra(Intent.EXTRA_TEXT, message)
    }
    val shareIntent = Intent.createChooser(sendIntent, book.shortTitle).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }
    try {
        context.startActivity(shareIntent)
    } catch (_: ActivityNotFoundException) {
        // No share handler available
    }
}

fun shareAppCatalog(context: Context, books: List<Book>, language: AppLanguage) {
    val subject = if (language == AppLanguage.EN) {
        "Pidise Press Publishing — Bilingual Books"
    } else {
        "Pidise Press Publishing — Livres bilingues"
    }
    val intro = if (language == AppLanguage.EN) {
        "Explore two bilingual books by Yao P. Ntifafa & Komlan A. Anyinefa published by Pidise Press:"
    } else {
        "Découvrez deux ouvrages bilingues de Yao P. Ntifafa & Komlan A. Anyinefa publiés par Pidise Press :"
    }
    val message = buildString {
        appendLine("PIDISE PRESS PUBLISHING")
        appendLine(intro)
        appendLine()
        books.forEach { book ->
            appendLine("• ${book.title} (${book.languageBadge.get(language)})")
            appendLine("  ISBN-13: ${book.isbn13}")
            appendLine("  Amazon: ${book.amazonUrl}")
            appendLine()
        }
    }.trimEnd()

    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, subject)
        putExtra(Intent.EXTRA_TEXT, message)
    }
    val chooserTitle = if (language == AppLanguage.EN) "Share Pidise Press" else "Partager Pidise Press"
    val shareIntent = Intent.createChooser(sendIntent, chooserTitle).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }
    try {
        context.startActivity(shareIntent)
    } catch (_: ActivityNotFoundException) {
        // No share handler available
    }
}

@Composable
fun PidiseWordmark(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(RoundedCornerShape(7.dp))
                .background(PidiseNavy),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "P",
                fontFamily = EditorialSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = PidiseGoldLight,
            )
        }
        Column {
            Text(
                text = "PIDISE PRESS",
                fontFamily = EditorialSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp,
                letterSpacing = 1.4.sp,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Box(
                modifier = Modifier
                    .width(26.dp)
                    .height(1.5.dp)
                    .background(PidiseGold, CircleShape),
            )
        }
    }
}

@Composable
fun LanguageTogglePill(
    language: AppLanguage,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = "language_toggle_button",
) {
    val targetCode = language.toggled().code
    Surface(
        onClick = onToggle,
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
            .heightIn(min = 48.dp)
            .testTag(testTag),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.Language,
                contentDescription = if (language == AppLanguage.EN) {
                    "Switch to French"
                } else {
                    "Passer en anglais"
                },
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(16.dp),
            )
            Text(
                text = targetCode,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@Composable
fun AmazonPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = "buy_on_amazon_button",
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
        ),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 13.dp),
        modifier = modifier
            .heightIn(min = 48.dp)
            .testTag(testTag),
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Spacer(modifier = Modifier.width(6.dp))
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
            contentDescription = null,
            modifier = Modifier.size(16.dp),
        )
    }
}

@Suppress("DEPRECATION")
@Composable
fun IsbnCopyChip(
    isbn13: String,
    language: AppLanguage,
    onCopied: (String) -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = "copy_isbn_chip",
) {
    val clipboardManager = LocalClipboardManager.current
    var copied by remember { mutableStateOf(false) }

    LaunchedEffect(copied) {
        if (copied) {
            delay(2000)
            copied = false
        }
    }

    val containerColor by animateColorAsState(
        targetValue = if (copied) {
            MaterialTheme.colorScheme.secondaryContainer
        } else {
            MaterialTheme.colorScheme.surface
        },
        label = "isbn_chip_bg",
    )

    val borderColor by animateColorAsState(
        targetValue = if (copied) {
            MaterialTheme.colorScheme.secondary
        } else {
            MaterialTheme.colorScheme.outlineVariant
        },
        label = "isbn_chip_border",
    )

    Surface(
        shape = RoundedCornerShape(10.dp),
        color = containerColor,
        border = BorderStroke(1.dp, borderColor),
        modifier = modifier
            .minimumInteractiveComponentSize()
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(10.dp))
            .clickable(role = Role.Button) {
                clipboardManager.setText(AnnotatedString(isbn13))
                copied = true
                onCopied(isbn13)
            }
            .testTag(testTag),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Column(modifier = Modifier.weight(1f, fill = false)) {
                Text(
                    text = "ISBN-13",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = isbn13,
                    style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 0.4.sp),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                )
            }
            Icon(
                imageVector = if (copied) Icons.Rounded.Check else Icons.Rounded.ContentCopy,
                contentDescription = if (language == AppLanguage.EN) {
                    "Copy ISBN-13"
                } else {
                    "Copier l'ISBN-13"
                },
                tint = if (copied) {
                    MaterialTheme.colorScheme.secondary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
                modifier = Modifier.size(16.dp),
            )
        }
    }
}

@Composable
fun EditorialSectionHeader(
    eyebrow: String,
    title: String,
    subtitle: String? = null,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Text(
            text = eyebrow,
            style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 0.9.sp),
            color = MaterialTheme.colorScheme.secondary,
        )
        Text(
            text = title,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
        )
        if (!subtitle.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
