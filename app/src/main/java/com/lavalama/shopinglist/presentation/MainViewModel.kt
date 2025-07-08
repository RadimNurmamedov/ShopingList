package com.lavalama.shopinglist.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.lavalama.shopinglist.data.ShopListRepositoryImpl
import com.lavalama.shopinglist.domain.DeleteShopItemUseCase
import com.lavalama.shopinglist.domain.EditShopItemUseCase
import com.lavalama.shopinglist.domain.GetShopListUseCase
import com.lavalama.shopinglist.domain.ShopItem

class MainViewModel: ViewModel() {

    private val repository = ShopListRepositoryImpl

    private val getShopListUseCase = GetShopListUseCase(repository)
    private val deleteShopItemUseCase = DeleteShopItemUseCase(repository)
    private val editShopItemUseCase = EditShopItemUseCase(repository)

    val shopList = getShopListUseCase.getList()

    fun deleteShopItem(shopItem: ShopItem){
        deleteShopItemUseCase.deleteItem(shopItem)
    }
    fun editShopItem(shopItem: ShopItem){
        val newItem = shopItem.copy(isEnable = !shopItem.isEnable)
        editShopItemUseCase.editShopItem(newItem)
    }
}