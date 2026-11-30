package com.f1tracker.app.data.api;

import com.f1tracker.app.data.model.Race;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    @GET("api/v1/races")
    Call<List<Race>> getRaces();
}