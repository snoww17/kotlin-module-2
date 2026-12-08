package ru.mirea.kotlin.module2

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun ComposeTextExamples() {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        GreenItalicText()
        EllipsisText()
        IndentedText()
    }
}

@Composable
private fun GreenItalicText() {
    Text(
        text = stringResource(R.string.compose_description),
        modifier = Modifier.fillMaxWidth(),
        color = Color.Green,
        fontSize = 16.sp,
        fontStyle = FontStyle.Italic,
        textAlign = TextAlign.Center
    )
}

@Composable
private fun EllipsisText() {
    Text(
        text = stringResource(R.string.compose_description),
        modifier = Modifier.fillMaxWidth(),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
    )
}

@Composable
private fun IndentedText() {
    Text(
        text = stringResource(R.string.compose_description),
        modifier = Modifier.fillMaxWidth().background(Color.Green),
        color = Color.Black,
        fontSize = 24.sp,
        textDecoration = TextDecoration.Underline,
        style = TextStyle(textIndent = TextIndent(firstLine = 48.sp))
    )
}

@Composable
internal fun StyledButton() {
    Button(
        onClick = {},
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, Color.Gray),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.LightGray,
            contentColor = Color.Black
        )
    ) {
        Text(stringResource(R.string.press_me))
    }
}

@Composable
internal fun InitialBadge() {
    Box(
        modifier = Modifier.fillMaxWidth().height(100.dp)
            .background(Color.LightGray).padding(vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier.fillMaxHeight()
                .aspectRatio(1f, matchHeightConstraintsFirst = true)
                .background(Color(0xFFFF5722), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(stringResource(R.string.initials), color = Color.Black, fontSize = 10.sp)
        }
    }
}

@Preview(name = "Курсив", showBackground = true, widthDp = 360)
@Composable
private fun GreenItalicPreview() = ModuleTheme { GreenItalicText() }

@Preview(name = "Одна строка", showBackground = true, widthDp = 360)
@Composable
private fun EllipsisPreview() = ModuleTheme { EllipsisText() }

@Preview(name = "Отступ первой строки", showBackground = true, widthDp = 360)
@Composable
private fun IndentedPreview() = ModuleTheme { IndentedText() }

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun ButtonPreview() = ModuleTheme { StyledButton() }

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun InitialBadgePreview() = ModuleTheme { InitialBadge() }
