package gonzalez.carlos.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import gonzalez.carlos.data.database.entity.ProductComboEntity

@Dao
interface ProductComboDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insert(relation: ProductComboEntity)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insert(relations: List<ProductComboEntity>)
    @Query("DELETE FROM ProductCombo WHERE idCombo = :comboId") suspend fun deleteForCombo(comboId: Int)
    @Query("SELECT * FROM ProductCombo WHERE idCombo = :comboId") suspend fun getForCombo(comboId: Int): List<ProductComboEntity>
}
