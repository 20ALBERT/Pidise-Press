package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.Book
import com.example.model.BookFilter
import com.example.model.PidiseUiState
import com.example.model.PublisherStat
import com.example.ui.components.AmazonPrimaryButton
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.components.IsbnCopyChip
import com.example.ui.components.LanguageTogglePill
import com.example.ui.components.openExternalUrl
import com.example.ui.theme.EditorialSerif
import com.example.ui.theme.PidiseGold
import com.example.ui.theme.PidiseGoldLight
import com.example.ui.theme.PidiseNavy
import com.example.ui.theme.PidiseNavyDeep
import com.example.ui.theme.PureWhite
import kotlinx.coroutines.launch

@Composable
fun BooksScreen(
    uiState: PidiseUiState,
    onBookClick: (String) -> Unit,
    onFilterChange: (BookFilter) -> Unit,
    onLanguageToggle: () -> Unit,
    onBookmarkToggle: (String) -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val language = uiState.language
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    val openLinkErrorMsg = if (language == AppLanguage.EN) {
        "Unable to open browser link."
    } else {
        "Impossible d'ouvrir le lien dans le navigateur."
    }

    LazyColumn(
        state = listState,
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        // Editorial Hero Header
        item(key = "hero_header") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 840.dp)
                    .padding(top = 6.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    text = "Yao P. Ntifafa · Komlan A. Anyinefa",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = "PIDISE PRESS\nPUBLISHING",
                    style = MaterialTheme.typography.displayLarge.copy(
                        letterSpacing = 1.6.sp,
                        lineHeight = 44.sp,
                    ),
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = if (language == AppLanguage.EN) {
                        "Two bilingual books published by Pidise Press to help immigrant families navigate the U.S. education system, build lasting careers, invest wisely, and give back."
                    } else {
                        "Deux ouvrages bilingues publiés par Pidise Press pour aider les familles immigrantes à réussir leurs études aux États-Unis, bâtir une carrière durable, investir avec sagesse et redonner."
                    },
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.widthIn(max = 560.dp),
                )
                Spacer(modifier = Modifier.height(2.dp))
                Column(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable(role = Role.Button) {
                            scope.launch { listState.animateScrollToItem(3) }
                        }
                        .padding(horizontal = 12.dp, vertical = 12.dp)
                        .testTag("hero_explore_books_link"),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = if (language == AppLanguage.EN) {
                            "Explore both books"
                        } else {
                            "Explorer les livres"
                        },
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Box(
                        modifier = Modifier
                            .width(124.dp)
                            .height(1.5.dp)
                            .background(MaterialTheme.colorScheme.secondary),
                    )
                }
            }
        }

        // Signature Dark Navy Featured Covers Showcase Banner
        item(key = "hero_showcase_banner") {
            FeaturedCoversBanner(
                books = uiState.books,
                language = language,
                onBookClick = onBookClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 920.dp),
            )
        }

        // Publisher Stats Row
        item(key = "stats_strip") {
            PublisherStatsStrip(
                stats = uiState.stats,
                language = language,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 920.dp),
            )
        }

        // Published Collection Section Header + Filters
        item(key = "collection_header") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 920.dp)
                    .padding(top = 4.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                EditorialSectionHeader(
                    eyebrow = if (language == AppLanguage.EN) {
                        "PUBLISHED COLLECTION"
                    } else {
                        "COLLECTION PUBLIÉE"
                    },
                    title = if (language == AppLanguage.EN) {
                        "Two books, one shared mission."
                    } else {
                        "Deux livres, une même mission."
                    },
                    subtitle = if (language == AppLanguage.EN) {
                        "Select a title below to read its overview, copy the ISBN-13, or go straight to Amazon to order your copy."
                    } else {
                        "Sélectionnez un titre ci-dessous pour lire sa présentation, copier l'ISBN-13 ou commander directement sur Amazon."
                    },
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    FilterSegmentedRow(
                        activeFilter = uiState.activeFilter,
                        language = language,
                        onFilterChange = onFilterChange,
                        modifier = Modifier.weight(1f, fill = false),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    LanguageTogglePill(
                        language = language,
                        onToggle = onLanguageToggle,
                        testTag = "collection_language_toggle",
                    )
                }
            }
        }

        // Responsive Catalog Cards
        item(key = "catalog_cards") {
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 920.dp),
            ) {
                val twoColumns = maxWidth >= 600.dp
                val books = uiState.filteredBooks

                if (twoColumns && books.size > 1) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        books.forEach { book ->
                            BookCatalogCard(
                                book = book,
                                language = language,
                                isBookmarked = book.id in uiState.bookmarkedIds,
                                onBookClick = { onBookClick(book.id) },
                                onBookmarkToggle = { onBookmarkToggle(book.id) },
                                onBuyClick = {
                                    openExternalUrl(context, book.amazonUrl) {
                                        onShowMessage(openLinkErrorMsg)
                                    }
                                },
                                onIsbnCopied = { isbn ->
                                    val msg = if (language == AppLanguage.EN) {
                                        "Copied ISBN-13: $isbn"
                                    } else {
                                        "ISBN-13 copié : $isbn"
                                    }
                                    onShowMessage(msg)
                                },
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(18.dp),
                    ) {
                        books.forEach { book ->
                            BookCatalogCard(
                                book = book,
                                language = language,
                                isBookmarked = book.id in uiState.bookmarkedIds,
                                onBookClick = { onBookClick(book.id) },
                                onBookmarkToggle = { onBookmarkToggle(book.id) },
                                onBuyClick = {
                                    openExternalUrl(context, book.amazonUrl) {
                                        onShowMessage(openLinkErrorMsg)
                                    }
                                },
                                onIsbnCopied = { isbn ->
                                    val msg = if (language == AppLanguage.EN) {
                                        "Copied ISBN-13: $isbn"
                                    } else {
                                        "ISBN-13 copié : $isbn"
                                    }
                                    onShowMessage(msg)
                                },
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }
                }
            }
        }

        // Imprint Footer Note
        item(key = "footer") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 920.dp)
                    .padding(top = 8.dp, bottom = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "PIDISE PRESS PUBLISHING",
                    fontFamily = EditorialSerif,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp,
                    letterSpacing = 1.6.sp,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Text(
                    text = if (language == AppLanguage.EN) {
                        "Yao P. Ntifafa · Komlan A. Anyinefa · Bilingual Editions"
                    } else {
                        "Yao P. Ntifafa · Komlan A. Anyinefa · Éditions bilingues"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@Composable
private fun FeaturedCoversBanner(
    books: List<Book>,
    language: AppLanguage,
    onBookClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = PidiseNavy,
        modifier = modifier
            .shadow(10.dp, RoundedCornerShape(18.dp), ambientColor = PidiseNavyDeep)
            .clip(RoundedCornerShape(18.dp)),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .drawBehind {
                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color(0xFF13294B), PidiseNavy, PidiseNavyDeep),
                        ),
                    )
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0x28E5BA5E), Color.Transparent),
                            center = Offset(size.width * 0.5f, size.height * 0.42f),
                            radius = size.maxDimension * 0.62f,
                        ),
                    )
                }
                .padding(horizontal = 20.dp, vertical = 26.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 560.dp),
                horizontalArrangement = Arrangement.spacedBy(18.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.Top,
            ) {
                books.forEach { book ->
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .clickable(role = Role.Button) { onBookClick(book.id) }
                            .padding(4.dp)
                            .testTag("showcase_cover_${book.id}"),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Image(
                            painter = painterResource(id = book.coverRes),
                            contentDescription = book.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 210.dp)
                                .aspectRatio(2f / 3f)
                                .shadow(12.dp, RoundedCornerShape(6.dp))
                                .clip(RoundedCornerShape(6.dp)),
                        )
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(2.dp),
                        ) {
                            Text(
                                text = "${book.languageBadge.get(language)} · ISBN ${book.isbn13}",
                                style = MaterialTheme.typography.labelSmall,
                                color = PidiseGoldLight,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = book.shortTitle,
                                fontFamily = EditorialSerif,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 15.sp,
                                lineHeight = 19.sp,
                                color = PureWhite,
                                textAlign = TextAlign.Center,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }
            }

            Text(
                text = if (language == AppLanguage.EN) {
                    "Tap either cover to view details or buy on Amazon"
                } else {
                    "Touchez une couverture pour voir les détails ou acheter sur Amazon"
                },
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFFB7C5DA),
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun PublisherStatsStrip(
    stats: List<PublisherStat>,
    language: AppLanguage,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val isWide = maxWidth >= 560.dp
            if (isWide) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 22.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                ) {
                    stats.forEach { stat ->
                        StatItem(stat = stat, language = language, modifier = Modifier.weight(1f))
                    }
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp),
                ) {
                    stats.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                        ) {
                            pair.forEach { stat ->
                                StatItem(
                                    stat = stat,
                                    language = language,
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        }
                    }
                }
            }
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
    }
}

@Composable
private fun StatItem(
    stat: PublisherStat,
    language: AppLanguage,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(horizontal = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = stat.value,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            text = stat.label.get(language),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun FilterSegmentedRow(
    activeFilter: BookFilter,
    language: AppLanguage,
    onFilterChange: (BookFilter) -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier,
    ) {
        Row(
            modifier = Modifier.padding(3.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            val items = listOf(
                BookFilter.ALL to if (language == AppLanguage.EN) "All Books" else "Tous",
                BookFilter.ENGLISH to "English",
                BookFilter.FRENCH to "Français",
            )
            items.forEach { (filter, label) ->
                val selected = activeFilter == filter
                val bg by animateColorAsState(
                    targetValue = if (selected) {
                        MaterialTheme.colorScheme.surface
                    } else {
                        Color.Transparent
                    },
                    label = "filter_bg",
                )
                val fg by animateColorAsState(
                    targetValue = if (selected) {
                        MaterialTheme.colorScheme.onSurface
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    label = "filter_fg",
                )
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = bg,
                    shadowElevation = if (selected) 1.dp else 0.dp,
                    modifier = Modifier
                        .heightIn(min = 42.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable(role = Role.Tab) { onFilterChange(filter) }
                        .testTag("filter_${filter.name.lowercase()}"),
                ) {
                    Box(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelMedium,
                            color = fg,
                            maxLines = 1,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BookCatalogCard(
    book: Book,
    language: AppLanguage,
    isBookmarked: Boolean,
    onBookClick: () -> Unit,
    onBookmarkToggle: () -> Unit,
    onBuyClick: () -> Unit,
    onIsbnCopied: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shadowElevation = 1.dp,
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(role = Role.Button, onClick = onBookClick)
            .testTag("book_card_${book.id}"),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Soft slate cover stage mirroring the screenshot
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .padding(horizontal = 24.dp, vertical = 22.dp),
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.align(Alignment.TopStart),
                ) {
                    Text(
                        text = book.languageBadge.get(language).uppercase(),
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.8.sp),
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    )
                }

                IconButton(
                    onClick = onBookmarkToggle,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .testTag("bookmark_${book.id}"),
                ) {
                    Icon(
                        imageVector = if (isBookmarked) {
                            Icons.Rounded.Bookmark
                        } else {
                            Icons.Rounded.BookmarkBorder
                        },
                        contentDescription = if (language == AppLanguage.EN) {
                            if (isBookmarked) "Remove bookmark" else "Save book"
                        } else {
                            if (isBookmarked) "Retirer des favoris" else "Sauvegarder le livre"
                        },
                        tint = if (isBookmarked) {
                            PidiseGold
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        modifier = Modifier.size(22.dp),
                    )
                }

                Image(
                    painter = painterResource(id = book.coverRes),
                    contentDescription = book.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(top = 26.dp)
                        .width(156.dp)
                        .aspectRatio(2f / 3f)
                        .shadow(12.dp, RoundedCornerShape(6.dp))
                        .clip(RoundedCornerShape(6.dp)),
                )
            }

            // Book details footer
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(
                    text = book.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = book.authors,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.secondary,
                )
                Text(
                    text = book.subtitle.get(language),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                )

                IsbnCopyChip(
                    isbn13 = book.isbn13,
                    language = language,
                    onCopied = onIsbnCopied,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "copy_isbn_${book.id}",
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    OutlinedButton(
                        onClick = onBookClick,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("details_button_${book.id}"),
                    ) {
                        Text(
                            text = if (language == AppLanguage.EN) "Read Overview" else "Présentation",
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    AmazonPrimaryButton(
                        text = "Amazon",
                        onClick = onBuyClick,
                        modifier = Modifier.weight(1f),
                        testTag = "card_buy_${book.id}",
                    )
                }
            }
        }
    }
}
