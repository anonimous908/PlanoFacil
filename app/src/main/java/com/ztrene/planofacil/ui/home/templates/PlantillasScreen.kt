package com.ztrene.planofacil.ui.home.templates

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.model.HomeTab
import com.ztrene.planofacil.ui.designsystem.component.HomeBottomBar
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme

private enum class TemplateCategory(@param:StringRes val labelRes: Int) {
    ALL(R.string.templates_cat_all),
    KITCHENS(R.string.templates_cat_kitchens),
    BEDROOMS(R.string.templates_cat_bedrooms),
    CLOSETS(R.string.templates_cat_closets),
    BATHS(R.string.templates_cat_baths),
    HOUSES(R.string.templates_cat_houses)
}

private data class TemplateItem(
    val id: String,
    @param:StringRes val titleRes: Int,
    @param:StringRes val subtitleRes: Int,
    val category: TemplateCategory,
    @param:StringRes val metaRes: Int,
    @param:DrawableRes val previewRes: Int
)

private val RecommendedTemplates = listOf(
    TemplateItem(
        id = "kitchen-l",
        titleRes = R.string.template_kitchen_l_title,
        subtitleRes = R.string.template_kitchen_l_sub,
        category = TemplateCategory.KITCHENS,
        metaRes = R.string.template_kitchen_l_meta,
        previewRes = R.drawable.preview_planta_2d
    ),
    TemplateItem(
        id = "bedroom-3x3",
        titleRes = R.string.template_bedroom_title,
        subtitleRes = R.string.template_bedroom_sub,
        category = TemplateCategory.BEDROOMS,
        metaRes = R.string.template_bedroom_meta,
        previewRes = R.drawable.thumb_bedroom_3x3
    ),
    TemplateItem(
        id = "closet-walkin",
        titleRes = R.string.template_closet_title,
        subtitleRes = R.string.template_closet_sub,
        category = TemplateCategory.CLOSETS,
        metaRes = R.string.template_closet_meta,
        previewRes = R.drawable.thumb_closet_walkin
    ),
    TemplateItem(
        id = "bath-full",
        titleRes = R.string.template_bath_title,
        subtitleRes = R.string.template_bath_sub,
        category = TemplateCategory.BATHS,
        metaRes = R.string.template_bath_meta,
        previewRes = R.drawable.thumb_bath_full
    ),
    TemplateItem(
        id = "kitchen-linear",
        titleRes = R.string.template_kitchen_linear_title,
        subtitleRes = R.string.template_kitchen_linear_sub,
        category = TemplateCategory.KITCHENS,
        metaRes = R.string.template_kitchen_linear_meta,
        previewRes = R.drawable.thumb_kitchen_linear
    ),
    TemplateItem(
        id = "house-2f",
        titleRes = R.string.template_house_title,
        subtitleRes = R.string.template_house_sub,
        category = TemplateCategory.HOUSES,
        metaRes = R.string.template_house_meta,
        previewRes = R.drawable.thumb_house_2f
    )
)

@Composable
internal fun PlantillasScreen(
    onUseTemplate: () -> Unit,
    onNewPlan: () -> Unit,
    onSelectTab: (HomeTab) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategoryName by rememberSaveable { mutableStateOf(TemplateCategory.ALL.name) }
    val selectedCategory = TemplateCategory.entries.firstOrNull {
        it.name == selectedCategoryName
    } ?: TemplateCategory.ALL

    val filteredTemplates = remember(selectedCategory) {
        if (selectedCategory == TemplateCategory.ALL) {
            RecommendedTemplates
        } else {
            RecommendedTemplates.filter { it.category == selectedCategory }
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        bottomBar = {
            HomeBottomBar(
                selectedTab = HomeTab.TEMPLATES,
                onSelectTab = onSelectTab
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNewPlan,
                shape = RoundedCornerShape(18.dp),
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 4.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = stringResource(R.string.templates_new_blank_cd)
                )
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(top = 24.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "header") {
                Text(
                    text = stringResource(R.string.templates_title),
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-0.5).sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .semantics { heading() }
                )
            }

            item(key = "categories") {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(TemplateCategory.entries, key = { it.name }) { category ->
                        CategoryFilterPill(
                            label = stringResource(category.labelRes),
                            selected = category == selectedCategory,
                            onClick = { selectedCategoryName = category.name }
                        )
                    }
                }
            }

            item(key = "subheading") {
                Text(
                    text = stringResource(R.string.templates_recommended),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .semantics { heading() }
                )
            }

            items(filteredTemplates, key = { it.id }) { template ->
                TemplateSplitCard(
                    template = template,
                    onClick = onUseTemplate,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }
        }
    }
}

@Composable
private fun CategoryFilterPill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val containerColor = if (selected) {
        MaterialTheme.colorScheme.primaryFixed
    } else {
        MaterialTheme.colorScheme.surfaceContainerLow
    }
    val contentColor = if (selected) {
        MaterialTheme.colorScheme.onPrimaryFixed
    } else {
        MaterialTheme.colorScheme.onSurface
    }

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        color = containerColor,
        contentColor = contentColor,
        modifier = modifier
            .heightIn(min = 48.dp)
            .semantics { this.selected = selected }
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (selected) {
                Icon(
                    imageVector = Icons.Filled.Check,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun TemplateSplitCard(
    template: TemplateItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val title = stringResource(template.titleRes)

    Surface(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceContainerHigh),
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 166.dp)
        ) {
            Box(
                modifier = Modifier
                    .width(136.dp)
                    .heightIn(min = 166.dp)
                    .background(MaterialTheme.colorScheme.surfaceContainerLow)
                    .padding(10.dp),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 146.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    shadowElevation = 2.dp
                ) {
                    Image(
                        painter = painterResource(template.previewRes),
                        contentDescription = stringResource(R.string.templates_preview_cd, title),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(4.dp)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = (-0.15).sp
                        ),
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = stringResource(template.subtitleRes),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Column(
                    modifier = Modifier.padding(top = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(1.dp)
                ) {
                    Text(
                        text = stringResource(template.category.labelRes),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1
                    )
                    Text(
                        text = stringResource(template.metaRes),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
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
private fun PlantillasPreview() {
    PlanoFacilTheme {
        PlantillasScreen(
            onUseTemplate = {},
            onNewPlan = {},
            onSelectTab = {}
        )
    }
}
