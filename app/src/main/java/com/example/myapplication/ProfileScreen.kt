package com.example.myapplication

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

@Composable
fun ProfileScreen(
    windowSizeClass: WindowSizeClass,
    profile: UserProfile = ProfileSampleData.user,
    posts: List<Post> = ProfileSampleData.posts
) {
    when (windowSizeClass.widthSizeClass) {
        WindowWidthSizeClass.Compact ->
            ProfileCompact(profile = profile, posts = posts)

        WindowWidthSizeClass.Medium,
        WindowWidthSizeClass.Expanded ->
            ProfileWide(
                profile = profile,
                posts = posts,
                isExpanded = windowSizeClass.widthSizeClass == WindowWidthSizeClass.Expanded
            )

        else -> ProfileCompact(profile = profile, posts = posts)
    }
}

@Composable
private fun ProfileCompact(
    profile: UserProfile,
    posts: List<Post>
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ){
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            top = 16.dp,
            start = 20.dp,
            end = 20.dp,
            bottom = 32.dp
        ),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            ProfileHeader(
                profile = profile,
                avatarSize = 100,
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            Spacer(modifier = Modifier.height(4.dp))
            ProfileStats(profile = profile)
            Spacer(modifier = Modifier.height(4.dp))
            HorizontalDivider()
        }
        item {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Publicaciones",
                fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }

        items(posts, key = { it.id }) { post ->
            PostCard(post = post)
        }
      }
    }
}

@Composable
private fun ProfileWide(
    profile: UserProfile,
    posts: List<Post>,
    isExpanded: Boolean
) {
    Row(modifier = Modifier.fillMaxSize()) {
        val leftWeight  = if (isExpanded) 0.35f else 0.40f
        val rightWeight = if (isExpanded) 0.65f else 0.60f

        Column(
            modifier = Modifier
                .fillMaxHeight()
                .weight(leftWeight)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(modifier = Modifier.height(32.dp))
            UserAvatar(size = if (isExpanded) 128 else 96)
            Spacer(modifier = Modifier.height(16.dp))
            ProfileHeader(
                profile = profile,
                avatarSize = 0,
                showAvatar = false,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(24.dp))
            ProfileStats(profile = profile)
        }

        VerticalDivider(
            modifier = Modifier.fillMaxHeight(),
            color = MaterialTheme.colorScheme.outlineVariant
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxHeight()
                .weight(rightWeight),
            contentPadding = PaddingValues(top = 24.dp, start = 16.dp, end = 24.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Publicaciones",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
            items(posts, key = { it.id }) { post ->
                PostCard(post = post)
            }
        }
    }
}

@Composable
private fun ProfileHeader(
    profile: UserProfile,
    avatarSize: Int,
    showAvatar: Boolean = true,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (showAvatar && avatarSize > 0) {
            UserAvatar(size = avatarSize)
            Spacer(modifier = Modifier.height(12.dp))
        }
        Text(text = profile.name, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = profile.handle,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
private fun fakeWindowSizeClass(widthDp: Int): WindowSizeClass =
    WindowSizeClass.calculateFromSize(
        DpSize(width = widthDp.dp, height = 800.dp)
    )

@Preview(name = "ProfileScreen — Compact (teléfono portrait)", device = Devices.PHONE, showSystemUi = true)
@Composable
private fun ProfileScreenCompactPreview() {
    MyApplicationTheme { ProfileScreen(windowSizeClass = fakeWindowSizeClass(412)) }
}

@Preview(name = "ProfileScreen — Medium (landscape / tablet pequeña)", widthDp = 700, heightDp = 500)
@Composable
private fun ProfileScreenMediumPreview() {
    MyApplicationTheme { ProfileScreen(windowSizeClass = fakeWindowSizeClass(700)) }
}

@Preview(name = "ProfileScreen — Expanded (tablet grande)", device = Devices.TABLET, showSystemUi = true)
@Composable
private fun ProfileScreenExpandedPreview() {
    MyApplicationTheme { ProfileScreen(windowSizeClass = fakeWindowSizeClass(1280)) }
}
