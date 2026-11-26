package gonzalez.carlos.data.repository

import android.content.Context
import androidx.room.withTransaction
import gonzalez.carlos.data.database.AppDatabase
import gonzalez.carlos.data.database.entity.ComboEntity
import gonzalez.carlos.data.database.entity.ProductComboEntity
import gonzalez.carlos.data.database.entity.ProductEntity
import gonzalez.carlos.data.relation.ComboWithProducts
import gonzalez.carlos.model.data.coldDrinks
import gonzalez.carlos.model.data.hotDrinks
import gonzalez.carlos.model.data.salties
import gonzalez.carlos.model.data.sweets
import gonzalez.carlos.model.domain.Product
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CheezeryRepository(private val database: AppDatabase, private val context: Context) {
    fun getProducts(category: String): Flow<List<Product>> = database.productDao().getByCategory(category).map { rows ->
        rows.map { it.toProduct() }
    }

    fun getAllProducts(): Flow<List<Product>> = database.productDao().getAll().map { rows -> rows.map { it.toProduct() } }

    fun getCombos(): Flow<List<ComboWithProducts>> = database.comboDao().getWithProducts()

    suspend fun addToCartProduct(id: Int): Product? = database.productDao().getById(id)?.toProduct()

    suspend fun createCombo(name: String, price: Float, productIds: List<Int>) {
        database.withTransaction {
            val comboId = database.comboDao().insert(ComboEntity(name = name, price = price)).toInt()
            database.productComboDao().insert(productIds.distinct().map { ProductComboEntity(comboId, it) })
        }
    }

    suspend fun seedProducts() {
        if (database.productDao().getById(1) != null) return
        val products = listOf(
            "cold_drinks" to coldDrinks,
            "hot_drinks" to hotDrinks,
            "sweets" to sweets,
            "salties" to salties
        ).flatMap { (category, list) -> list.map { product ->
            ProductEntity(name = product.name, price = product.price,
                image = context.resources.getResourceEntryName(product.image),
                description = product.description, category = category)
        } }
        database.productDao().insert(products)
    }

    private fun ProductEntity.toProduct(): Product {
        val imageId = image?.let { name ->
            context.resources.getIdentifier(name, "drawable", context.packageName)
        } ?: 0
        return Product(name, price, imageId, description, id, category)
    }
}
