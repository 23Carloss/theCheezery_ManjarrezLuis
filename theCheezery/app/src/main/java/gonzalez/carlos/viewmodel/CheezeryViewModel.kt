package gonzalez.carlos.viewModel

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import android.content.Context
import gonzalez.carlos.data.database.AppDatabase
import gonzalez.carlos.data.repository.CheezeryRepository
import gonzalez.carlos.data.relation.ComboWithProducts
import gonzalez.carlos.model.domain.CartItem
import gonzalez.carlos.model.domain.Product
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

data class CheezeryUiState(
    val email: String = "",
    val password: String = "",
    val loginError: String? = null,
    val cart: List<CartItem> = emptyList(),
    val products: List<Product> = emptyList(),
    val combos: List<ComboWithProducts> = emptyList()
)

class CheezeryViewModel(context: Context) : ViewModel() {
    private val repository = CheezeryRepository(AppDatabase.getInstance(context), context.applicationContext)
    var state by mutableStateOf(CheezeryUiState())
        private set

    private var nextCartId = 0L

    init {
        viewModelScope.launch {
            repository.seedProducts()
            repository.getCombos().collectLatest { state = state.copy(combos = it) }
        }
    }

    fun loadProducts(category: String) {
        viewModelScope.launch { repository.getProducts(category).collectLatest { state = state.copy(products = it) } }
    }

    fun loadAllProducts() {
        viewModelScope.launch { repository.getAllProducts().collectLatest { state = state.copy(products = it) } }
    }

    fun createCombo(name: String, price: Float, productIds: List<Int>) {
        viewModelScope.launch { repository.createCombo(name, price, productIds) }
    }

    fun updateEmail(value: String) {
        state = state.copy(email = value, loginError = null)
    }

    fun updatePassword(value: String) {
        state = state.copy(password = value, loginError = null)
    }

    /** Returns true when the required fields and email format are valid. */
    fun validateLogin(): Boolean {
        val email = state.email.trim()
        val error = when {
            email.isBlank() || state.password.isBlank() -> "Completa el correo y la contraseña."
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Escribe un correo electrónico válido."
            else -> null
        }
        state = state.copy(email = email, loginError = error)
        return error == null
    }

    fun addToCart(product: Product) {
        state = state.copy(cart = state.cart + CartItem(nextCartId++, product))
    }

    fun addToCart(productId: Int) {
        viewModelScope.launch { repository.addToCartProduct(productId)?.let { addToCart(it) } }
    }

    fun removeFromCart(itemId: Long) {
        state = state.copy(cart = state.cart.filterNot { it.id == itemId })
    }
}
