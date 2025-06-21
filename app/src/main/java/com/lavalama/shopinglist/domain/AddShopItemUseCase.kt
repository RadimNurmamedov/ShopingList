package com.lavalama.shopinglist.domain

class AddShopItemUseCase(
    private val shopListRepository: ShopListRepository
) {
    fun addItem(shopItem: ShopItem){
        shopListRepository.addShopItem(shopItem)
    }
}