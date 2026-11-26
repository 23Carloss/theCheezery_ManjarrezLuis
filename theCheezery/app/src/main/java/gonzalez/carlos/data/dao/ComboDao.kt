package gonzalez.carlos.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import gonzalez.carlos.data.database.entity.ComboEntity
import gonzalez.carlos.data.relation.ComboWithProducts
import kotlinx.coroutines.flow.Flow

@Dao
interface ComboDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insert(combo: ComboEntity): Long
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insert(combos: List<ComboEntity>): List<Long>
    @Update suspend fun update(combo: ComboEntity)
    @Delete suspend fun delete(combo: ComboEntity)
    @Query("SELECT * FROM Combos ORDER BY nameCombo") fun getAll(): Flow<List<ComboEntity>>
    @Query("SELECT * FROM Combos WHERE idCombo = :id") suspend fun getById(id: Int): ComboEntity?
    @Query("SELECT * FROM Combos WHERE nameCombo LIKE '%' || :name || '%' ORDER BY nameCombo") fun searchByName(name: String): Flow<List<ComboEntity>>
    @Transaction @Query("SELECT * FROM Combos ORDER BY nameCombo") fun getWithProducts(): Flow<List<ComboWithProducts>>
    @Transaction @Query("SELECT * FROM Combos WHERE idCombo = :id") fun getWithProducts(id: Int): Flow<ComboWithProducts?>
}
