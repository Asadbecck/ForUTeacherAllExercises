package uz.ttpu.composepractice

import android.os.Build
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex

private val galleryIcon get() = android.R.drawable.ic_menu_gallery

// Modifier order: padding BEFORE background = margin outside the color
@Composable
fun Question1() {
    Text("Hi", Modifier.padding(16.dp).background(Color.Yellow))
}

// padding AFTER background = color also covers the padding
@Composable
fun Question2() {
    Text("Hi", Modifier.background(Color.Yellow).padding(16.dp))
}

// First box: click area includes padding. Second box: click area is only the 24dp.
@Composable
fun Question3(onIconClick: () -> Unit) {
    Box(Modifier.clickable { onIconClick() }.padding(12.dp).size(24.dp))
    Box(Modifier.padding(12.dp).clickable { onIconClick() }.size(24.dp))
}

@Composable
fun Question4(onContinueClick: () -> Unit) {
    Button(onClick = onContinueClick, modifier = Modifier.fillMaxWidth()) {
        Text("Continue")
    }
}

@Composable
fun Question5() {
    Box(Modifier.size(12.dp).background(Color.Green))
}

@Composable
fun Question6() {
    Column(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Text("Card content")
    }
}

@Composable
fun Question7() {
    Column(
        Modifier
            .background(Color(0xFFEADDFF), RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Text("Product card")
    }
}

@Composable
fun Question8() {
    val shape = RoundedCornerShape(12.dp)
    Column(
        Modifier
            .border(1.dp, MaterialTheme.colorScheme.primary, shape)
            .background(Color(0xFFEADDFF), shape)
            .padding(16.dp)
    ) {
        Text("Product card with border")
    }
}

@Composable
fun Question9() {
    Box(Modifier.offset(x = 4.dp, y = 2.dp)) {
        Text("Tooltip")
    }
}

@Composable
fun Question10() {
    var isEnabled by remember { mutableStateOf(false) }
    Row(Modifier.fillMaxWidth()) {
        Text("Enable notifications", Modifier.weight(2f))
        Switch(isEnabled, { isEnabled = it }, Modifier.weight(1f))
    }
}

@Composable
fun Question11() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Image(
            painter = painterResource(galleryIcon),
            contentDescription = null,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Composable
fun UserAvatar(name: String, modifier: Modifier = Modifier) {
    Box(modifier.size(48.dp).clip(CircleShape).background(Color.LightGray)) {
        Text(name.first().toString(), Modifier.align(Alignment.Center))
    }
}

@Composable
fun Question12() {
    UserAvatar("Mukhammadamin", Modifier.padding(8.dp))
}

@Composable
fun Question13() {
    Box(Modifier.fillMaxSize()) {
        Text("Loading…", Modifier.fillMaxSize().wrapContentSize(Alignment.Center))
    }
}

@Composable
fun Question14() {
    Image(
        painter = painterResource(galleryIcon),
        contentDescription = "Product photo",
        modifier = Modifier.fillMaxWidth().aspectRatio(16f / 9f),
        contentScale = ContentScale.Crop
    )
}

@Composable
fun Question15() {
    Box(
        Modifier
            .size(56.dp)
            .border(2.dp, MaterialTheme.colorScheme.primary, CircleShape)
            .padding(2.dp)
            .clip(CircleShape)
            .background(Color.LightGray),
        contentAlignment = Alignment.Center
    ) {
        Text("M", color = Color.White)
    }
}

@Composable
fun Question16() {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        repeat(30) { Text("Settings Row #$it", Modifier.padding(16.dp)) }
    }
}

@Composable
fun Question17() {
    Row(
        Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        listOf("All", "Electronics", "Books", "Clothing", "Sports").forEach {
            Text(it, Modifier.padding(12.dp))
        }
    }
}

@Composable
fun Question18(onSubmit: () -> Unit) {
    Button(onClick = onSubmit, modifier = Modifier.testTag("submit_button")) {
        Text("Submit")
    }
}

@Composable
fun Question19() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(width = 1.dp, height = 24.dp).background(Color.Gray))
        Icon(Icons.Default.Warning, contentDescription = "Warning")
    }
}

@Composable
fun Question20(isVisible: Boolean) {
    val animatedAlpha by animateFloatAsState(if (isVisible) 1f else 0f, label = "alpha")
    Box(
        Modifier
            .size(100.dp)
            .graphicsLayer { alpha = animatedAlpha }
            .background(Color.Blue)
    )
}

@Composable
fun Question21(angle: Float, scaleFactor: Float) {
    Box(
        Modifier
            .size(64.dp)
            .graphicsLayer {
                rotationZ = angle
                scaleX = scaleFactor
                scaleY = scaleFactor
            }
            .background(Color.Cyan)
    )
}

@Composable
fun Question22(isBeingDragged: Boolean) {
    Box(Modifier.size(200.dp)) {
        Box(
            Modifier
                .size(120.dp)
                .zIndex(if (isBeingDragged) 1f else 0f)
                .background(Color.Red)
        )
        Box(
            Modifier
                .offset(20.dp, 20.dp)
                .size(120.dp)
                .zIndex(0f)
                .background(Color.Green)
        )
    }
}

fun Modifier.dashedBorder(color: Color, strokeWidth: Dp): Modifier = drawBehind {
    val stroke = Stroke(
        width = strokeWidth.toPx(),
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
    )
    drawRect(color, style = stroke)
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun Question24(onSelect: () -> Unit, onMenu: () -> Unit) {
    Box(
        Modifier
            .size(48.dp)
            .combinedClickable(onClick = onSelect, onLongClick = onMenu)
            .background(Color.Magenta)
    )
}

@Composable
fun Question25() {
    Box(Modifier.size(60.dp)) {
        Box(Modifier.requiredSize(100.dp).background(Color.Red))
    }
}

@Composable
fun Question26() {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp)) {
        items(20) { Text("Message #$it", Modifier.padding(vertical = 8.dp)) }
    }
}

@Composable
fun Question27() {
    Box {
        Box(
            Modifier
                .matchParentSize()
                .background(Color.Yellow.copy(alpha = 0.4f), CircleShape)
        )
        Image(painterResource(galleryIcon), "Avatar", Modifier.size(120.dp))
    }
}

@Composable
fun RowScope.MyRow() {
    Text("A", Modifier.weight(1f))
    Text("B", Modifier.weight(1f))
}

@Composable
fun Question29() {
    var query by remember { mutableStateOf("") }
    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        TextField(query, { query = it }, Modifier.fillMaxWidth(0.8f))
    }
}

@Composable
fun Question30() {
    Box(Modifier.size(100.dp).clip(RoundedCornerShape(20.dp)).background(Color.Cyan))
}

@Composable
fun AppTheme(
    darkTheme: Boolean = false,
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> darkColorScheme()
        else -> lightColorScheme()
    }
    MaterialTheme(colorScheme = colorScheme, content = content)
}

@Composable
fun Question36(onSave: () -> Unit, onPreview: () -> Unit, onCancel: () -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onSave) { Text("Save") }
        FilledTonalButton(onPreview) { Text("Preview") }
        OutlinedButton(onCancel) { Text("Cancel") }
    }
}

@Composable
fun AdaptiveNavigation(
    widthSizeClass: WindowWidthSizeClass,
    content: @Composable () -> Unit
) {
    when (widthSizeClass) {
        WindowWidthSizeClass.Compact -> Column(Modifier.fillMaxSize()) {
            Box(Modifier.weight(1f)) { content() }
            NavigationBar {}
        }
        WindowWidthSizeClass.Medium -> Row(Modifier.fillMaxSize()) {
            NavigationRail {}
            Box(Modifier.weight(1f)) { content() }
        }
        WindowWidthSizeClass.Expanded -> PermanentNavigationDrawer(
            drawerContent = {
                PermanentDrawerSheet {
                    NavigationDrawerItem(
                        label = { Text("Home") },
                        selected = true,
                        onClick = {}
                    )
                }
            },
            content = content
        )
    }
}

@Composable
fun Counter(count: Int, onIncrement: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier) {
        Text("$count")
        Button(onIncrement) { Text("Increment") }
    }
}

@Composable
fun CounterScreen() {
    var count by remember { mutableIntStateOf(0) }
    Counter(count, { count++ })
}
