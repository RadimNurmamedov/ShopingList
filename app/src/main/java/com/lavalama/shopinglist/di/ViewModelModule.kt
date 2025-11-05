package com.lavalama.shopinglist.di

import androidx.lifecycle.ViewModel
import com.lavalama.shopinglist.presentation.MainViewModel
import com.lavalama.shopinglist.presentation.ShopItemViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap


@Module
interface ViewModelModule {


    @IntoMap
    @MainViewModelKey(ShopItemViewModel::class)
    @Binds
    fun bindShopItemViewModel(impl: ShopItemViewModel): ViewModel

    @IntoMap
    @MainViewModelKey(MainViewModel::class)
    @Binds
    fun bindMainViewModel(impl: MainViewModel): ViewModel
}