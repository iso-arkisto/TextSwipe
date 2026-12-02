package com.yourname.textswipe.domain.usecase

import com.yourname.textswipe.domain.model.FeedItem
import com.yourname.textswipe.domain.repository.BookmarkRepository
import com.yourname.textswipe.domain.repository.FeedRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.mapLatest
import javax.inject.Inject

class GetBookmarksUseCase @Inject constructor(
    private val bookmarkRepository: BookmarkRepository,
    private val feedRepository: FeedRepository
) {
    @OptIn(ExperimentalCoroutinesApi::class)
    operator fun invoke(): Flow<List<FeedItem>> {
        return bookmarkRepository.getAllBookmarks().mapLatest { bookmarks ->
            bookmarks.mapNotNull { bookmark ->
                feedRepository.getItemById(bookmark.itemId)
            }
        }
    }
}