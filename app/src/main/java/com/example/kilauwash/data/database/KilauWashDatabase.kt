package com.kilauwash.membership.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.RoomDatabase.Callback
import androidx.sqlite.db.SupportSQLiteDatabase
import com.kilauwash.membership.data.dao.MemberDao
import com.kilauwash.membership.data.dao.RewardDao
import com.kilauwash.membership.data.dao.TransactionDao
import com.kilauwash.membership.data.entity.Member
import com.kilauwash.membership.data.entity.Reward
import com.kilauwash.membership.data.entity.Transaction
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Member::class, Transaction::class, Reward::class],
    version = 1,
    exportSchema = false
)
abstract class KilauWashDatabase : RoomDatabase() {

    abstract fun memberDao(): MemberDao
    abstract fun transactionDao(): TransactionDao
    abstract fun rewardDao(): RewardDao

    companion object {
        @Volatile
        private var INSTANCE: KilauWashDatabase? = null

        fun getInstance(context: Context): KilauWashDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    KilauWashDatabase::class.java,
                    "kilau_wash.db"
                )
                    .addCallback(SeedCallback())
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class SeedCallback : Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    database.rewardDao().insertAll(
                        listOf(
                            Reward(name = "Cuci Motor Gratis", pointCost = 50, description = "Tukar poin Anda dengan satu kali cuci motor gratis."),
                            Reward(name = "Detailing Motor Gratis", pointCost = 65, description = "Nikmati layanan detailing motor lengkap tanpa biaya."),
                            Reward(name = "Cuci Mobil Gratis", pointCost = 100, description = "Tukar poin Anda dengan satu kali cuci mobil gratis."),
                            Reward(name = "Detailing Mobil Gratis", pointCost = 135, description = "Detailing mobil menyeluruh gratis sebagai apresiasi loyalitas Anda.")
                        )
                    )
                }
            }
        }
    }
}
