package com.lavalama.shopinglist.di

import androidx.lifecycle.ViewModel
import dagger.MapKey
import kotlin.reflect.KClass

@MapKey
@Retention(AnnotationRetention.RUNTIME)
annotation class ShopItemViewModelKey(val value: KClass<out ViewModel>)
