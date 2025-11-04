package com.lavalama.shopinglist.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.lavalama.shopinglist.domain.ShopItem.Companion.UNDEFINED_ID

@Entity(tableName = "shop_items")
data class ShopItemDbModel(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val name: String,
    val count: Int,
    val isEnable: Boolean
)