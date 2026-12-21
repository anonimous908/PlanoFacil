package com.ztrene.planofacil.ui.home.newplan

import androidx.annotation.StringRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme
import com.ztrene.planofacil.ui.designsystem.theme.PlanoStatusColors
import kotlin.math.roundToInt

private val UnitOptions = listOf("cm", "m", "mm", "in")

private enum class RoomShape(val key: String, @param:StringRes val labelRes: Int) {
    RECTANGULAR("Rectangular", R.string.new_plan_shape_rectangular),
    L_SHAPE("En L", R.string.new_plan_shape_l),
    FREE("Libre", R.string.new_plan_shape_free)
}

@Composable
fun NuevoPlanoScreen(
    onClose: () -> Unit = {},
    onCreatePlan: (widthCm: Int, lengthCm: Int, unit: String, shape: String) -> Unit = { _, _, _, _ -> }
) {
    var widthText by rememberSaveable { mutableStateOf("320") }
    var lengthText by rememberSaveable { mutableStateOf("240") }
    var selectedUnit by rememberSaveable { mutableStateOf("cm") }
    var selectedShapeName by rememberSaveable { mutableStateOf(RoomShape.RECTANGULAR.name) }
    val selectedShape = RoomShape.valueOf(selectedShapeName)

    fun submitPlan() {
        val widthCm = toCentimeters(widthText, selectedUnit, fallbackCm = 320)
        val lengthCm = toCentimeters(lengthText, selectedUnit, fallbackCm = 240)
        onCreatePlan(widthCm, lengthCm, selectedUnit, selectedShape.key)
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = PlanoStatusColors.StudioBackdrop
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .imePadding()
        ) {
            // Cabecera estilo Todoist: X circular, título centrado, ✓ circular azul
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    onClick = onClose,
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    shadowElevation = 2.dp,
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = stringResource(R.string.new_plan_close_cd)
                        )
                    }
                }

                Text(
                    text = stringResource(R.string.new_plan_title),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-0.2).sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .weight(1f)
                        .semantics { heading() }
                )

                Surface(
                    onClick = ::submitPlan,
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    shadowElevation = 3.dp,
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.Check,
                            contentDescription = stringResource(R.string.new_plan_confirm_cd)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Tarjeta agrupada estilo iOS: Ancho, Largo y selector de unidad
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    shadowElevation = 1.dp
                ) {
                    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
                        NumericMeasureRow(
                            label = stringResource(R.string.new_plan_width_label),
                            value = widthText,
                            onValueChange = { next ->
                                widthText = sanitizeMeasureInput(next)
                            }
                        )
                        HorizontalDivider(
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.surfaceContainerHigh
                        )
                        NumericMeasureRow(
                            label = stringResource(R.string.new_plan_length_label),
                            value = lengthText,
                            onValueChange = { next ->
                                lengthText = sanitizeMeasureInput(next)
                            }
                        )
                        HorizontalDivider(
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.surfaceContainerHigh
                        )
                        UnitSelectorRow(
                            selectedUnit = selectedUnit,
                            onSelectUnit = { selectedUnit = it },
                            modifier = Modifier.padding(vertical = 10.dp)
                        )
                    }
                }

                // Sección Forma
                Text(
                    text = stringResource(R.string.new_plan_shape_section),
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .padding(start = 6.dp)
                        .semantics { heading() }
                )

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    shadowElevation = 1.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 18.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        RoomShape.entries.forEach { shape ->
                            ShapeOptionCard(
                                shape = shape,
                                selected = shape == selectedShape,
                                onClick = { selectedShapeName = shape.name },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
            }

            // CTA principal fijo al fondo
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(PlanoStatusColors.StudioBackdrop)
                    .padding(horizontal = 18.dp, vertical = 14.dp)
            ) {
                Button(
                    onClick = ::submitPlan,
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 4.dp,
                        pressedElevation = 2.dp
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 54.dp)
                ) {
                    Text(
                        text = stringResource(R.string.new_plan_cta),
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                    )
                }
            }
        }
    }
}

@Composable
private fun NumericMeasureRow(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 54.dp)
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurface
        )
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            textStyle = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.End
            ),
            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
            modifier = Modifier
                .weight(1f)
                .heightIn(min = 48.dp),
            decorationBox = { innerTextField ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp),
                    contentAlignment = Alignment.CenterEnd
                ) {
                    innerTextField()
                }
            }
        )
    }
}

@Composable
private fun UnitSelectorRow(
    selectedUnit: String,
    onSelectUnit: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceContainer
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(3.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            UnitOptions.forEach { unit ->
                val isSelected = unit == selectedUnit
                Surface(
                    onClick = { onSelectUnit(unit) },
                    shape = RoundedCornerShape(11.dp),
                    color = if (isSelected) {
                        MaterialTheme.colorScheme.surfaceContainerLowest
                    } else {
                        Color.Transparent
                    },
                    shadowElevation = if (isSelected) 1.dp else 0.dp,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .semantics { this.selected = isSelected }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = unit,
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold
                            ),
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.onPrimaryFixed
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ShapeOptionCard(
    shape: RoomShape,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeFill = MaterialTheme.colorScheme.primaryFixed
    val activeStroke = MaterialTheme.colorScheme.primary
    val inactiveFill = MaterialTheme.colorScheme.surfaceContainerLow
    val inactiveStroke = MaterialTheme.colorScheme.outline
    val inactiveGuide = MaterialTheme.colorScheme.outlineVariant

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(role = Role.RadioButton, onClick = onClick)
            .semantics { this.selected = selected }
            .heightIn(min = 98.dp)
            .padding(horizontal = 4.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        RoomShapeSchematic(
            shape = shape,
            fillColor = if (selected) activeFill else inactiveFill,
            strokeColor = if (selected) activeStroke else inactiveStroke,
            guideColor = if (selected) activeStroke else inactiveGuide
        )

        Surface(
            shape = CircleShape,
            color = if (selected) MaterialTheme.colorScheme.primary else Color.Transparent
        ) {
            Text(
                text = stringResource(shape.labelRes),
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold
                ),
                color = if (selected) {
                    MaterialTheme.colorScheme.onPrimary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
                maxLines = 1,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
            )
        }
    }
}

@Composable
private fun RoomShapeSchematic(
    shape: RoomShape,
    fillColor: Color,
    strokeColor: Color,
    guideColor: Color
) {
    Canvas(modifier = Modifier.size(width = 64.dp, height = 56.dp)) {
        val sx = size.width / 64f
        val sy = size.height / 56f
        val dashed = PathEffect.dashPathEffect(floatArrayOf(3f * sx, 3f * sx))
        val freeDashed = PathEffect.dashPathEffect(floatArrayOf(4f * sx, 2.5f * sx))

        when (shape) {
            RoomShape.RECTANGULAR -> {
                val topLeft = Offset(8f * sx, 10f * sy)
                val rectSize = Size(48f * sx, 36f * sy)
                val corner = CornerRadius(3f * sx, 3f * sy)
                drawRoundRect(color = fillColor, topLeft = topLeft, size = rectSize, cornerRadius = corner)
                drawRoundRect(
                    color = strokeColor,
                    topLeft = topLeft,
                    size = rectSize,
                    cornerRadius = corner,
                    style = Stroke(width = 2.4f * sx)
                )
                // Línea interior punteada
                drawLine(
                    color = guideColor,
                    start = Offset(16f * sx, 20f * sy),
                    end = Offset(48f * sx, 20f * sy),
                    strokeWidth = 1.4f * sx,
                    pathEffect = dashed
                )
                // Cota superior
                drawLine(guideColor, Offset(8f * sx, 5f * sy), Offset(56f * sx, 5f * sy), strokeWidth = 1.4f * sx)
                drawLine(guideColor, Offset(8f * sx, 3f * sy), Offset(8f * sx, 7f * sy), strokeWidth = 1.4f * sx)
                drawLine(guideColor, Offset(56f * sx, 3f * sy), Offset(56f * sx, 7f * sy), strokeWidth = 1.4f * sx)
                // Cota derecha
                drawLine(guideColor, Offset(60f * sx, 10f * sy), Offset(60f * sx, 46f * sy), strokeWidth = 1.4f * sx)
                drawLine(guideColor, Offset(58f * sx, 10f * sy), Offset(62f * sx, 10f * sy), strokeWidth = 1.4f * sx)
                drawLine(guideColor, Offset(58f * sx, 46f * sy), Offset(62f * sx, 46f * sy), strokeWidth = 1.4f * sx)
            }

            RoomShape.L_SHAPE -> {
                val path = Path().apply {
                    moveTo(12f * sx, 10f * sy)
                    lineTo(52f * sx, 10f * sy)
                    lineTo(52f * sx, 28f * sy)
                    lineTo(34f * sx, 28f * sy)
                    lineTo(34f * sx, 46f * sy)
                    lineTo(12f * sx, 46f * sy)
                    close()
                }
                drawPath(path = path, color = fillColor)
                drawPath(
                    path = path,
                    color = strokeColor,
                    style = Stroke(width = 2.2f * sx, join = StrokeJoin.Round)
                )
                drawLine(
                    color = guideColor,
                    start = Offset(12f * sx, 28f * sy),
                    end = Offset(34f * sx, 28f * sy),
                    strokeWidth = 1.4f * sx,
                    pathEffect = dashed
                )
                // Cota superior
                drawLine(guideColor, Offset(12f * sx, 5f * sy), Offset(52f * sx, 5f * sy), strokeWidth = 1.4f * sx)
                drawLine(guideColor, Offset(12f * sx, 3f * sy), Offset(12f * sx, 7f * sy), strokeWidth = 1.4f * sx)
                drawLine(guideColor, Offset(52f * sx, 3f * sy), Offset(52f * sx, 7f * sy), strokeWidth = 1.4f * sx)
            }

            RoomShape.FREE -> {
                val points = listOf(
                    Offset(14f * sx, 14f * sy),
                    Offset(46f * sx, 10f * sy),
                    Offset(54f * sx, 32f * sy),
                    Offset(38f * sx, 46f * sy),
                    Offset(12f * sx, 40f * sy)
                )
                val path = Path().apply {
                    moveTo(points[0].x, points[0].y)
                    for (i in 1 until points.size) {
                        lineTo(points[i].x, points[i].y)
                    }
                    close()
                }
                drawPath(path = path, color = fillColor)
                drawPath(
                    path = path,
                    color = strokeColor,
                    style = Stroke(
                        width = 2.2f * sx,
                        join = StrokeJoin.Round,
                        pathEffect = freeDashed
                    )
                )
                points.forEach { vertex ->
                    drawCircle(
                        color = strokeColor,
                        radius = 3f * sx,
                        center = vertex
                    )
                }
            }
        }
    }
}

private fun sanitizeMeasureInput(raw: String): String {
    var dotSeen = false
    return buildString {
        for (ch in raw) {
            if (ch.isDigit()) {
                append(ch)
            } else if (ch == '.' && !dotSeen) {
                dotSeen = true
                append(ch)
            }
            if (length >= 6) break
        }
    }
}

private fun toCentimeters(raw: String, unit: String, fallbackCm: Int): Int {
    val parsed = raw.toDoubleOrNull() ?: return fallbackCm
    if (parsed <= 0.0) return fallbackCm
    val cm = when (unit) {
        "m" -> parsed * 100.0
        "mm" -> parsed / 10.0
        "in" -> parsed * 2.54
        else -> parsed
    }
    return cm.roundToInt().coerceAtLeast(1)
}

@Preview(
    name = "Phone estándar",
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=411dp,height=915dp,dpi=420"
)
@Preview(
    name = "Phone chico",
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=360dp,height=640dp,dpi=320"
)
@Composable
private fun NuevoPlanoPreview() {
    PlanoFacilTheme {
        NuevoPlanoScreen()
    }
}
