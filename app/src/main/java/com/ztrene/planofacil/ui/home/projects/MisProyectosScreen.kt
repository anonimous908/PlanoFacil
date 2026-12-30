package com.ztrene.planofacil.ui.home.projects

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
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

private data class ProjectItem(
    val id: String,
    @param:StringRes val titleRes: Int,
    @param:StringRes val metaRes: Int,
    @param:DrawableRes val previewRes: Int
)

private val GridProjects = listOf(
    ProjectItem(
        id = "bedroom",
        titleRes = R.string.demo_project_bedroom_title,
        metaRes = R.string.demo_project_bedroom_meta,
        previewRes = R.drawable.thumb_bedroom_3x3
    ),
    ProjectItem(
        id = "house-2f",
        titleRes = R.string.demo_project_house_title,
        metaRes = R.string.demo_project_house_meta,
        previewRes = R.drawable.thumb_house_2f
    ),
    ProjectItem(
        id = "bath",
        titleRes = R.string.demo_project_bath_title,
        metaRes = R.string.demo_project_bath_meta,
        previewRes = R.drawable.thumb_bath_full
    ),
    ProjectItem(
        id = "study",
        titleRes = R.string.demo_project_study_title,
        metaRes = R.string.demo_project_study_meta,
        previewRes = R.drawable.thumb_study_home
    )
)

@Composable
internal fun MisProyectosScreen(
    onOpenProject: () -> Unit,
    onNewPlan: () -> Unit,
    onSelectTab: (HomeTab) -> Unit,
    modifier: Modifier = Modifier
) {
    val recentTitle = stringResource(R.string.demo_project_recent_title)

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        bottomBar = {
            HomeBottomBar(
                selectedTab = HomeTab.PROJECTS,
                onSelectTab = onSelectTab
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onNewPlan,
                shape = RoundedCornerShape(18.dp),
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 4.dp),
                icon = {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = null
                    )
                },
                text = {
                    Text(
                        text = stringResource(R.string.projects_new_fab),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            )
        }
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 96.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            item(key = "header", span = { GridItemSpan(maxLineSpan) }) {
                Text(
                    text = stringResource(R.string.projects_title),
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-0.5).sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.semantics { heading() }
                )
            }

            item(key = "recent_section", span = { GridItemSpan(maxLineSpan) }) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = stringResource(R.string.projects_section_recent),
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = (-0.15).sp
                        ),
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.semantics { heading() }
                    )
                    RecentProjectCollageCard(
                        projectId = "recent",
                        title = recentTitle,
                        meta = stringResource(R.string.demo_project_recent_meta),
                        onOpen = onOpenProject
                    )
                }
            }

            item(key = "all_section_heading", span = { GridItemSpan(maxLineSpan) }) {
                Text(
                    text = stringResource(R.string.projects_section_all),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-0.15).sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.semantics { heading() }
                )
            }

            items(items = GridProjects, key = { it.id }) { project ->
                ProjectGridItem(
                    project = project,
                    onOpen = onOpenProject
                )
            }
        }
    }
}

@Composable
private fun RecentProjectCollageCard(
    projectId: String,
    title: String,
    meta: String,
    onOpen: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Surface(
            onClick = onOpen,
            modifier = Modifier
                .fillMaxWidth()
                .height(176.dp),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            shadowElevation = 2.dp
        ) {
            Row(modifier = Modifier.fillMaxSize()) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(MaterialTheme.colorScheme.surfaceContainerLowest)
                        .padding(6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.preview_planta_2d),
                        contentDescription = stringResource(R.string.projects_preview_planta_cd, title),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                VerticalDivider(
                    thickness = 2.dp,
                    color = MaterialTheme.colorScheme.surfaceContainerHigh
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                        .padding(6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.preview_vista_3d),
                        contentDescription = stringResource(R.string.projects_preview_3d_cd, title),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }

        ProjectMetaFooter(
            title = title,
            meta = meta,
            onOpen = onOpen,
            keyTag = projectId
        )
    }
}

@Composable
private fun ProjectGridItem(
    project: ProjectItem,
    onOpen: () -> Unit,
    modifier: Modifier = Modifier
) {
    val title = stringResource(project.titleRes)
    val meta = stringResource(project.metaRes)

    Column(modifier = modifier.fillMaxWidth()) {
        Surface(
            onClick = onOpen,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLowest,
            shadowElevation = 2.dp
        ) {
            Image(
                painter = painterResource(project.previewRes),
                contentDescription = stringResource(R.string.projects_preview_plan_cd, title),
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(6.dp)
            )
        }

        ProjectMetaFooter(
            title = title,
            meta = meta,
            onOpen = onOpen,
            keyTag = project.id
        )
    }
}

@Composable
private fun ProjectMetaFooter(
    title: String,
    meta: String,
    onOpen: () -> Unit,
    keyTag: String,
    modifier: Modifier = Modifier
) {
    var menuExpanded by remember(keyTag) { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 8.dp, start = 2.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = (-0.1).sp
                ),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Box {
                IconButton(
                    onClick = { menuExpanded = true },
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.MoreVert,
                        contentDescription = stringResource(R.string.projects_more_options_cd, title),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                }
                DropdownMenu(
                    expanded = menuExpanded,
                    onDismissRequest = { menuExpanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.projects_action_open)) },
                        onClick = {
                            menuExpanded = false
                            onOpen()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.projects_action_duplicate)) },
                        onClick = { menuExpanded = false }
                    )
                }
            }
        }
        Text(
            text = meta,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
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
private fun MisProyectosPreview() {
    PlanoFacilTheme {
        MisProyectosScreen(
            onOpenProject = {},
            onNewPlan = {},
            onSelectTab = {}
        )
    }
}
