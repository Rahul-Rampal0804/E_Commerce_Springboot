package org.example.ecommercespring.gateway.api;

import org.example.ecommercespring.gateway.model.FakeStoreProduct;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

import java.io.IOException;
import java.util.List;

public interface FakeStoreProductApi {

    @GET("products")
    Call<List<FakeStoreProduct>> getAllProducts() throws IOException;

    @GET("products/{id}")
    Call<FakeStoreProduct> getProductById(@Path("id") Long id) throws IOException;
}


