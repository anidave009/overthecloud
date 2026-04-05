package com.aniket.overthecloud.utils;

import android.content.Context;
import android.util.Log;

import java.io.IOException;
import java.io.InputStream;

public class JsonUtils {

    public static String loadJSONFromAsset(Context context) {

        String json = null;

        try {
            InputStream is = context.getAssets().open("thunder_cats.json");
            int size = is.available();

            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();

            json = new String(buffer, "UTF-8");

        } catch (IOException ex) {
            Log.d("JsonUtils","Error in parsing json file");
            ex.printStackTrace();
            return null;
        }

        return json;
    }
}
//open file, check data size , create a buffer , convert to string , pass the string.

