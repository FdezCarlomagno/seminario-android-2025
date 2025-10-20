package com.example.videogamesapp.di

import android.content.Context
import com.example.videogamesapp.BuildConfig
import com.example.videogamesapp.ddl.models.VideojuegosApi
import com.example.videogamesapp.utils.FilterPreferences
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton
import dagger.hilt.android.qualifiers.ApplicationContext

@Module
@InstallIn(SingletonComponent::class)
object VideogamesModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideVideojuegosApi(retrofit: Retrofit): VideojuegosApi {
        return retrofit.create(VideojuegosApi::class.java)
    }

    @Provides
    @Singleton
    fun provideFilterPreferences(@ApplicationContext context: Context): FilterPreferences {
        return FilterPreferences(context)
    }
}
