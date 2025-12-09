package com.yeditepe.acm31sec2project.week9.serviceclient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.yeditepe.acm31sec2project.week9.serviceclient.FakeAPIStoreService


object APIClient {

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://fakestoreapi.com")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    val api= retrofit.create(FakeAPIStoreService::class.java)

}