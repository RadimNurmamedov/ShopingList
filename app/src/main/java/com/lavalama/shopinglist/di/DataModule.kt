package com.lavalama.shopinglist.di

import android.app.Application
import com.lavalama.shopinglist.data.AppDatabase
import com.lavalama.shopinglist.data.ShopListDao
import com.lavalama.shopinglist.data.ShopListRepositoryImpl
import com.lavalama.shopinglist.domain.ShopListRepository
import dagger.Binds
import dagger.Module
import dagger.Provides

@Module
interface DataModule {

    @Binds
    @ApplicationScope
    fun bindMainRepository(impl: ShopListRepositoryImpl): ShopListRepository


    companion object{

    }
    @Provides
    @ApplicationScope
    fun provideShopListDao(
        application: Application
    ): ShopListDao{
        return AppDatabase.getInstance(application).shopListDao()
    }
}