package gonzalez.carlos.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import gonzalez.carlos.data.database.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insert(product: ProductEntity): Long
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insert(products: List<ProductEntity>): List<Long>
    @Update suspend fun update(product: ProductEntity)
    @Delete suspend fun delete(product: ProductEntity)
    @Query("SELECT * FROM Products ORDER BY nameProduct") fun getAll(): Flow<List<ProductEntity>>
    @Query("SELECT * FROM Products WHERE idProduct = :id") suspend fun getById(id: Int): ProductEntity?
    @Query("SELECT * FROM Products WHERE nameProduct LIKE '%' || :name || '%' ORDER BY nameProduct") fun searchByName(name: String): Flow<List<ProductEntity>>
    @Query("SELECT * FROM Products WHERE categoryProduct = :category ORDER BY nameProduct") fun getByCategory(category: String): Flow<List<ProductEntity>>
}
