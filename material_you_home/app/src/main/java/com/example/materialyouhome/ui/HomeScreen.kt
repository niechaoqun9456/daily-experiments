package com.example.materialyouhome.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.materialyouhome.HomeTab
import com.example.materialyouhome.HomeUiState
import com.example.materialyouhome.R
import com.example.materialyouhome.ui.theme.DividerWhite
import com.example.materialyouhome.ui.theme.ExploreFill
import com.example.materialyouhome.ui.theme.EyebrowWhite
import com.example.materialyouhome.ui.theme.FabFill
import com.example.materialyouhome.ui.theme.HeroEnd
import com.example.materialyouhome.ui.theme.HeroGlow
import com.example.materialyouhome.ui.theme.HeroStart
import com.example.materialyouhome.ui.theme.IconBoxFill
import com.example.materialyouhome.ui.theme.InterFontFamily
import com.example.materialyouhome.ui.theme.NavIndicator
import com.example.materialyouhome.ui.theme.OnRecentLight
import com.example.materialyouhome.ui.theme.RecentArchive
import com.example.materialyouhome.ui.theme.RecentDesign
import com.example.materialyouhome.ui.theme.RecentProjects
import com.example.materialyouhome.ui.theme.SubtitleWhite
import com.example.materialyouhome.ui.theme.SurfaceBar
import com.example.materialyouhome.ui.theme.WindowBackground

private val HeroShape = RoundedCornerShape(28.dp)
private val RecentShape = RoundedCornerShape(16.dp)
private val IconShape = RoundedCornerShape(12.dp)
private val FabShape = RoundedCornerShape(16.dp)

@Composable
fun HomeScreen(
    state: HomeUiState,
    onTabSelected: (HomeTab) -> Unit,
    onAction: (String) -> Unit,
    onSnackbarShown: () -> Unit,
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val navigationBarPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    LaunchedEffect(state.snackbarMessage) {
        val message = state.snackbarMessage ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(message)
        onSnackbarShown()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WindowBackground),
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            TopAppBar()
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
            ) {
                Spacer(modifier = Modifier.height(16.dp))
                HeroCard(onExplore = { onAction("Explore") })
                Spacer(modifier = Modifier.height(20.dp))
                RecentSection(
                    onCardClick = { label -> onAction("Opened $label") },
                )
                Spacer(modifier = Modifier.height(24.dp))
                ListSection(
                    onRowClick = { title -> onAction(title) },
                )
                Spacer(modifier = Modifier.height(88.dp))
            }
            BottomNavBar(
                selectedTab = state.selectedTab,
                onTabSelected = onTabSelected,
            )
        }

        CreateFab(
            onClick = { onAction("Create") },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 16.dp, bottom = 80.dp + 16.dp + navigationBarPadding),
        )

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 80.dp + navigationBarPadding),
        )
    }
}

@Composable
private fun TopAppBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .height(64.dp)
            .background(SurfaceBar)
            .padding(start = 24.dp, end = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = "For You",
            style = TextStyle(
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 22.sp,
                color = Color.White,
            ),
            modifier = Modifier.weight(1f),
        )
        Image(
            painter = painterResource(R.drawable.avatar_circle),
            contentDescription = "Profile",
            modifier = Modifier.size(36.dp),
        )
    }
}

@Composable
private fun HeroCard(onExplore: () -> Unit) {
    Box(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .height(200.dp)
            .purpleGlow(cornerRadius = 28.dp, offsetY = 12.dp, blur = 32.dp)
            .shadow(
                elevation = 16.dp,
                shape = HeroShape,
                clip = false,
                ambientColor = HeroGlow,
                spotColor = HeroGlow,
            )
            .clip(HeroShape)
            .background(
                Brush.horizontalGradient(
                    colors = listOf(HeroStart, HeroEnd),
                ),
            ),
    ) {
        Column(
            modifier = Modifier.padding(start = 24.dp, top = 24.dp),
        ) {
            Text(
                text = "Dynamic Color",
                style = TextStyle(
                    fontFamily = InterFontFamily,
                    fontWeight = FontWeight.Medium,
                    fontSize = 13.sp,
                    color = EyebrowWhite,
                ),
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Material You 3\nis here",
                style = TextStyle(
                    fontFamily = InterFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 28.sp,
                    lineHeight = 34.sp,
                    color = Color.White,
                ),
            )
        }
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 24.dp, bottom = 16.dp)
                .size(width = 100.dp, height = 36.dp)
                .clip(CircleShape)
                .background(ExploreFill)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = ripple(color = Color.White),
                    role = Role.Button,
                    onClick = onExplore,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "Explore",
                style = TextStyle(
                    fontFamily = InterFontFamily,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                ),
            )
        }
    }
}

@Composable
private fun RecentSection(onCardClick: (String) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Recent",
            style = TextStyle(
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp,
                color = Color.White,
            ),
            modifier = Modifier.padding(start = 16.dp),
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            RecentCard(
                label = "Design",
                background = RecentDesign,
                contentColor = OnRecentLight,
                onClick = { onCardClick("Design") },
                modifier = Modifier.weight(1f),
            )
            RecentCard(
                label = "Projects",
                background = RecentProjects,
                contentColor = OnRecentLight,
                onClick = { onCardClick("Projects") },
                modifier = Modifier.weight(1f),
            )
            RecentCard(
                label = "Archive",
                background = RecentArchive,
                contentColor = Color.White,
                onClick = { onCardClick("Archive") },
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun RecentCard(
    label: String,
    background: Color,
    contentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .height(100.dp)
            .clip(RecentShape)
            .background(background)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(),
                role = Role.Button,
                onClick = onClick,
            ),
    ) {
        Text(
            text = label,
            style = TextStyle(
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 15.sp,
                color = contentColor,
            ),
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 12.dp, bottom = 16.dp),
        )
    }
}

@Composable
private fun ListSection(onRowClick: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(SurfaceBar),
    ) {
        ListRow(
            title = "Settings",
            subtitle = "Manage preferences",
            showDivider = true,
            onClick = { onRowClick("Settings") },
        )
        ListRow(
            title = "Notifications",
            subtitle = "3 new alerts",
            showDivider = true,
            onClick = { onRowClick("Notifications") },
        )
        ListRow(
            title = "Privacy",
            subtitle = "Control your data",
            showDivider = false,
            onClick = { onRowClick("Privacy") },
        )
    }
}

@Composable
private fun ListRow(
    title: String,
    subtitle: String,
    showDivider: Boolean,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(color = Color.White),
                role = Role.Button,
                onClick = onClick,
            ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 16.dp, end = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(IconShape)
                    .background(IconBoxFill),
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = title,
                    style = TextStyle(
                        fontFamily = InterFontFamily,
                        fontWeight = FontWeight.Medium,
                        fontSize = 16.sp,
                        color = Color.White,
                    ),
                )
                Text(
                    text = subtitle,
                    style = TextStyle(
                        fontFamily = InterFontFamily,
                        fontWeight = FontWeight.Normal,
                        fontSize = 13.sp,
                        color = SubtitleWhite,
                    ),
                )
            }
        }
        if (showDivider) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 72.dp, end = 16.dp)
                    .fillMaxWidth()
                    .height(0.5.dp)
                    .background(DividerWhite),
            )
        }
    }
}

@Composable
private fun CreateFab(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .size(56.dp)
            .purpleGlow(cornerRadius = 16.dp, offsetY = 4.dp, blur = 16.dp)
            .shadow(
                elevation = 8.dp,
                shape = FabShape,
                clip = false,
                ambientColor = HeroGlow,
                spotColor = HeroGlow,
            )
            .clip(FabShape)
            .background(FabFill)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(color = OnRecentLight),
                role = Role.Button,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "+",
            style = TextStyle(
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = OnRecentLight,
                textAlign = TextAlign.Center,
            ),
        )
    }
}

@Composable
private fun BottomNavBar(
    selectedTab: HomeTab,
    onTabSelected: (HomeTab) -> Unit,
) {
    val navigationBarPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(SurfaceBar)
            .padding(bottom = navigationBarPadding)
            .height(80.dp),
    ) {
        HomeTab.entries.forEach { tab ->
            val selected = tab == selectedTab
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = ripple(color = Color.White),
                        role = Role.Tab,
                        onClick = { onTabSelected(tab) },
                    ),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Spacer(modifier = Modifier.height(12.dp))
                Box(
                    modifier = Modifier
                        .size(width = 64.dp, height = 32.dp)
                        .then(
                            if (selected) {
                                Modifier
                                    .clip(CircleShape)
                                    .background(NavIndicator)
                            } else {
                                Modifier
                            },
                        ),
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = tab.label,
                    style = TextStyle(
                        fontFamily = InterFontFamily,
                        fontWeight = if (selected) FontWeight.Medium else FontWeight.Normal,
                        fontSize = 12.sp,
                        color = if (selected) Color.White else SubtitleWhite,
                        textAlign = TextAlign.Center,
                    ),
                )
            }
        }
    }
}

private fun Modifier.purpleGlow(
    cornerRadius: Dp,
    offsetY: Dp,
    blur: Dp,
): Modifier = drawBehind {
    val paint = Paint().asFrameworkPaint().apply {
        isAntiAlias = true
        color = android.graphics.Color.TRANSPARENT
        setShadowLayer(
            blur.toPx(),
            0f,
            offsetY.toPx(),
            HeroGlow.toArgb(),
        )
    }
    drawIntoCanvas { canvas ->
        canvas.nativeCanvas.drawRoundRect(
            0f,
            0f,
            size.width,
            size.height,
            cornerRadius.toPx(),
            cornerRadius.toPx(),
            paint,
        )
    }
}
