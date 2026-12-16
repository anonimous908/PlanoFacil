package com.ztrene.planofacil.ui.onboarding

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme

private val BRAND_MARK_SIZE = 96.dp

@Composable
fun UsuarioNuevoScreen(
    modifier: Modifier = Modifier,
    onGetStarted: () -> Unit = {}
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    PlanoBrandMark(modifier = Modifier.size(BRAND_MARK_SIZE))

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.displaySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.semantics { heading() }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.onboarding_tagline),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onGetStarted,
                modifier = Modifier
                    .widthIn(max = 420.dp)
                    .fillMaxWidth()
            ) {
                Text(text = stringResource(R.string.onboarding_cta))
            }
        }
    }
}

@Composable
private fun PlanoBrandMark(modifier: Modifier = Modifier) {
    val containerColor = MaterialTheme.colorScheme.primary
    val lineColor = MaterialTheme.colorScheme.onPrimary

    Box(
        modifier = modifier
            .clip(MaterialTheme.shapes.extraLarge)
            .background(containerColor)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height
            val strokeWidth = width * 0.055f
            val inset = width * 0.2f

            drawRoundRect(
                color = lineColor,
                topLeft = Offset(inset, inset),
                size = Size(width - inset * 2, height - inset * 2),
                cornerRadius = CornerRadius(width * 0.04f),
                style = Stroke(width = strokeWidth)
            )

            val wallX = width * 0.56f
            val wallY = height * 0.58f

            drawLine(
                color = lineColor,
                start = Offset(wallX, inset),
                end = Offset(wallX, wallY),
                strokeWidth = strokeWidth,
                cap = StrokeCap.Round
            )
            drawLine(
                color = lineColor,
                start = Offset(inset, wallY),
                end = Offset(wallX, wallY),
                strokeWidth = strokeWidth,
                cap = StrokeCap.Round
            )

            drawRoundRect(
                color = lineColor.copy(alpha = 0.3f),
                topLeft = Offset(width * 0.61f, height * 0.63f),
                size = Size(width * 0.15f, height * 0.13f),
                cornerRadius = CornerRadius(width * 0.03f)
            )
        }
    }
}

@Preview(
    name = "Bienvenida",
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=411dp,height=915dp,dpi=420"
)
@Composable
private fun UsuarioNuevoPreview() {
    PlanoFacilTheme {
        UsuarioNuevoScreen()
    }
}
