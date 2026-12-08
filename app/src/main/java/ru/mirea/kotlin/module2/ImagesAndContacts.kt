package ru.mirea.kotlin.module2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
internal fun CircleExamples() {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        CornerCircle()
        StretchedCircle()
    }
}

@Composable
fun CornerCircle() {
    Box(Modifier.size(240.dp, 120.dp).background(Color.Black)) {
        Image(
            painter = painterResource(R.drawable.circle),
            contentDescription = null,
            modifier = Modifier.size(48.dp).align(Alignment.TopEnd)
        )
    }
}

@Composable
fun StretchedCircle() {
    Box(
        modifier = Modifier.size(240.dp, 120.dp).background(Color.Blue),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.circle),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds,
            colorFilter = ColorFilter.tint(Color(0xFF80278C))
        )
    }
}

private data class Contact(
    val firstName: String,
    val patronymic: String,
    val surname: String,
    val phone: String,
    val address: String
) {
    val lines: List<String>
        get() = listOf(
            "Имя: $firstName",
            "Отчество: $patronymic",
            "Фамилия: $surname",
            "Мобильный телефон: $phone",
            "Адрес: $address"
        )
}

private val sampleContacts = listOf(
    Contact("Евгений", "Андреевич", "Лукашин", "+7 495 495 95 95", "г. Москва, 3-я улица Строителей, д. 25, кв. 12"),
    Contact("Василий", "Егорович", "Кузякин", "---", "Ивановская область, дер. Крутово, д. 4"),
    Contact("Людмила", "Прокофьевна", "Калугина", "+7 495 788 78 78", "Москва, Большая Никитская, д. 43, кв. 290")
)

@Composable
internal fun ContactExamples() {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ContactColumn(sampleContacts.first())
        ContactList()
        ContactRow(sampleContacts.first())
    }
}

@Composable
private fun ContactColumn(
    contact: Contact,
    modifier: Modifier = Modifier,
    centered: Boolean = false
) {
    val alignment = if (centered) Alignment.CenterHorizontally else Alignment.Start
    val textAlignment = if (centered) TextAlign.Center else TextAlign.Start
    Column(modifier = modifier, horizontalAlignment = alignment) {
        contact.lines.forEach { line ->
            Text(line, color = Color.Black, textAlign = textAlignment)
        }
    }
}

@Composable
private fun ContactList() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        sampleContacts.forEach { contact ->
            ContactColumn(
                contact = contact,
                modifier = Modifier.fillMaxWidth().background(Color.LightGray).padding(8.dp),
                centered = true
            )
        }
    }
}

@Composable
private fun ContactRow(contact: Contact) {
    Row(
        modifier = Modifier.fillMaxWidth().background(Color.LightGray).padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ContactColumn(contact, Modifier.weight(1f), centered = true)
        Image(
            painter = painterResource(R.drawable.contact_star),
            contentDescription = null,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Preview(name = "Column — контакт", showBackground = true, widthDp = 390)
@Composable
private fun ContactColumnPreview() = ModuleTheme { ContactColumn(sampleContacts.first()) }

@Preview(name = "Column — список", showBackground = true, widthDp = 390)
@Composable
private fun ContactListPreview() = ModuleTheme { ContactList() }

@Preview(name = "Row — контакт с изображением", showBackground = true, widthDp = 390)
@Composable
private fun ContactRowPreview() = ModuleTheme { ContactRow(sampleContacts.first()) }

@Preview(name = "Исходный размер", showBackground = true)
@Composable
private fun CornerCirclePreview() = CornerCircle()

@Preview(name = "Растяжение и tint", showBackground = true)
@Composable
private fun StretchedCirclePreview() = StretchedCircle()
