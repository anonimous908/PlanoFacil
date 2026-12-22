package com.ztrene.planofacil.ui.editor.catalog

import androidx.annotation.StringRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme
import com.ztrene.planofacil.ui.editor.chrome.BlendedBlueprintImage
import com.ztrene.planofacil.ui.editor.chrome.EditorNavyBar

enum class CatalogCategory(@StringRes val labelRes: Int) {
    ALL(R.string.catalog_cat_all),
    KITCHEN(R.string.catalog_cat_kitchen),
    CONSTRUCTION(R.string.catalog_cat_construction),
    BEDROOM(R.string.catalog_cat_bedroom),
    BATHROOM(R.string.catalog_cat_bathroom),
    CUSTOM(R.string.catalog_cat_custom)
}

enum class CatalogSymbol {
    FRIDGE,
    SINK,
    STOVE,
    DRAWERS,
    DOOR,
    BED,
    WC,
    CUSTOM
}

data class CatalogModuleSpec(
    val id: String,
    @StringRes val nameRes: Int,
    @StringRes val dimensionsRes: Int,
    val category: CatalogCategory,
    val symbol: CatalogSymbol,
    val defaultWidthCm: Int,
    val defaultDepthCm: Int,
    val defaultHeightCm: Int
)

private val DefaultCatalogItems = listOf(
    CatalogModuleSpec(
        id = "fridge",
        nameRes = R.string.catalog_item_fridge,
        dimensionsRes = R.string.catalog_item_fridge_dim,
        category = CatalogCategory.KITCHEN,
        symbol = CatalogSymbol.FRIDGE,
        defaultWidthCm = 80,
        defaultDepthCm = 70,
        defaultHeightCm = 180
    ),
    CatalogModuleSpec(
        id = "sink",
        nameRes = R.string.catalog_item_sink,
        dimensionsRes = R.string.catalog_item_sink_dim,
        category = CatalogCategory.KITCHEN,
        symbol = CatalogSymbol.SINK,
        defaultWidthCm = 80,
        defaultDepthCm = 60,
        defaultHeightCm = 85
    ),
    CatalogModuleSpec(
        id = "stove",
        nameRes = R.string.catalog_item_stove,
        dimensionsRes = R.string.catalog_item_stove_dim,
        category = CatalogCategory.KITCHEN,
        symbol = CatalogSymbol.STOVE,
        defaultWidthCm = 76,
        defaultDepthCm = 60,
        defaultHeightCm = 85
    ),
    CatalogModuleSpec(
        id = "drawers",
        nameRes = R.string.catalog_item_drawers,
        dimensionsRes = R.string.catalog_item_drawers_dim,
        category = CatalogCategory.KITCHEN,
        symbol = CatalogSymbol.DRAWERS,
        defaultWidthCm = 60,
        defaultDepthCm = 60,
        defaultHeightCm = 85
    ),
    CatalogModuleSpec(
        id = "door",
        nameRes = R.string.catalog_item_door,
        dimensionsRes = R.string.catalog_item_door_dim,
        category = CatalogCategory.CONSTRUCTION,
        symbol = CatalogSymbol.DOOR,
        defaultWidthCm = 90,
        defaultDepthCm = 15,
        defaultHeightCm = 210
    ),
    CatalogModuleSpec(
        id = "bed",
        nameRes = R.string.catalog_item_bed,
        dimensionsRes = R.string.catalog_item_bed_dim,
        category = CatalogCategory.BEDROOM,
        symbol = CatalogSymbol.BED,
        defaultWidthCm = 190,
        defaultDepthCm = 135,
        defaultHeightCm = 55
    ),
    CatalogModuleSpec(
        id = "wc",
        nameRes = R.string.catalog_item_wc,
        dimensionsRes = R.string.catalog_item_wc_dim,
        category = CatalogCategory.BATHROOM,
        symbol = CatalogSymbol.WC,
        defaultWidthCm = 70,
        defaultDepthCm = 40,
        defaultHeightCm = 75
    ),
    CatalogModuleSpec(
        id = "custom",
        nameRes = R.string.catalog_item_custom,
        dimensionsRes = R.string.catalog_item_custom_dim,
        category = CatalogCategory.CUSTOM,
        symbol = CatalogSymbol.CUSTOM,
        defaultWidthCm = 80,
        defaultDepthCm = 60,
        defaultHeightCm = 85
    )
)

@Composable
fun CatalogoModulosScreen(
    modifier: Modifier = Modifier,
    onClose: () -> Unit = {},
    onSelectModule: (CatalogModuleSpec, String) -> Unit = { _, _ -> }
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(CatalogCategory.ALL) }
    val chipListState = rememberLazyListState()
    val showRightFade by remember { derivedStateOf { chipListState.canScrollForward } }

    val resolvedNames = DefaultCatalogItems.associateWith { stringResource(it.nameRes) }
    val filteredItems = DefaultCatalogItems.filter { item ->
        val matchesCategory = selectedCategory == CatalogCategory.ALL || item.category == selectedCategory
        val itemName = resolvedNames[item].orEmpty()
        val matchesQuery = searchQuery.isBlank() || itemName.contains(searchQuery.trim(), ignoreCase = true)
        matchesCategory && matchesQuery
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceContainerLow)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .height(172.dp)
                .padding(horizontal = 20.dp, vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            BlendedBlueprintImage(
                drawableRes = R.drawable.preview_vista_3d,
                contentDescription = null,
                alpha = 0.92f,
                boostWhiteKeying = true,
                modifier = Modifier.fillMaxSize()
            )
        }

        Surface(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLowest,
            shadowElevation = 10.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .navigationBarsPadding()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .defaultMinSize(minHeight = 48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable(role = Role.Button, onClick = onClose)
                            .padding(start = 4.dp, end = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = stringResource(R.string.catalog_back),
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.SemiBold
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    Text(
                        text = stringResource(R.string.catalog_title),
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = (-0.25).sp
                        ),
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )

                    IconButton(
                        onClick = onClose,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = stringResource(R.string.catalog_close),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }

                HorizontalDivider(
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.surfaceContainerHigh
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp, bottom = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .defaultMinSize(minHeight = 48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(MaterialTheme.colorScheme.surfaceContainer)
                            .padding(horizontal = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(22.dp)
                        )
                        Box(
                            modifier = Modifier.weight(1f),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            if (searchQuery.isEmpty()) {
                                Text(
                                    text = stringResource(R.string.catalog_search_placeholder),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            BasicTextField(
                                value = searchQuery,
                                onValueChange = { searchQuery = it },
                                singleLine = true,
                                textStyle = MaterialTheme.typography.bodyMedium.copy(
                                    color = MaterialTheme.colorScheme.onSurface
                                ),
                                cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    Box(modifier = Modifier.fillMaxWidth()) {
                        LazyRow(
                            state = chipListState,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            contentPadding = PaddingValues(start = 16.dp, end = 32.dp, top = 2.dp, bottom = 2.dp)
                        ) {
                            items(CatalogCategory.entries) { category ->
                                val isSelected = category == selectedCategory
                                Surface(
                                    onClick = { selectedCategory = category },
                                    modifier = Modifier
                                        .defaultMinSize(minHeight = 48.dp)
                                        .semantics {
                                            role = Role.Tab
                                            selected = isSelected
                                        },
                                    shape = CircleShape,
                                    color = if (isSelected) EditorNavyBar else MaterialTheme.colorScheme.surfaceContainer
                                ) {
                                    Box(
                                        modifier = Modifier.padding(horizontal = 16.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = stringResource(category.labelRes),
                                            style = MaterialTheme.typography.labelMedium.copy(
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold
                                            ),
                                            color = if (isSelected) {
                                                MaterialTheme.colorScheme.onPrimary
                                            } else {
                                                MaterialTheme.colorScheme.onSurfaceVariant
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        if (showRightFade) {
                            val sheetWhite = MaterialTheme.colorScheme.surfaceContainerLowest
                            Box(
                                modifier = Modifier
                                    .align(Alignment.CenterEnd)
                                    .width(36.dp)
                                    .height(52.dp)
                                    .background(
                                        Brush.horizontalGradient(
                                            colors = listOf(Color.Transparent, sheetWhite)
                                        )
                                    )
                            )
                        }
                    }
                }

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentPadding = PaddingValues(
                        start = 16.dp,
                        end = 16.dp,
                        top = 8.dp,
                        bottom = 24.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredItems, key = { it.id }) { item ->
                        val resolvedName = resolvedNames[item].orEmpty()
                        CatalogGridTile(
                            item = item,
                            name = resolvedName,
                            onClick = { onSelectModule(item, resolvedName) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CatalogGridTile(
    item: CatalogModuleSpec,
    name: String,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(156.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 2.dp, vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(76.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(MaterialTheme.colorScheme.surface),
            contentAlignment = Alignment.Center
        ) {
            CadSymbolCanvas(
                symbol = item.symbol,
                modifier = Modifier.size(56.dp)
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = name,
            style = MaterialTheme.typography.titleSmall.copy(
                fontWeight = FontWeight.SemiBold,
                lineHeight = 18.sp
            ),
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = stringResource(item.dimensionsRes),
            style = MaterialTheme.typography.labelMedium.copy(
                fontWeight = FontWeight.Medium,
                fontFeatureSettings = "tnum"
            ),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            maxLines = 1
        )
    }
}

private val CadInk = Color(0xFF1A1B23)
private val CadFill = Color(0xFFFAF8FF)
private val CadPrimary = Color(0xFF0037B0)
private val CadBlueTint = Color(0xFFDCE1FF)
private val CadSecondary = Color(0xFF4D5B94)
private val CadSubtle = Color(0xFF434655)
private val CadMuted = Color(0xFFC4C5D7)
private val CadContainer = Color(0xFFEDEDF9)

@Composable
private fun CadSymbolCanvas(
    symbol: CatalogSymbol,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val u = size.minDimension / 64f
        fun p(x: Float, y: Float) = Offset(x * u, y * u)
        fun s(w: Float, h: Float) = Size(w * u, h * u)
        fun r(rad: Float) = CornerRadius(rad * u, rad * u)

        when (symbol) {
            CatalogSymbol.FRIDGE -> {
                drawRoundRect(CadFill, p(12f, 10f), s(40f, 40f), r(4f))
                drawRoundRect(CadInk, p(12f, 10f), s(40f, 40f), r(4f), style = Stroke(2f * u))
                drawLine(CadInk, p(12f, 42f), p(52f, 42f), strokeWidth = 2f * u)
                drawLine(CadInk, p(32f, 42f), p(32f, 50f), strokeWidth = 1.5f * u)
                drawLine(CadPrimary, p(25f, 53f), p(29f, 53f), strokeWidth = 2.5f * u, cap = StrokeCap.Round)
                drawLine(CadPrimary, p(35f, 53f), p(39f, 53f), strokeWidth = 2.5f * u, cap = StrokeCap.Round)
                drawLine(CadSecondary, p(22f, 25f), p(42f, 25f), strokeWidth = 1.4f * u, cap = StrokeCap.Round)
                drawLine(CadSecondary, p(32f, 16f), p(32f, 34f), strokeWidth = 1.4f * u, cap = StrokeCap.Round)
                drawLine(CadSecondary, p(26f, 19f), p(38f, 31f), strokeWidth = 1.4f * u, cap = StrokeCap.Round)
                drawLine(CadSecondary, p(38f, 19f), p(26f, 31f), strokeWidth = 1.4f * u, cap = StrokeCap.Round)
            }

            CatalogSymbol.SINK -> {
                drawRoundRect(CadFill, p(8f, 14f), s(48f, 36f), r(4f))
                drawRoundRect(CadInk, p(8f, 14f), s(48f, 36f), r(4f), style = Stroke(2f * u))
                drawRoundRect(CadBlueTint, p(13f, 20f), s(21f, 25f), r(3f))
                drawRoundRect(CadInk, p(13f, 20f), s(21f, 25f), r(3f), style = Stroke(1.6f * u))
                drawCircle(Color.White, radius = 2.8f * u, center = p(23.5f, 32.5f))
                drawCircle(CadPrimary, radius = 2.8f * u, center = p(23.5f, 32.5f), style = Stroke(1.6f * u))
                drawLine(CadPrimary, p(23.5f, 14f), p(23.5f, 22f), strokeWidth = 2.4f * u, cap = StrokeCap.Round)
                listOf(21f, 26f, 31f, 36f, 41f).forEach { gy ->
                    drawLine(CadSubtle, p(39f, gy), p(51f, gy), strokeWidth = 1.5f * u, cap = StrokeCap.Round)
                }
            }

            CatalogSymbol.STOVE -> {
                drawRoundRect(CadFill, p(10f, 12f), s(44f, 40f), r(4f))
                drawRoundRect(CadInk, p(10f, 12f), s(44f, 40f), r(4f), style = Stroke(2f * u))
                drawLine(CadSubtle, p(10f, 45f), p(54f, 45f), strokeWidth = 1.5f * u)
                val burners = listOf(
                    Triple(22f, 23f, 6f to 2.2f),
                    Triple(42f, 23f, 5f to 2f),
                    Triple(22f, 36f, 5f to 2f),
                    Triple(42f, 36f, 6f to 2.2f)
                )
                burners.forEach { (cx, cy, radii) ->
                    drawCircle(CadInk, radius = radii.first * u, center = p(cx, cy), style = Stroke(1.8f * u))
                    drawCircle(CadPrimary, radius = radii.second * u, center = p(cx, cy))
                }
                listOf(20f, 28f, 36f, 44f).forEach { kx ->
                    drawCircle(CadSubtle, radius = 1.4f * u, center = p(kx, 48.5f))
                }
            }

            CatalogSymbol.DRAWERS -> {
                drawRoundRect(CadFill, p(12f, 12f), s(40f, 38f), r(3f))
                drawRoundRect(CadInk, p(12f, 12f), s(40f, 38f), r(3f), style = Stroke(2f * u))
                drawRoundRect(CadContainer, p(16f, 16f), s(32f, 30f), r(2f))
                drawRoundRect(CadMuted, p(16f, 16f), s(32f, 30f), r(2f), style = Stroke(1.3f * u))
                val dash = PathEffect.dashPathEffect(floatArrayOf(3f * u, 3f * u), 0f)
                drawLine(CadMuted, p(16f, 16f), p(48f, 46f), strokeWidth = 1.2f * u, pathEffect = dash)
                drawLine(CadMuted, p(48f, 16f), p(16f, 46f), strokeWidth = 1.2f * u, pathEffect = dash)
                drawLine(CadPrimary, p(24f, 54f), p(40f, 54f), strokeWidth = 2.6f * u, cap = StrokeCap.Round)
            }

            CatalogSymbol.DOOR -> {
                drawRect(CadInk, p(8f, 44f), s(10f, 7f))
                drawRect(CadInk, p(48f, 44f), s(8f, 7f))
                drawRoundRect(CadPrimary, p(18f, 14f), s(4.5f, 34f), r(1f))
                val arcDash = PathEffect.dashPathEffect(floatArrayOf(4f * u, 3f * u), 0f)
                drawArc(
                    color = CadSecondary,
                    startAngle = -90f,
                    sweepAngle = 90f,
                    useCenter = false,
                    topLeft = p(-4f, 15f),
                    size = s(52f, 58f),
                    style = Stroke(width = 1.8f * u, pathEffect = arcDash)
                )
                val thresholdDash = PathEffect.dashPathEffect(floatArrayOf(2f * u, 2f * u), 0f)
                drawLine(CadMuted, p(18f, 48f), p(48f, 48f), strokeWidth = 1.4f * u, pathEffect = thresholdDash)
            }

            CatalogSymbol.BED -> {
                drawRoundRect(CadFill, p(12f, 10f), s(40f, 44f), r(4f))
                drawRoundRect(CadInk, p(12f, 10f), s(40f, 44f), r(4f), style = Stroke(2f * u))
                drawRoundRect(CadInk, p(12f, 10f), s(40f, 5f), r(2f))
                drawRoundRect(CadBlueTint, p(16f, 18f), s(14f, 9f), r(2.5f))
                drawRoundRect(CadPrimary, p(16f, 18f), s(14f, 9f), r(2.5f), style = Stroke(1.5f * u))
                drawRoundRect(CadBlueTint, p(34f, 18f), s(14f, 9f), r(2.5f))
                drawRoundRect(CadPrimary, p(34f, 18f), s(14f, 9f), r(2.5f), style = Stroke(1.5f * u))
                drawLine(CadInk, p(12f, 33f), p(52f, 33f), strokeWidth = 1.6f * u)
                drawLine(CadMuted, p(12f, 38f), p(52f, 38f), strokeWidth = 1.4f * u)
            }

            CatalogSymbol.WC -> {
                drawRoundRect(CadContainer, p(18f, 10f), s(28f, 12f), r(3f))
                drawRoundRect(CadInk, p(18f, 10f), s(28f, 12f), r(3f), style = Stroke(2f * u))
                val bowlPath = Path().apply {
                    moveTo(20f * u, 22f * u)
                    lineTo(44f * u, 22f * u)
                    lineTo(44f * u, 37f * u)
                    cubicTo(44f * u, 47f * u, 39f * u, 54f * u, 32f * u, 54f * u)
                    cubicTo(25f * u, 54f * u, 20f * u, 47f * u, 20f * u, 37f * u)
                    close()
                }
                drawPath(bowlPath, color = CadFill)
                drawPath(bowlPath, color = CadInk, style = Stroke(2f * u))
                drawOval(CadBlueTint, topLeft = p(24.5f, 27.5f), size = s(15f, 21f))
                drawOval(CadPrimary, topLeft = p(24.5f, 27.5f), size = s(15f, 21f), style = Stroke(1.5f * u))
                drawCircle(CadPrimary, radius = 1.8f * u, center = p(32f, 16f))
            }

            CatalogSymbol.CUSTOM -> {
                val dash = PathEffect.dashPathEffect(floatArrayOf(5f * u, 3f * u), 0f)
                drawRoundRect(CadFill, p(13f, 13f), s(38f, 38f), r(4f))
                drawRoundRect(CadPrimary, p(13f, 13f), s(38f, 38f), r(4f), style = Stroke(1.8f * u, pathEffect = dash))
                listOf(p(10f, 10f), p(48f, 10f), p(10f, 48f), p(48f, 48f)).forEach { corner ->
                    drawRoundRect(CadPrimary, corner, s(6f, 6f), r(1.5f))
                }
                drawLine(CadPrimary, p(32f, 25f), p(32f, 39f), strokeWidth = 2.2f * u, cap = StrokeCap.Round)
                drawLine(CadPrimary, p(25f, 32f), p(39f, 32f), strokeWidth = 2.2f * u, cap = StrokeCap.Round)
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun CatalogoModulosScreenPreview() {
    PlanoFacilTheme {
        CatalogoModulosScreen()
    }
}
