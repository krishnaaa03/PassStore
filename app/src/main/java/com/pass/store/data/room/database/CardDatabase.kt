package com.pass.store.data.room.database

import androidx.room.Database
import androidx.room. RoomDatabase
import androidx.room.TypeConverters
import com.pass.store.data.room. converters.CardConverters
import com.pass.store.data. room.dao.CardDao
import com.pass.store.data.room.model.Card

@Database(
    entities = [Card:: class],
    version = 2,
    exportSchema = false
)
@TypeConverters(CardConverters::class)
abstract class CardDatabase : RoomDatabase() {
    abstract fun cardDao(): CardDao
}