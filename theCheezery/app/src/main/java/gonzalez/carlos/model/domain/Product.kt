package gonzalez.carlos.model.domain

data class Product(val name: String = "",
                   val price: Float = 0F,
                   val image: Int,
                   val description: String? = null,
                   val id: Int = 0,
                   val categoryId: String = ""
)
