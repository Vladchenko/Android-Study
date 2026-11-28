package com.example.vladislav.androidstudy.compose.basics

import android.content.res.Configuration.UI_MODE_NIGHT_NO
import android.content.res.Configuration.UI_MODE_NIGHT_YES
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.vladislav.androidstudy.R
import com.example.vladislav.androidstudy.compose.basics.ui.theme.AndroidStudyTheme


/**
 * https://developer.android.com/codelabs/jetpack-compose-basics
 */
class JetpackComposeBasicsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
        setContent {
            AndroidStudyTheme {
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                ) { innerPadding ->
                    MyApp(
                        modifier = Modifier
                            .padding(innerPadding),
                        names = List(1000) { "$it" }
                    )
                }
            }
        }
    }
}

@Composable
fun MyApp(
    modifier: Modifier = Modifier,
    names: List<String> = listOf("World", "Compose")
) {
    var shouldShowOnboarding by rememberSaveable { mutableStateOf(true) }

    Surface(modifier) {
        if (shouldShowOnboarding) {
            OnboardingScreen(onContinueClick = {
                shouldShowOnboarding = false
            })
        } else {
            Greetings(names = names)
        }
    }
}

@Composable
fun Greetings(
    modifier: Modifier = Modifier,
    names: List<String> = listOf("World", "Compose")
) {
    LazyColumn(
        modifier = modifier
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        items(names, key = { it }) { item ->
            Greeting(text = item, modifier = modifier.fillMaxWidth())
        }
//        for (item in names) {
//            Greeting(text = item, modifier = modifier.fillMaxWidth())
//        }
    }
}

@Composable
private fun Greeting(
    modifier: Modifier = Modifier,
    text: String
) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    val extraPadding by animateDpAsState(
        targetValue = if (expanded) 48.dp else 0.dp,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioHighBouncy,
            stiffness = Spring.StiffnessLow,
        ),
    )
    val animatedColor by animateColorAsState(
        targetValue =
            if (expanded) MaterialTheme.colorScheme.onPrimary
            else MaterialTheme.colorScheme.primary,
        animationSpec = tween(1000),
        label = "123"
    )
    Surface(
        color = animatedColor,//MaterialTheme.colorScheme.primary,
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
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
                    text = "Hello",
                    style = MaterialTheme.typography.headlineLarge
                )
                Text(
                    text = text,
                    style = MaterialTheme.typography.headlineLarge
                )
                Text(
                    maxLines = if (expanded) Int.MAX_VALUE else 1,
                    text = stringResource(R.string.lorem_ipsum),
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
//        ExpandableItem(
//            title = "Hello",
//            subtitle = text,
//            text = stringResource(R.string.lorem_ipsum)
//        )
    }
}

@Composable
fun OnboardingScreen(
    modifier: Modifier = Modifier,
    onContinueClick: () -> Unit
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Welcome to the Basics Codelab!")
        Button(
            modifier = Modifier.padding(vertical = 24.dp),
            onClick = onContinueClick
        ) {
            Text("Continue")
        }
    }
}

@Preview(
//    showBackground = true,
    widthDp = 600
)
@Composable
fun MyAppPreview() {
    // Preview предназначен для тестирования конкретного composables, а не всей структуры экрана.
    // Scaffold в preview только мешает — его фон перекрывает Surface. Если нужно проверить
    // Scaffold — делай отдельный preview для него, а не для Greeting2.
    AndroidStudyTheme {
        MyApp(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp), // This padding is passed down to Column
            names = List(1000) { "$it" }
        )
    }
}

@Preview(
//    showBackground = true,
    uiMode = UI_MODE_NIGHT_YES,
    widthDp = 600
)
@Composable
fun MyAppDarkPreview() {
    // Preview предназначен для тестирования конкретного composables, а не всей структуры экрана.
    // Scaffold в preview только мешает — его фон перекрывает Surface. Если нужно проверить
    // Scaffold — делай отдельный preview для него, а не для Greeting2.
    AndroidStudyTheme {
        MyApp(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp), // This padding is passed down to Column
            names = List(1000) { "$it" }
        )
    }
}

@Preview(
//    showBackground = true,
    uiMode = UI_MODE_NIGHT_NO,
    widthDp = 600
)
@Composable
fun GreetingsPreview() {
    AndroidStudyTheme {
        Greetings()
    }
}

@Preview(
//    showBackground = true,
    uiMode = UI_MODE_NIGHT_YES,
    widthDp = 600
)
@Composable
fun GreetingsDarkPreview() {
    AndroidStudyTheme {
        Greetings()
    }
}
