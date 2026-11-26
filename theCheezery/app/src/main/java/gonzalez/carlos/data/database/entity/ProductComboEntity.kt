package gonzalez.carlos.data.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "ProductCombo",
    primaryKeys = ["idCombo", "idProduct"],
    foreignKeys = [
        ForeignKey(entity = ComboEntity::class, parentColumns = ["idCombo"], childColumns = ["idCombo"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = ProductEntity::class, parentColumns = ["idProduct"], childColumns = ["idProduct"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("idProduct"), Index(value = ["idCombo", "idProduct"], unique = true)]
)
data class ProductComboEntity(
    @ColumnInfo(name = "idCombo") val comboId: Int,
    @ColumnInfo(name = "idProduct") val productId: Int
)
