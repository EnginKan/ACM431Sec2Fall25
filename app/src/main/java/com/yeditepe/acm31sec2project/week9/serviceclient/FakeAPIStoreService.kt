package com.yeditepe.acm31sec2project.week9.serviceclient
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path



interface FakeAPIStoreService {

    @GET("/products")
    suspend fun getAllProduct(): Response<List<Product>>

    @GET("/products/{id}")
    @Headers("isAutenticated:true")
    suspend fun getProductById(@Path("id") id:Int): Product

    @POST("/products")
    suspend fun addProduct(@Body product: Product): Product

    @PUT("/products/{id}")
    suspend fun updateProduct(@Path("id") id:Int, @Body product: Product): Product

    @DELETE("/products/{id}")
    suspend fun deleteProduct(@Path("id") id:Int): Product


}