package com.lavalama.shopinglist.data

import com.lavalama.shopinglist.domain.ShopItem
import javax.inject.Inject

class ShopListMapper @Inject constructor() {

    fun mapDbModelToEntity(shopItemDbModel: ShopItemDbModel): ShopItem{
        return ShopItem(
            name = shopItemDbModel.name,
            count = shopItemDbModel.count,
            isEnable = shopItemDbModel.isEnable,
            id = shopItemDbModel.id
        )
    }

    fun mapEntityToDbModel(shopItem: ShopItem): ShopItemDbModel{
        return ShopItemDbModel(
            id = shopItem.id,
            name = shopItem.name,
            count = shopItem.count,
            isEnable = shopItem.isEnable
        )
    }

    fun mapListDbModelToListEntity(list: List<ShopItemDbModel>): List<ShopItem>{
        return list.map {
            mapDbModelToEntity(it)
        }
    }
}