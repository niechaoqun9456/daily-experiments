package com.example.materialyouhome.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.materialyouhome.R

val WindowBackground = Color(0xFF121115)
val SurfaceBar = Color(0xFF222126)
val AvatarFill = Color(0x66CBB7FF)
val HeroStart = Color(0xFF6136BB)
val HeroEnd = Color(0xFF9C3870)
val HeroGlow = Color(0x666136BB)
val EyebrowWhite = Color(0xB3FFFFFF)
val ExploreFill = Color(0x33FFFFFF)
val RecentDesign = Color(0xFFE9DAFF)
val RecentProjects = Color(0xFFE1D8F5)
val RecentArchive = Color(0xFF28272C)
val OnRecentLight = Color(0xFF310064)
val IconBoxFill = Color(0x33CBB7FF)
val SubtitleWhite = Color(0x80FFFFFF)
val DividerWhite = Color(0x14FFFFFF)
val NavIndicator = Color(0xFF8155E2)
val FabFill = Color(0xFFE9DAFF)

val InterFontFamily = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium),
    Font(R.font.inter_semibold, FontWeight.SemiBold),
    Font(R.font.inter_bold, FontWeight.Bold),
)

private val DarkColors = darkColorScheme(
    background = WindowBackground,
    surface = SurfaceBar,
    onBackground = Color.White,
    onSurface = Color.White,
    primary = NavIndicator,
)

@Composable
fun MaterialYouHomeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColors,
        content = content,
    )
}
