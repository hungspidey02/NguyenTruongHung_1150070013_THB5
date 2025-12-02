package com.example.nguyentruonghung_1150070013_th5;

import com.example.nguyentruonghung_1150070013_th5.model.ApiResponse;
import com.example.nguyentruonghung_1150070013_th5.model.UserDto;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface AuthApi {

    @POST("api/register")
    Call<ApiResponse> register(@Body UserDto body);

    @POST("api/login")
    Call<ApiResponse> login(@Body UserDto body);
}
