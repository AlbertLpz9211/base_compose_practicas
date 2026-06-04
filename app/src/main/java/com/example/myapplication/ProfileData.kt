package com.example.myapplication

data class UserProfile(
    val name: String,
    val handle: String,
    val postsCount: Int,
    val followersCount: Int,
    val followingCount: Int
)

data class Post(
    val id: Int,
    val content: String,
    val likes: Int
)

object ProfileSampleData {
    val user = UserProfile(
        name = "María González",
        handle = "@mariag_dev",
        postsCount = 128,
        followersCount = 3_420,
        followingCount = 215
    )

    val posts = (1..20).map { index ->
        Post(
            id = index,
            content = "Post número $index — en una app real aquí iría el texto completo del post.",
            likes = index * 17
        )
    }
}
