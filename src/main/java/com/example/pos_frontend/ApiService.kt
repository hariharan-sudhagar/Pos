package com.example.pos_frontend
import com.example.pos_frontend.Product
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST


interface PosApi {
    @GET("products")
    fun getProducts(): Call<ApiListResponse<List<Product>>>

    @POST("orders")
    fun createOrder(@Body body: OrderRequest): Call<OrderResponse>

}

object ApiClient {
    private const val BASE_URL = "http://10.0.2.2:8000/api/"
    val api: PosApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PosApi::class.java)
    }
}
