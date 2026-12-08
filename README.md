# Модуль 2. Практические задания по Jetpack Compose

Откройте папку проекта в Android Studio. Для сборки нужны Android SDK 36 и JDK 17 или 21. Используйте меню «Задания» в приложении для перехода между экранами.

| № | Где посмотреть |
|---|---|
| 1 | При запуске сборка `namedDebug` вызывает `Hello("Александр")`, а `missingDebug` вызывает `Hello(null)`. |
| 2 | В `Greetings.kt` доступны предпросмотры `portrait`, `landscape` и `round` с системным UI. |
| 3 | Экран «Оформление текста» и три предпросмотра в `TextAndButton.kt`. |
| 4–5 | Экраны «Кнопка» и «Инициалы», предпросмотры в `TextAndButton.kt`. |
| 6–7 | Экраны «Векторные изображения» и «Контакты», отдельные предпросмотры в `ImagesAndContacts.kt`. |
| 8 | Экран «Трекер воды». Кнопка добавляет 250 мл. «Завершить день» записывает результат дня, обнуляет объём и обновляет серию. |
| 9 | Четыре инструментальных теста в `app/src/androidTest/java/ru/mirea/kotlin/module2/WaterTrackerTest.kt`. |
| 10 | Экран «Корзина». Сумма вычисляется по текущему содержимому. При добавлении товара с итогом выше 500 рублей появляется Toast. |

Сборка двух APK в PowerShell

```powershell
.\gradlew.bat :app:assembleNamedDebug :app:assembleMissingDebug
```

Запуск UI-тестов на подключённом Android-устройстве или эмуляторе

```powershell
.\gradlew.bat :app:connectedNamedDebugAndroidTest
```
