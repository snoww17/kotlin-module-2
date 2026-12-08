package ru.mirea.kotlin.module2

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import java.io.Serializable
import kotlin.random.Random

private const val FREE_DELIVERY_THRESHOLD = 500L

internal data class Product(val id: Int, val name: String, val price: Int) : Serializable

internal data class Cart(val products: List<Product>) : Serializable {
    val total: Long
        get() = products.sumOf { it.price.toLong() }

    fun addProduct(price: Int): Cart {
        val index = products.size
        return Cart(products + Product(index, "Товар #${index + 1}", price))
    }

    fun removeLastProduct(): Cart = Cart(products.dropLast(1))
}

private val initialCart = Cart(
    listOf(Product(0, "Товар #1", 100), Product(1, "Товар #2", 150), Product(2, "Товар #3", 56))
)

@Composable
internal fun ShoppingCartScreen() {
    var cart by rememberSaveable { mutableStateOf(initialCart) }
    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        LazyColumn(
            modifier = Modifier.weight(1f, fill = false),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(cart.products, key = { it.id }) { product ->
                Text(stringResource(R.string.product_price, product.name, product.price))
            }
        }
        Text(
            text = stringResource(R.string.cart_total, cart.total),
            style = MaterialTheme.typography.titleMedium
        )
        Button(onClick = {
            cart = cart.addProduct(Random.nextInt(0, 100))
            if (cart.total > FREE_DELIVERY_THRESHOLD) {
                Toast.makeText(context, R.string.free_delivery, Toast.LENGTH_SHORT).show()
            }
        }) {
            Text(stringResource(R.string.add_product))
        }
        if (cart.products.isNotEmpty()) {
            OutlinedButton(onClick = { cart = cart.removeLastProduct() }) {
                Text(stringResource(R.string.remove_product))
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 400)
@Composable
private fun ShoppingCartPreview() = ModuleTheme { ShoppingCartScreen() }
