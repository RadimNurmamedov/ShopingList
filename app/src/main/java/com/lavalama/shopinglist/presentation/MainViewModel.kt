package com.lavalama.shopinglist.presentation

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lavalama.shopinglist.data.ShopListRepositoryImpl
import com.lavalama.shopinglist.domain.DeleteShopItemUseCase
import com.lavalama.shopinglist.domain.EditShopItemUseCase
import com.lavalama.shopinglist.domain.GetShopListUseCase
import com.lavalama.shopinglist.domain.ShopItem
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class MainViewModel(application: Application): AndroidViewModel(application) {

    private val repository = ShopListRepositoryImpl(application)

    private val getShopListUseCase = GetShopListUseCase(repository)
    private val deleteShopItemUseCase = DeleteShopItemUseCase(repository)
    private val editShopItemUseCase = EditShopItemUseCase(repository)

    private val scope = CoroutineScope(Dispatchers.IO)

    val shopList = getShopListUseCase.getList()

    fun deleteShopItem(shopItem: ShopItem){
        viewModelScope.launch {
            deleteShopItemUseCase.deleteItem(shopItem)
        }

    }
    fun editShopItem(shopItem: ShopItem){
        viewModelScope.launch {
            val newItem = shopItem.copy(isEnable = !shopItem.isEnable)
            editShopItemUseCase.editShopItem(newItem)
        }
    }
}