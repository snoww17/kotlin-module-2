package ru.mirea.kotlin.module2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.io.Serializable

private const val GLASS_ML = 250
private const val DAILY_GOAL_ML = 1500

internal data class WaterProgress(val millilitres: Int = 0, val streak: Int = 0) : Serializable {
    fun drinkGlass(): WaterProgress = copy(millilitres = millilitres + GLASS_ML)

    fun finishDay(): WaterProgress = WaterProgress(
        streak = if (millilitres >= DAILY_GOAL_ML) streak + 1 else 0
    )
}

@Composable
internal fun WaterTracker(
    initialProgress: WaterProgress = WaterProgress(),
    onProgressChange: (WaterProgress) -> Unit = {}
) {
    var progress by rememberSaveable { mutableStateOf(initialProgress) }
    val primary = Color(0xFF3B588B)

    fun updateProgress(updated: WaterProgress) {
        progress = updated
        onProgressChange(updated)
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Text(
            text = stringResource(R.string.water_tracker),
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = primary
        )
        Text(
            text = stringResource(R.string.water_volume, progress.millilitres),
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF384457)
        )
        Button(
            onClick = { updateProgress(progress.drinkGlass()) },
            colors = ButtonDefaults.buttonColors(containerColor = primary)
        ) {
            Text(stringResource(R.string.add_water), fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
        OutlinedButton(onClick = { updateProgress(progress.finishDay()) }) {
            Text(stringResource(R.string.finish_day))
        }
        Text(
            text = stringResource(R.string.water_streak, progress.streak),
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 580)
@Composable
private fun WaterTrackerPreview() {
    ModuleTheme { WaterTracker(initialProgress = WaterProgress(750)) }
}
