package ru.netology.nmedia.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import ru.netology.nmedia.dto.Post

@Entity
data class PostEntity(
    @ColumnInfo
    @PrimaryKey(autoGenerate = true)
    val id: Long,
    val author: String,
    val content: String,
    val published: String,
    val likes: Int = 0,
    val likedByMe: Boolean = false,
    val shareCount: Int = 0,
    val viewsCount: Int = 0,
    val videoURL: String
) {
    fun toPost(): Post =
        Post(
            id = id,
            author = author,
            content = content,
            published = published,
            likes = likes,
            likedByMe = likedByMe,
            shareCount = shareCount,
            viewsCount = viewsCount,
            videoURL = videoURL
        )

    companion object {
        fun fromPost(post: Post): PostEntity =
            with(post) {
                PostEntity(
                    id = id,
                    author = author,
                    content = content,
                    published = published,
                    likes = likes,
                    likedByMe = likedByMe,
                    shareCount = shareCount,
                    viewsCount = viewsCount,
                    videoURL = videoURL
                )
            }
    }
}
