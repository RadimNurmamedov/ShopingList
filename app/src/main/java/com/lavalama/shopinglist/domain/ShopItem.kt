package com.lavalama.shopinglist.domain

data class ShopItem(
    val id: Int,
    val name: String,
    val count: Int,
    var isEnable: Boolean = true
)
