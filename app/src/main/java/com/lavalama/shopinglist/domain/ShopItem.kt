package com.lavalama.shopinglist.domain

data class ShopItem(
    val name: String,
    val count: Int,
    var isEnable: Boolean = true,
    var id: Int = UNDEFINED_ID
)
{
    companion object{
        const val UNDEFINED_ID = -1
    }
}
