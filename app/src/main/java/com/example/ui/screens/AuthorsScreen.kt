package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
import com.example.model.AppLanguage
import com.example.model.Author
import com.example.model.Book
import com.example.model.PidiseUiState
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.components.shareAppCatalog
import com.example.ui.theme.EditorialSerif
import com.example.ui.theme.PidiseGold
import com.example.ui.theme.PidiseGoldLight
import com.example.ui.theme.PidiseNavy
import com.example.ui.theme.PidiseNavyDeep
import com.example.ui.theme.PureWhite

@Composable
fun AuthorsScreen(
    uiState: PidiseUiState,
    onBookClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val language = uiState.language

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        item(key = "authors_header") {
            EditorialSectionHeader(
                eyebrow = if (language == AppLanguage.EN) {
                    "AUTHORS & IMPRINT"
                } else {
                    "AUTEURS & MAISON D'ÉDITION"
                },
                title = if (language == AppLanguage.EN) {
                    "Practical guidance born from lived experience."
                } else {
                    "Des repères concrets nés de l'expérience."
                },
                subtitle = if (language == AppLanguage.EN) {
                    "Meet the co-authors behind Pidise Press Publishing and the mission uniting their bilingual catalog."
                } else {
                    "Découvrez les co-auteurs derrière Pidise Press Publishing et la mission qui unit leurs ouvrages bilingues."
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 840.dp),
            )
        }

        // Imprint Mission Card
        item(key = "mission_card") {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = PidiseNavy,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 840.dp)
                    .shadow(6.dp, RoundedCornerShape(18.dp))
                    .clip(RoundedCornerShape(18.dp)),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .drawBehind {
                            drawRect(
                                brush = Brush.linearGradient(
                                    colors = listOf(Color(0xFF142D52), PidiseNavy, PidiseNavyDeep),
                                ),
                            )
                            drawCircle(
                                brush = Brush.radialGradient(
                                    colors = listOf(Color(0x22E5BA5E), Color.Transparent),
                                    center = Offset(size.width * 0.9f, size.height * 0.1f),
                                    radius = size.maxDimension * 0.55f,
                                ),
                            )
                        }
                        .padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(
                        text = if (language == AppLanguage.EN) "PUBLISHER MISSION" else "MISSION ÉDITORIALE",
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.2.sp),
                        color = PidiseGoldLight,
                    )
                    Text(
                        text = "Pidise Press Publishing",
                        fontFamily = EditorialSerif,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 26.sp,
                        color = PureWhite,
                    )
                    Text(
                        text = if (language == AppLanguage.EN) {
                            "An independent bilingual imprint dedicated to helping immigrant families navigate the U.S. education system, build purposeful careers, protect their households, invest wisely, and give back to the communities that shaped them."
                        } else {
                            "Une maison d'édition indépendante bilingue dédiée à accompagner les familles immigrantes dans la compréhension du système éducatif américain, la réussite professionnelle, la protection familiale, l'investissement durable et l'entraide communautaire."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFD1DCEB),
                    )
                    OutlinedButton(
                        onClick = { shareAppCatalog(context, uiState.books, language) },
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, PidiseGoldLight.copy(alpha = 0.65f)),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = PidiseGoldLight,
                        ),
                        modifier = Modifier
                            .padding(top = 4.dp)
                            .heightIn(min = 48.dp)
                            .testTag("authors_share_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Share,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (language == AppLanguage.EN) {
                                "Share Pidise Press"
                            } else {
                                "Partager Pidise Press"
                            },
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }
                }
            }
        }

        // Author Cards
        items(items = uiState.authors, key = { it.id }) { author ->
            AuthorCard(
                author = author,
                language = language,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 840.dp),
            )
        }

        // Bibliography
        item(key = "bibliography") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 840.dp)
                    .padding(top = 4.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    text = if (language == AppLanguage.EN) "PUBLISHED WORKS" else "OUVRAGES PUBLIÉS",
                    style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 0.9.sp),
                    color = MaterialTheme.colorScheme.secondary,
                )
                uiState.books.forEach { book ->
                    BibliographyRow(
                        book = book,
                        language = language,
                        onClick = { onBookClick(book.id) },
                    )
                }
            }
        }
    }
}

@Composable
private fun AuthorCard(
    author: Author,
    language: AppLanguage,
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
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(58.dp)
                        .clip(CircleShape)
                        .background(PidiseNavy)
                        .padding(2.dp)
                        .clip(CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Surface(
                        shape = CircleShape,
                        color = PidiseNavy,
                        border = BorderStroke(1.5.dp, PidiseGoldLight),
                        modifier = Modifier.fillMaxSize(),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = author.initials,
                                fontFamily = EditorialSerif,
                                fontWeight = FontWeight.Bold,
                                fontSize = 22.sp,
                                color = PidiseGoldLight,
                            )
                        }
                    }
                }
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(3.dp),
                ) {
                    Text(
                        text = author.name,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = author.role.get(language),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.secondary,
                    )
                }
            }

            Text(
                text = author.bio.get(language),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                author.highlights.forEach { highlight ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = PidiseGold,
                            modifier = Modifier.size(16.dp),
                        )
                        Text(
                            text = highlight.get(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BibliographyRow(
    book: Book,
    language: AppLanguage,
    onClick: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(role = Role.Button, onClick = onClick)
            .testTag("authors_book_${book.id}"),
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Image(
                painter = painterResource(id = book.coverRes),
                contentDescription = book.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .width(52.dp)
                    .aspectRatio(2f / 3f)
                    .clip(RoundedCornerShape(4.dp)),
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp),
            ) {
                Text(
                    text = "${book.languageBadge.get(language)} · ISBN ${book.isbn13}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                )
                Text(
                    text = book.shortTitle,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = "${book.publisher} · ${book.publicationYear}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = if (language == AppLanguage.EN) "Open book details" else "Voir le livre",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp),
            )
        }
    }
}
