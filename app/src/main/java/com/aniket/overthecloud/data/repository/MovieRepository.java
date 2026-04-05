package com.aniket.overthecloud.data.repository;

import android.content.Context;
import android.util.Log;

import com.aniket.overthecloud.data.model.MainResponse;
import com.aniket.overthecloud.utils.JsonUtils;
import com.google.gson.Gson;

public class MovieRepository {
    private Context context;

    public MovieRepository(Context context) {
        this.context = context;
    }

    public MainResponse getMoviesData() {
        String jsonString = JsonUtils.loadJSONFromAsset(context);

        if (jsonString != null) {
            Log.d("MovieRepository", "JSON loaded successfully");

            MainResponse response = new Gson().fromJson(jsonString, MainResponse.class);

            Log.d("MovieRepository", "JSON parsed into MainResponse");

            return response;
        }

        Log.e("MovieRepository", "Failed to load JSON from assets");
        return null;
    }
}

//load file , model it to javaobject, return the response.