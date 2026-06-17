package com.kilauwash.membership

import android.app.Application
import com.kilauwash.membership.data.database.KilauWashDatabase
import com.kilauwash.membership.data.repository.KilauWashRepository

class KilauWashApp : Application() {

    private val database by lazy { KilauWashDatabase.getInstance(this) }

    val repository by lazy {
        KilauWashRepository(
            memberDao = database.memberDao(),
            transactionDao = database.transactionDao(),
            rewardDao = database.rewardDao()
        )
    }
}
