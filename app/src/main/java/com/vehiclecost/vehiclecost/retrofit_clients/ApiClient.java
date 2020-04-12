package com.vehiclecost.vehiclecost.retrofit_clients;

import com.androidnetworking.interceptors.HttpLoggingInterceptor;
import com.vehiclecost.vehiclecost.utilities.ConfigUtility;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    public static final String BASE_URL= ConfigUtility.BASE_URL;
    public static Retrofit retrofit=null;


    public ApiClient() {
        //default constructor
    }


    public static Retrofit getClient(){

        HttpLoggingInterceptor interceptor =new HttpLoggingInterceptor();
        interceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        OkHttpClient  Client=new OkHttpClient.Builder().addInterceptor(interceptor).build();

        retrofit=new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .client(Client)
                .build();

        return retrofit;

    }
}

