package com.example.labguy;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public class ApiService {
    @GET("posts") //
    Call<List<TextNote>> getTextNote();
}
