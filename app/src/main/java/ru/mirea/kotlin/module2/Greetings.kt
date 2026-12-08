package ru.mirea.kotlin.module2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun Hello(name: String?) {
    Text(
        text = if (name == null) {
            stringResource(R.string.missing_name)
        } else {
            stringResource(R.string.greeting, name)
        },
        style = MaterialTheme.typography.headlineSmall,
        color = Color.Black,
        textAlign = TextAlign.Center
    )
}

@Composable
internal fun GreetingScreen(name: String?, background: Color = Color.White) {
    Box(
        modifier = Modifier.fillMaxSize().background(background).padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Hello(name)
    }
}

@Preview(name = "portrait", showSystemUi = true, device = "spec:width=411dp,height=891dp")
@Preview(name = "landscape", showSystemUi = true, device = "spec:width=411dp,height=891dp,orientation=landscape")
@Composable
internal fun HelloPreview() {
    ModuleTheme {
        GreetingScreen(stringResource(R.string.example_name))
    }
}

@Preview(
    name = "round",
    showSystemUi = true,
    showBackground = true,
    backgroundColor = 0xFFFFFF00,
    device = "spec:width=200dp,height=200dp,isRound=true"
)
@Composable
internal fun HelloRoundPreview() {
    ModuleTheme {
        GreetingScreen(stringResource(R.string.example_name), Color.Yellow)
    }
}
