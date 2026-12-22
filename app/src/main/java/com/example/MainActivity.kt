package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.HelpOutline
import androidx.compose.material.icons.automirrored.rounded.Help
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.ReaderComment
import com.example.model.AppLanguage
import com.example.model.AppTab
import com.example.model.PidiseUiState
import com.example.ui.PidiseViewModel
import com.example.ui.components.LanguageTogglePill
import com.example.ui.components.PidiseWordmark
import com.example.ui.components.shareAppCatalog
import com.example.ui.screens.AuthorsScreen
import com.example.ui.screens.BookDetailScreen
import com.example.ui.screens.BooksScreen
import com.example.ui.screens.CommentsScreen
import com.example.ui.screens.FaqScreen
import com.example.ui.theme.PidisePressTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PidisePressTheme {
                PidisePressApp()
            }
        }
    }
}

private data class NavDestination(
    val tab: AppTab,
    val labelEn: String,
    val labelFr: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
)

private val Destinations = listOf(
    NavDestination(
        tab = AppTab.BOOKS,
        labelEn = "Books",
        labelFr = "Livres",
        selectedIcon = Icons.Rounded.MenuBook,
        unselectedIcon = Icons.Outlined.MenuBook,
        testTag = "nav_books",
    ),
    NavDestination(
        tab = AppTab.AUTHORS,
        labelEn = "Authors",
        labelFr = "Auteurs",
        selectedIcon = Icons.Rounded.Group,
        unselectedIcon = Icons.Outlined.Group,
        testTag = "nav_authors",
    ),
    NavDestination(
        tab = AppTab.COMMENTS,
        labelEn = "Comments",
        labelFr = "Avis",
        selectedIcon = Icons.Rounded.ChatBubble,
        unselectedIcon = Icons.Outlined.ChatBubbleOutline,
        testTag = "nav_comments",
    ),
    NavDestination(
        tab = AppTab.FAQ,
        labelEn = "FAQ",
        labelFr = "FAQ",
        selectedIcon = Icons.AutoMirrored.Rounded.Help,
        unselectedIcon = Icons.AutoMirrored.Outlined.HelpOutline,
        testTag = "nav_faq",
    ),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PidisePressApp(
    viewModel: PidiseViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val comments by viewModel.comments.collectAsStateWithLifecycle()
    val commentBookTarget by viewModel.commentBookTarget.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val showMessage: (String) -> Unit = remember(snackbarHostState, scope) {
        { message ->
            scope.launch {
                snackbarHostState.currentSnackbarData?.dismiss()
                snackbarHostState.showSnackbar(message)
            }
        }
    }

    val selectedBook = uiState.selectedBook

    AnimatedContent(
        targetState = selectedBook,
        transitionSpec = {
            if (targetState != null) {
                (slideInHorizontally { it / 4 } + fadeIn()) togetherWith fadeOut()
            } else {
                fadeIn() togetherWith (slideOutHorizontally { it / 4 } + fadeOut())
            }
        },
        label = "detail_transition",
    ) { book ->
        if (book != null) {
            val bookComments = remember(comments, book.id) {
                comments.filter { it.bookId == book.id }
            }
            BookDetailScreen(
                book = book,
                language = uiState.language,
                isBookmarked = book.id in uiState.bookmarkedIds,
                snackbarHostState = snackbarHostState,
                onBack = viewModel::closeBookDetail,
                onBookmarkToggle = { viewModel.toggleBookmark(book.id) },
                onLanguageToggle = viewModel::toggleLanguage,
                onShowMessage = showMessage,
                comments = bookComments,
                onOpenComments = { viewModel.openCommentsForBook(book.id) },
            )
        } else {
            MainShell(
                uiState = uiState,
                comments = comments,
                commentBookTarget = commentBookTarget,
                snackbarHostState = snackbarHostState,
                onTabSelect = viewModel::selectTab,
                onLanguageToggle = viewModel::toggleLanguage,
                onBookClick = viewModel::openBookDetail,
                onFilterChange = viewModel::selectFilter,
                onBookmarkToggle = viewModel::toggleBookmark,
                onToggleFaq = viewModel::toggleFaq,
                onSelectCommentBookTarget = viewModel::setCommentBookTarget,
                onAddComment = { bookId, name, msg, rating ->
                    viewModel.addComment(bookId, name, msg, rating)
                },
                onDeleteComment = { id -> viewModel.deleteComment(id) },
                onShowMessage = showMessage,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MainShell(
    uiState: PidiseUiState,
    comments: List<ReaderComment>,
    commentBookTarget: String,
    snackbarHostState: SnackbarHostState,
    onTabSelect: (AppTab) -> Unit,
    onLanguageToggle: () -> Unit,
    onBookClick: (String) -> Unit,
    onFilterChange: (com.example.model.BookFilter) -> Unit,
    onBookmarkToggle: (String) -> Unit,
    onToggleFaq: (String) -> Unit,
    onSelectCommentBookTarget: (String) -> Unit,
    onAddComment: (bookId: String, authorName: String, message: String, rating: Int) -> Unit,
    onDeleteComment: (Long) -> Unit,
    onShowMessage: (String) -> Unit,
) {
    val context = LocalContext.current

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            topBar = {
                Column {
                    TopAppBar(
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.surface,
                            scrolledContainerColor = MaterialTheme.colorScheme.surface,
                        ),
                        title = { PidiseWordmark() },
                        actions = {
                            LanguageTogglePill(
                                language = uiState.language,
                                onToggle = onLanguageToggle,
                                testTag = "topbar_language_toggle",
                            )
                            IconButton(
                                onClick = { shareAppCatalog(context, uiState.books, uiState.language) },
                                modifier = Modifier
                                    .padding(end = 4.dp)
                                    .testTag("topbar_share_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Share,
                                    contentDescription = if (uiState.language == AppLanguage.EN) {
                                        "Share Pidise Press"
                                    } else {
                                        "Partager Pidise Press"
                                    },
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(22.dp),
                                )
                            }
                        },
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                }
            },
            bottomBar = {
                if (!useRail) {
                    Column {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 0.dp,
                        ) {
                            Destinations.forEach { dest ->
                                val selected = uiState.activeTab == dest.tab
                                val label = if (uiState.language == AppLanguage.EN) {
                                    dest.labelEn
                                } else {
                                    dest.labelFr
                                }
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { onTabSelect(dest.tab) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) {
                                                dest.selectedIcon
                                            } else {
                                                dest.unselectedIcon
                                            },
                                            contentDescription = label,
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = label,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                        selectedTextColor = MaterialTheme.colorScheme.onBackground,
                                        indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    ),
                                    modifier = Modifier.testTag(dest.testTag),
                                )
                            }
                        }
                    }
                }
            },
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                if (useRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxHeight(),
                    ) {
                        Destinations.forEach { dest ->
                            val selected = uiState.activeTab == dest.tab
                            val label = if (uiState.language == AppLanguage.EN) {
                                dest.labelEn
                            } else {
                                dest.labelFr
                            }
                            NavigationRailItem(
                                selected = selected,
                                onClick = { onTabSelect(dest.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) {
                                            dest.selectedIcon
                                        } else {
                                            dest.unselectedIcon
                                        },
                                        contentDescription = label,
                                    )
                                },
                                label = { Text(text = label, maxLines = 1) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                    selectedTextColor = MaterialTheme.colorScheme.onBackground,
                                    indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                ),
                                modifier = Modifier.testTag("${dest.testTag}_rail"),
                            )
                        }
                    }
                    VerticalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                }

                AnimatedContent(
                    targetState = uiState.activeTab,
                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                    label = "tab_content",
                    modifier = Modifier.weight(1f),
                ) { tab ->
                    when (tab) {
                        AppTab.BOOKS -> BooksScreen(
                            uiState = uiState,
                            onBookClick = onBookClick,
                            onFilterChange = onFilterChange,
                            onLanguageToggle = onLanguageToggle,
                            onBookmarkToggle = onBookmarkToggle,
                            onShowMessage = onShowMessage,
                        )

                        AppTab.AUTHORS -> AuthorsScreen(
                            uiState = uiState,
                            onBookClick = onBookClick,
                        )

                        AppTab.COMMENTS -> CommentsScreen(
                            uiState = uiState,
                            comments = comments,
                            selectedBookTarget = commentBookTarget,
                            onSelectBookTarget = onSelectCommentBookTarget,
                            onAddComment = onAddComment,
                            onDeleteComment = onDeleteComment,
                            onShowMessage = onShowMessage,
                        )

                        AppTab.FAQ -> FaqScreen(
                            uiState = uiState,
                            onToggleFaq = onToggleFaq,
                            onBrowseBooks = { onTabSelect(AppTab.BOOKS) },
                        )
                    }
                }
            }
        }
    }
}
