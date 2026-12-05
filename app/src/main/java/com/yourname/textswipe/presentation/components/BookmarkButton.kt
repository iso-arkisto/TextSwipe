package com.yourname.textswipe.presentation.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.yourname.textswipe.R

@Composable
fun BookmarkButton(
    modifier: Modifier = Modifier,
    iconModifier: Modifier = Modifier,
    onClick: () -> Unit,
    isBookmarked: Boolean
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            modifier = iconModifier,
            imageVector = if(isBookmarked) {
                Icons.Default.Bookmark
            } else {
                Icons.Default.BookmarkBorder
            },
            contentDescription = if(isBookmarked) {
                stringResource(R.string.remove_from_bookmarks)
            } else {
                stringResource(R.string.save_to_bookmarks)
            },
            tint = MaterialTheme.colorScheme.primary
        )
    }
}