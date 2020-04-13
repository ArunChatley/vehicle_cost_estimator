package com.vehiclecost.vehiclecost.retrofit_clients;

import com.vehiclecost.vehiclecost.costestimation.segmentmodel.Brand;
import com.vehiclecost.vehiclecost.costestimation.segmentmodel.Model;
import com.vehiclecost.vehiclecost.costestimation.segmentmodel.Segment;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface ApiInterface {

    @GET("/ts/brands")
    Call<Brand> getBrand();

    @GET("/ts/brand/{brandId}/segments")
    Call<Segment> getSegment(@Path("brandId") long brandId);


    @GET("ts/brand/{brandId}/segment/{segmentId}/models")
    Call<Model> getModel(@Path("brandId") long brandId, @Path("segmentId") long segmentId);
}
