package gonzalez.carlos.model.data

import gonzalez.carlos.model.domain.ProductCategory

val productCategories = listOf(
    ProductCategory("hot_drinks", "Hot Drinks", hotDrinks),
    ProductCategory("cold_drinks", "Cold Drinks", coldDrinks),
    ProductCategory("salties", "Salties", salties),
    ProductCategory("sweets", "Sweets", sweets)
)

fun getCategoryById(id: String): ProductCategory? = productCategories.firstOrNull { it.id == id }
