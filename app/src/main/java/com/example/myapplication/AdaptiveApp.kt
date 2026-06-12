package com.example.myapplication

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.material3.Surface
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.myapplication.ui.theme.MyApplicationTheme

@Composable
fun AdaptiveApp(windowSizeClass: WindowSizeClass) {
    Surface(
        modifier = Modifier.fillMaxSize()
    )
    {
        when (windowSizeClass.widthSizeClass){
            WindowWidthSizeClass.Compact -> CompactLayout()
            WindowWidthSizeClass.Medium -> MediumLayout()
            WindowWidthSizeClass.Expanded -> ExpandedLayout()
        }
    }
}