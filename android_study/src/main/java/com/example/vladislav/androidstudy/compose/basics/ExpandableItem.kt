package com.example.vladislav.androidstudy.compose.basics

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.vladislav.androidstudy.R

/**
 * Separate expandable item could be replaced with code in Greeting of JetpackComposeBasicsActivity.
 * Created as a coding practice.
 */
@Composable
fun ExpandableItem(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    text: String
) {
    var expanded by remember { mutableStateOf(false) }
    Card(
        modifier.clickable {
            expanded = !expanded
        }
    ) {
        Row(
            modifier = modifier
                .animateContentSize(
                    spring(
                        dampingRatio = Spring.DampingRatioHighBouncy,
                        stiffness = Spring.StiffnessLow,
                    )
                )
                .padding(16.dp)
                .height(IntrinsicSize.Min), // This one doesn't help
//            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
//                        .padding(bottom = extraPadding.coerceAtLeast(0.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineLarge
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.headlineLarge
                )
                Text(
                    maxLines = if (expanded) Int.MAX_VALUE else 1,
                    text = text,
                    style = MaterialTheme.typography.bodyLarge,
                    overflow = TextOverflow.Ellipsis
                )
            }
            IconButton(
//                modifier = Modifier
//                    .align(Alignment.CenterVertically)
//                    .padding(end = 8.dp)
//                    .clip(CircleShape),
                onClick = {
                    expanded = !expanded
                },
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = MaterialTheme.colorScheme.onPrimary,
                    contentColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Icon(
                    imageVector = if (expanded)
                        Icons.Default.ExpandLess
                    else
                        Icons.Default.ExpandMore,
                    contentDescription =
                        if (expanded)
                            stringResource(R.string.show_less)
                        else
                            stringResource(R.string.show_more)
                )
            }
        }
    }
}