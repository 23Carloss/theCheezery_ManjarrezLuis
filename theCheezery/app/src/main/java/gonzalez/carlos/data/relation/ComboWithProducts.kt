package gonzalez.carlos.data.relation

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import gonzalez.carlos.data.database.entity.ComboEntity
import gonzalez.carlos.data.database.entity.ProductComboEntity
import gonzalez.carlos.data.database.entity.ProductEntity

data class ComboWithProducts(
    @Embedded val combo: ComboEntity,
    @Relation(
        parentColumn = "idCombo",
        entityColumn = "idProduct",
        associateBy = Junction(value = ProductComboEntity::class, parentColumn = "idCombo", entityColumn = "idProduct")
    )
    val products: List<ProductEntity>
)
