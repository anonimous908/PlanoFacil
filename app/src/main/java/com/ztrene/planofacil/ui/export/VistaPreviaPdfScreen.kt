package com.ztrene.planofacil.ui.export

import android.graphics.Paint
import android.graphics.Typeface
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.domain.model.WorkshopHeader
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme
import com.ztrene.planofacil.ui.designsystem.theme.PlanoStatusColors
import com.ztrene.planofacil.ui.editor.chrome.EditorNavyBar
import java.util.Locale

private val PdfWhatsAppGreen = PlanoStatusColors.WhatsAppGreen
private val PdfSuccessContainer = PlanoStatusColors.SuccessContainer
private val PdfDeskBackground = PlanoStatusColors.NeutralDesk
private val PdfWallInk = PlanoStatusColors.BlueprintWall
private val PdfDetailInk = Color(0xFF334155)
private val PdfDimBlue = Color(0xFF0037B0)

@Composable
fun VistaPreviaPdfScreen(
    modifier: Modifier = Modifier,
    projectTitle: String = stringResource(R.string.editor_default_project),
    workshopHeader: WorkshopHeader = WorkshopHeader(
        name = stringResource(R.string.pdf_company_name),
        contact = stringResource(R.string.pdf_company_contact)
    ),
    planCode: String = stringResource(R.string.pdf_plan_code),
    hasCollision: Boolean = false,
    onBack: () -> Unit = {},
    onShare: () -> Unit = {},
    onSendWhatsApp: () -> Unit = {}
) {
    val sanitizedWorkshop = workshopHeader.sanitized(defaultName = stringResource(R.string.pdf_company_name))
    val plantaHeader = if (projectTitle.equals(stringResource(R.string.editor_default_project), ignoreCase = true)) {
        stringResource(R.string.pdf_section_planta)
    } else {
        "PLANTA 2D · ${projectTitle.uppercase(Locale.getDefault())}"
    }

    Scaffold(
        modifier = modifier,
        containerColor = PdfDeskBackground,
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceContainerLowest)
                    .statusBarsPadding()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 58.dp)
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.pdf_back),
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Text(
                        text = stringResource(R.string.pdf_title),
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
                        onClick = onShare,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Share,
                            contentDescription = stringResource(R.string.pdf_share),
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
                HorizontalDivider(
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.surfaceContainerHigh
                )
            }
        },
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceContainerLowest)
                    .navigationBarsPadding()
            ) {
                HorizontalDivider(
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.surfaceContainerHigh
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 12.dp)
                ) {
                    Button(
                        onClick = onSendWhatsApp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PdfWhatsAppGreen,
                            contentColor = Color.White
                        ),
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 4.dp,
                            pressedElevation = 2.dp
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Share,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = stringResource(R.string.pdf_cta_whatsapp),
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(PdfDeskBackground)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 14.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                modifier = Modifier
                    .widthIn(max = 460.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(6.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                shadowElevation = 6.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 14.dp, end = 14.dp, top = 14.dp, bottom = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(MaterialTheme.colorScheme.primaryFixed),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = sanitizedWorkshop.monogram(),
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.25.sp
                                ),
                                color = EditorNavyBar
                            )
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(1.dp)
                        ) {
                            Text(
                                text = sanitizedWorkshop.name.uppercase(Locale.getDefault()),
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.15.sp,
                                    lineHeight = 18.sp
                                ),
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = sanitizedWorkshop.formattedContactLine(planCode),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    lineHeight = 14.sp
                                ),
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        Surface(
                            shape = CircleShape,
                            color = if (hasCollision) PlanoStatusColors.CollisionContainer else PdfSuccessContainer
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = if (hasCollision) Icons.Filled.Warning else Icons.Filled.Check,
                                    contentDescription = null,
                                    tint = if (hasCollision) PlanoStatusColors.CollisionRed else PdfWhatsAppGreen,
                                    modifier = Modifier.size(15.dp)
                                )
                                Text(
                                    text = stringResource(
                                        if (hasCollision) R.string.pdf_status_collision else R.string.pdf_status_no_clashes
                                    ),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = if (hasCollision) PlanoStatusColors.OnCollisionContainer else PdfWhatsAppGreen,
                                    maxLines = 1
                                )
                            }
                        }
                    }

                    HorizontalDivider(
                        thickness = 1.dp,
                        color = MaterialTheme.colorScheme.surfaceContainerHigh
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = plantaHeader,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.35.sp
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.pdf_section_planta_meta),
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.SemiBold,
                                fontFeatureSettings = "tnum"
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    PdfPlantaVectorCanvas(
                        hasCollision = hasCollision,
                        contentDescriptionText = stringResource(R.string.planta_preview_cd),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(228.dp)
                    )

                    HorizontalDivider(
                        thickness = 1.dp,
                        color = MaterialTheme.colorScheme.surfaceContainerHigh
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(R.string.pdf_section_alzado),
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.35.sp
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = stringResource(R.string.pdf_section_alzado_meta),
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Medium
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    PdfAlzadoVectorCanvas(
                        contentDescriptionText = stringResource(R.string.alzado_preview_cd),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(178.dp)
                    )

                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceContainerHigh)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.pdf_summary_main),
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontFeatureSettings = "tnum"
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = stringResource(R.string.pdf_summary_sub),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Medium
                                ),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PdfPlantaVectorCanvas(
    hasCollision: Boolean,
    contentDescriptionText: String,
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier.semantics {
            contentDescription = contentDescriptionText
            role = Role.Image
        }
    ) {
        val bluePaint = Paint().apply {
            isAntiAlias = true
            color = PdfDimBlue.toArgb()
            textSize = 11.5.sp.toPx()
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }
        val tagPaint = Paint().apply {
            isAntiAlias = true
            color = PdfWallInk.toArgb()
            textSize = 9.5.sp.toPx()
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }

        // Tight framing (~94% sheet width)
        val padLeft = 40.dp.toPx()
        val padTop = 26.dp.toPx()
        val padRight = 10.dp.toPx()
        val padBottom = 10.dp.toPx()

        val planW = (size.width - padLeft - padRight).coerceAtLeast(100f)
        val planH = (size.height - padTop - padBottom).coerceAtLeast(100f)
        val x0 = padLeft
        val y0 = padTop
        val wallThick = 6.dp.toPx()
        val detailPx = 1.4.dp.toPx()
        val dimPx = 1.3.dp.toPx()

        // Subtle millimeter frame backdrop
        drawRect(Color(0xFFFAFBFD), Offset(x0, y0), Size(planW, planH))

        // L-shaped kitchen perimeter
        val notchX = x0 + planW * 0.64f
        val notchY = y0 + planH * 0.58f
        val lRoom = Path().apply {
            moveTo(x0, y0)
            lineTo(x0 + planW, y0)
            lineTo(x0 + planW, notchY)
            lineTo(notchX, notchY)
            lineTo(notchX, y0 + planH)
            lineTo(x0, y0 + planH)
            close()
        }
        drawPath(lRoom, Color.White)
        drawPath(lRoom, PdfWallInk, style = Stroke(wallThick))

        val counterD = planH * 0.25f
        val leftD = planW * 0.22f

        // Top counter + 4-burner stove
        drawRect(Color(0xFFF8FAFC), Offset(x0 + wallThick / 2f, y0 + wallThick / 2f), Size(planW * 0.66f, counterD))
        drawRect(PdfDetailInk, Offset(x0 + wallThick / 2f, y0 + wallThick / 2f), Size(planW * 0.66f, counterD), style = Stroke(detailPx))

        val stoveX = x0 + planW * 0.34f
        val stoveW = planW * 0.22f
        drawRect(Color.White, Offset(stoveX, y0 + wallThick / 2f), Size(stoveW, counterD))
        drawRect(PdfWallInk, Offset(stoveX, y0 + wallThick / 2f), Size(stoveW, counterD), style = Stroke(detailPx))
        val bx1 = stoveX + stoveW * 0.30f
        val bx2 = stoveX + stoveW * 0.70f
        val by1 = y0 + wallThick / 2f + counterD * 0.34f
        val by2 = y0 + wallThick / 2f + counterD * 0.70f
        val br = (counterD * 0.14f).coerceAtMost(8.dp.toPx())
        listOf(Offset(bx1, by1), Offset(bx2, by1), Offset(bx1, by2), Offset(bx2, by2)).forEach { c ->
            drawCircle(PdfWallInk, br, c, style = Stroke(1.3.dp.toPx()))
            drawCircle(PdfDimBlue, br * 0.35f, c)
        }
        drawContext.canvas.nativeCanvas.drawText("ESTUFA", stoveX + stoveW / 2f, y0 + counterD + 14.dp.toPx(), tagPaint)

        // Left counter + sink + refrigerator
        drawRect(Color(0xFFF8FAFC), Offset(x0 + wallThick / 2f, y0 + counterD), Size(leftD, planH - counterD - wallThick / 2f))
        drawRect(PdfDetailInk, Offset(x0 + wallThick / 2f, y0 + counterD), Size(leftD, planH - counterD - wallThick / 2f), style = Stroke(detailPx))

        val sinkY = y0 + planH * 0.35f
        val sinkH = planH * 0.28f
        drawRect(Color(0xFFDCE1FF), Offset(x0 + wallThick, sinkY), Size(leftD * 0.78f, sinkH))
        drawRect(PdfWallInk, Offset(x0 + wallThick, sinkY), Size(leftD * 0.78f, sinkH), style = Stroke(detailPx))
        drawLine(PdfDetailInk, Offset(x0 + wallThick, sinkY + sinkH / 2f), Offset(x0 + wallThick + leftD * 0.78f, sinkY + sinkH / 2f), 1.dp.toPx())
        drawContext.canvas.nativeCanvas.drawText("TARJA", x0 + leftD + 22.dp.toPx(), sinkY + sinkH / 2f + 4.dp.toPx(), tagPaint)

        val fridgeY = y0 + planH * 0.69f
        val fridgeH = planH * 0.27f
        drawRect(Color(0xFFEDEDF9), Offset(x0 + wallThick / 2f, fridgeY), Size(leftD * 1.06f, fridgeH))
        drawRect(PdfWallInk, Offset(x0 + wallThick / 2f, fridgeY), Size(leftD * 1.06f, fridgeH), style = Stroke(1.6.dp.toPx()))
        drawContext.canvas.nativeCanvas.drawText("REFRI", x0 + leftD * 0.56f, fridgeY + fridgeH / 2f + 4.dp.toPx(), tagPaint)

        // Entry door 90° swing arc (top right)
        val doorX = x0 + planW * 0.72f
        val doorW = planW * 0.16f
        drawLine(Color.White, Offset(doorX, y0), Offset(doorX + doorW, y0), wallThick + 2f)
        drawLine(PdfDimBlue, Offset(doorX + doorW, y0), Offset(doorX + doorW, y0 + doorW), 2.dp.toPx())
        val dash = PathEffect.dashPathEffect(floatArrayOf(8f, 6f), 0f)
        drawArc(
            color = PdfDimBlue,
            startAngle = 90f,
            sweepAngle = 90f,
            useCenter = false,
            topLeft = Offset(doorX, y0 - doorW),
            size = Size(doorW * 2f, doorW * 2f),
            style = Stroke(1.4.dp.toPx(), pathEffect = dash)
        )

        // Passage clearance zone or red collision zone
        if (hasCollision) {
            val clashRect = Size(planW * 0.24f, planH * 0.22f)
            val clashPos = Offset(x0 + leftD * 1.08f, fridgeY)
            drawRect(PlanoStatusColors.CollisionFill, clashPos, clashRect)
            drawRect(PlanoStatusColors.CollisionRed, clashPos, clashRect, style = Stroke(1.8.dp.toPx()))
        } else {
            val zonePos = Offset(x0 + leftD + 16.dp.toPx(), y0 + counterD + 18.dp.toPx())
            val zoneSize = Size(planW * 0.26f, planH * 0.36f)
            drawRect(PdfWhatsAppGreen.copy(alpha = 0.12f), zonePos, zoneSize)
            drawRect(PdfWhatsAppGreen, zonePos, zoneSize, style = Stroke(1.3.dp.toPx(), pathEffect = dash))
        }

        // Bold readable blue dimensions (320 cm top, 240 cm left)
        drawPdfHorizDim(x0, x0 + planW, y0 - 11.dp.toPx(), "320 cm", dimPx, bluePaint)
        drawPdfVertDim(x0 - 13.dp.toPx(), y0, y0 + planH, "240 cm", dimPx, bluePaint)
    }
}

@Composable
private fun PdfAlzadoVectorCanvas(
    contentDescriptionText: String,
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier.semantics {
            contentDescription = contentDescriptionText
            role = Role.Image
        }
    ) {
        val bluePaint = Paint().apply {
            isAntiAlias = true
            color = PdfDimBlue.toArgb()
            textSize = 11.sp.toPx()
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }

        val padLeft = 42.dp.toPx()
        val padTop = 22.dp.toPx()
        val padRight = 10.dp.toPx()
        val padBottom = 8.dp.toPx()

        val w = (size.width - padLeft - padRight).coerceAtLeast(100f)
        val h = (size.height - padTop - padBottom).coerceAtLeast(80f)
        val x0 = padLeft
        val y0 = padTop
        val floorY = y0 + h
        val strokePx = 1.6.dp.toPx()
        val detailPx = 1.2.dp.toPx()
        val dimPx = 1.3.dp.toPx()

        drawRect(Color(0xFFFAFBFD), Offset(x0, y0), Size(w, h))
        drawRect(PdfWallInk, Offset(x0, y0), Size(w, h), style = Stroke(strokePx))

        val baseH = h * 0.37f
        val upperH = h * 0.30f
        val upperTopY = y0 + h * 0.08f
        val upperBottomY = upperTopY + upperH
        val baseTopY = floorY - baseH
        val counterH = 4.dp.toPx()

        // Base cabinets + counter
        drawRect(Color(0xFFE2E8F0), Offset(x0, baseTopY), Size(w, counterH))
        drawRect(PdfWallInk, Offset(x0, baseTopY), Size(w, counterH), style = Stroke(detailPx))
        val cols = listOf(0.25f, 0.16f, 0.24f, 0.16f, 0.19f)
        var cx = x0
        cols.forEachIndexed { idx, frac ->
            val cw = w * frac
            drawRect(Color.White, Offset(cx, baseTopY + counterH), Size(cw, baseH - counterH))
            drawRect(PdfWallInk, Offset(cx, baseTopY + counterH), Size(cw, baseH - counterH), style = Stroke(detailPx))
            if (idx == 2) {
                drawRect(Color(0xFFF1F5F9), Offset(cx + cw * 0.15f, baseTopY + counterH + baseH * 0.22f), Size(cw * 0.7f, baseH * 0.48f))
                drawRect(PdfDetailInk, Offset(cx + cw * 0.15f, baseTopY + counterH + baseH * 0.22f), Size(cw * 0.7f, baseH * 0.48f), style = Stroke(detailPx))
            }
            cx += cw
        }

        // Upper cabinets left & right + hood
        val leftUpperW = w * 0.36f
        drawRect(Color(0xFFDCE1FF), Offset(x0, upperTopY), Size(leftUpperW * 0.65f, upperH))
        drawRect(PdfDimBlue, Offset(x0, upperTopY), Size(leftUpperW * 0.65f, upperH), style = Stroke(1.8.dp.toPx()))
        drawRect(Color.White, Offset(x0 + leftUpperW * 0.65f, upperTopY), Size(leftUpperW * 0.35f, upperH))
        drawRect(PdfWallInk, Offset(x0 + leftUpperW * 0.65f, upperTopY), Size(leftUpperW * 0.35f, upperH), style = Stroke(detailPx))

        val hoodCenter = x0 + w * 0.53f
        val hoodHalf = w * 0.11f
        val hoodPath = Path().apply {
            moveTo(hoodCenter - w * 0.04f, y0)
            lineTo(hoodCenter + w * 0.04f, y0)
            lineTo(hoodCenter + w * 0.04f, upperBottomY - 14.dp.toPx())
            lineTo(hoodCenter + hoodHalf, upperBottomY)
            lineTo(hoodCenter - hoodHalf, upperBottomY)
            lineTo(hoodCenter - w * 0.04f, upperBottomY - 14.dp.toPx())
            close()
        }
        drawPath(hoodPath, Color(0xFFF1F5F9))
        drawPath(hoodPath, PdfWallInk, style = Stroke(detailPx))

        val rightUpperX = hoodCenter + hoodHalf + 4.dp.toPx()
        val rightUpperW = (x0 + w - rightUpperX).coerceAtLeast(10f)
        drawRect(Color.White, Offset(rightUpperX, upperTopY), Size(rightUpperW, upperH))
        drawRect(PdfWallInk, Offset(rightUpperX, upperTopY), Size(rightUpperW, upperH), style = Stroke(detailPx))
        drawLine(PdfDetailInk, Offset(rightUpperX + rightUpperW / 2f, upperTopY), Offset(rightUpperX + rightUpperW / 2f, upperBottomY), detailPx)

        // Bold readable blue dimensions
        drawPdfHorizDim(x0, x0 + w, y0 - 9.dp.toPx(), "320 cm", dimPx, bluePaint)
        drawPdfVertDim(x0 - 14.dp.toPx(), upperTopY, upperBottomY, "70 cm", dimPx, bluePaint)
        drawPdfVertDim(x0 - 14.dp.toPx(), baseTopY, floorY, "85 cm", dimPx, bluePaint)
    }
}

private fun DrawScope.drawPdfHorizDim(
    x1: Float,
    x2: Float,
    y: Float,
    label: String,
    strokePx: Float,
    paint: Paint
) {
    val tick = 3.5.dp.toPx()
    drawLine(PdfDimBlue, Offset(x1, y), Offset(x2, y), strokePx)
    drawLine(PdfDimBlue, Offset(x1, y - tick), Offset(x1, y + tick), strokePx)
    drawLine(PdfDimBlue, Offset(x2, y - tick), Offset(x2, y + tick), strokePx)
    drawContext.canvas.nativeCanvas.drawText(label, (x1 + x2) / 2f, y - 3.dp.toPx(), paint)
}

private fun DrawScope.drawPdfVertDim(
    x: Float,
    y1: Float,
    y2: Float,
    label: String,
    strokePx: Float,
    paint: Paint
) {
    val tick = 3.5.dp.toPx()
    drawLine(PdfDimBlue, Offset(x, y1), Offset(x, y2), strokePx)
    drawLine(PdfDimBlue, Offset(x - tick, y1), Offset(x + tick, y1), strokePx)
    drawLine(PdfDimBlue, Offset(x - tick, y2), Offset(x + tick, y2), strokePx)
    drawContext.canvas.nativeCanvas.drawText(label, x - 14.dp.toPx(), (y1 + y2) / 2f + 4.dp.toPx(), paint)
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun VistaPreviaPdfScreenPreview() {
    PlanoFacilTheme {
        VistaPreviaPdfScreen()
    }
}
