package gonzalez.carlos.view.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import gonzalez.carlos.data.relation.ComboWithProducts
import gonzalez.carlos.model.domain.Product

@Composable
fun CombosScreen(
    combos: List<ComboWithProducts>, products: List<Product>,
    onCreate: (String, Float, List<Int>) -> Unit, onBack: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf(setOf<Int>()) }
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        TextButton(onClick = onBack) { Text("‹ Menú") }
        Text("Combos", fontSize = 30.sp)
        LazyColumn(Modifier.weight(1f)) {
            items(combos, key = { it.combo.id }) { combo ->
                Text("${combo.combo.name}  $${"%.1f".format(combo.combo.price)}", fontSize = 18.sp)
                Text(combo.products.joinToString { it.name }, modifier = Modifier.padding(bottom = 12.dp))
            }
        }
        Text("Crear combo", fontSize = 22.sp)
        OutlinedTextField(name, { name = it }, label = { Text("Nombre") }, singleLine = true)
        OutlinedTextField(price, { price = it }, label = { Text("Precio") }, singleLine = true)
        LazyColumn(Modifier.weight(1f)) {
            items(products, key = { it.id }) { product ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(product.name, Modifier.weight(1f))
                    Checkbox(checked = product.id in selected, onCheckedChange = { checked ->
                        selected = if (checked) selected + product.id else selected - product.id
                    })
                }
            }
        }
        Button(onClick = {
            val value = price.toFloatOrNull()
            if (name.isNotBlank() && value != null && selected.isNotEmpty()) {
                onCreate(name.trim(), value, selected.toList())
                name = ""
                price = ""
                selected = emptySet()
            }
        }, enabled = name.isNotBlank() && price.toFloatOrNull() != null && selected.isNotEmpty()) {
            Text("Guardar combo")
        }
    }
}
