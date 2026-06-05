package com.example.myapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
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
    var isClicked by remember { mutableStateOf(false) }
    
    Box(
        modifier = modifier
            .size(size.dp)
            .clip(CircleShape)
            .background(
                if (isClicked) MaterialTheme.colorScheme.secondary 
                else MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
            )
            .clickable { isClicked = !isClicked },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "MG",
            fontSize = (size / 4).sp,
            fontWeight = FontWeight.Bold,
            color = if (isClicked) Color.White else MaterialTheme.colorScheme.primary,
            fontFamily = FontFamily.SansSerif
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
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif
        )
        Text(
            text = label,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontFamily = FontFamily.SansSerif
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
    var likes by remember { mutableIntStateOf(post.likes) }
    var isLiked by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { 
                isLiked = !isLiked
                if (isLiked) likes++ else likes--
            },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isLiked) MaterialTheme.colorScheme.primaryContainer 
                             else MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = post.content,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                fontFamily = FontFamily.SansSerif
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "$likes me gusta${if (isLiked) " ❤️" else ""}",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = if (isLiked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary,
                fontFamily = FontFamily.SansSerif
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
