package com.example.to_do_list;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {

    @GET("todos?limit=150")
    Call<TodoResponse> getTodos();
}