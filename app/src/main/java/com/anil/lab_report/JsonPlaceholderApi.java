package com.anil.lab_report;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface JsonPlaceholderApi {

    @GET("users")
    Call<List<Post>> getUsers();

    @POST("users")
    Call<Post> createUser(@Body Post post);
}
