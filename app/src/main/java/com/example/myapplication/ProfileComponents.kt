package com.example.myapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

@Composable
fun UserAvatar(
    size: Int = 96,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(size.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "MG",
            fontSize = (size / 4).sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
fun ProfileStats(
    profile: UserProfile,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        StatItem(count = profile.postsCount, label = "Posts")
        StatItem(count = profile.followersCount, label = "Seguidores")
        StatItem(count = profile.followingCount, label = "Siguiendo")
    }
}

@Composable
private fun StatItem(count: Int, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.defaultMinSize(minWidth = 64.dp, minHeight = 48.dp)
    ) {
        Text(
            text = formatCount(count),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = label,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

private fun formatCount(count: Int): String = when {
    count >= 1_000_000 -> "${count / 1_000_000}M"
    count >= 1_000     -> "${count / 1_000}.${(count % 1_000) / 100}K"
    else               -> count.toString()
}

@Composable
fun PostCard(
    post: Post,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = post.content,
                fontSize = 14.sp,
                lineHeight = 20.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "${post.likes} me gusta",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Preview(name = "Avatar — 96dp (compact)")
@Composable
private fun AvatarCompactPreview() {
    MyApplicationTheme { UserAvatar(size = 96) }
}

@Preview(name = "Avatar — 128dp (expanded)")
@Composable
private fun AvatarExpandedPreview() {
    MyApplicationTheme { UserAvatar(size = 128) }
}

@Preview(name = "ProfileStats")
@Composable
private fun StatsPreview() {
    MyApplicationTheme {
        Surface {
            ProfileStats(profile = ProfileSampleData.user, modifier = Modifier.padding(16.dp))
        }
    }
}

@Preview(name = "PostCard")
@Composable
private fun PostCardPreview() {
    MyApplicationTheme {
        PostCard(post = ProfileSampleData.posts.first(), modifier = Modifier.padding(16.dp))
    }
}
