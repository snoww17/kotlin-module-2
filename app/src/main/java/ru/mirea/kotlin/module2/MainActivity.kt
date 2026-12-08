package ru.mirea.kotlin.module2

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ModuleTheme {
                PracticeApp()
            }
        }
    }
}

private val moduleColors = lightColorScheme(
    primary = Color(0xFF5526A3),
    secondary = Color(0xFF435B88)
)

@Composable
internal fun ModuleTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = moduleColors, content = content)
}

private enum class PracticeScreen(val title: String, val menuLabel: String) {
    GREETING("Приветствие", "1–2. Приветствие и Preview"),
    TEXT("Оформление текста", "3. Оформление текста"),
    BUTTON("Кнопка", "4. Кнопка"),
    INITIALS("Инициалы", "5. Инициалы"),
    CIRCLES("Векторные изображения", "6. Векторные изображения"),
    CONTACTS("Контакты", "7. Контакты"),
    WATER("Модуль 2", "8–9. Трекер воды и UI-тесты"),
    CART("Корзина", "10. Корзина")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PracticeApp() {
    var screen by rememberSaveable { mutableStateOf(PracticeScreen.GREETING) }
    var menuOpen by remember { mutableStateOf(false) }
    val screenStates = rememberSaveableStateHolder()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(screen.title) },
                actions = {
                    Box {
                        TextButton(onClick = { menuOpen = true }) {
                            Text("Задания")
                        }
                        DropdownMenu(
                            expanded = menuOpen,
                            onDismissRequest = { menuOpen = false }
                        ) {
                            PracticeScreen.entries.forEach { destination ->
                                DropdownMenuItem(
                                    text = { Text(destination.menuLabel) },
                                    onClick = {
                                        screen = destination
                                        menuOpen = false
                                    }
                                )
                            }
                        }
                    }
                }
            )
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            screenStates.SaveableStateProvider(screen.name) {
                when (screen) {
                    PracticeScreen.GREETING -> {
                        val name = if (BuildConfig.SHOW_NAME) stringResource(R.string.example_name) else null
                        GreetingScreen(name)
                    }
                    PracticeScreen.TEXT -> ComposeTextExamples()
                    PracticeScreen.BUTTON -> StyledButton()
                    PracticeScreen.INITIALS -> InitialBadge()
                    PracticeScreen.CIRCLES -> CircleExamples()
                    PracticeScreen.CONTACTS -> ContactExamples()
                    PracticeScreen.WATER -> StoredWaterTracker()
                    PracticeScreen.CART -> ShoppingCartScreen()
                }
            }
        }
    }
}

@Composable
private fun StoredWaterTracker() {
    val context = LocalContext.current
    val preferences = remember(context) {
        context.getSharedPreferences("water_tracker", Context.MODE_PRIVATE)
    }
    val savedProgress = remember(preferences) {
        WaterProgress(
            millilitres = preferences.getInt("millilitres", 0),
            streak = preferences.getInt("streak", 0)
        )
    }
    WaterTracker(savedProgress) { progress ->
        preferences.edit()
            .putInt("millilitres", progress.millilitres)
            .putInt("streak", progress.streak)
            .apply()
    }
}
