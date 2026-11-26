package gonzalez.carlos.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import gonzalez.carlos.data.dao.ComboDao
import gonzalez.carlos.data.dao.ProductComboDao
import gonzalez.carlos.data.dao.ProductDao
import gonzalez.carlos.data.database.entity.ComboEntity
import gonzalez.carlos.data.database.entity.ProductComboEntity
import gonzalez.carlos.data.database.entity.ProductEntity

@Database(entities = [ProductEntity::class, ComboEntity::class, ProductComboEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun comboDao(): ComboDao
    abstract fun productComboDao(): ProductComboDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(context, AppDatabase::class.java, "cheezery.db")
                    .fallbackToDestructiveMigration()
                    .build().also { INSTANCE = it }
            }
        }
    }
}
