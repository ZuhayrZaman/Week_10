package com.oop.week_10;

import android.content.Context;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class JsonUtils {
    private static final String TAG = "JsonUtils";

    public static List<Movie> loadMoviesFromJson(Context context) {
        List<Movie> movies = new ArrayList<>();
        try {
            InputStream is = context.getResources().openRawResource(R.raw.movies);
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) sb.append(line);

            JSONArray jsonArray = new JSONArray(sb.toString());
            for (int i = 0; i < jsonArray.length(); i++) {
                try {
                    JSONObject obj = jsonArray.getJSONObject(i);
                    String title = obj.optString("title", null);
                    String genre = obj.optString("genre", null);
                    String poster = obj.optString("poster", null);

                    Integer year = null;
                    if (!obj.isNull("year")) {
                        double rawYear = obj.optDouble("year", -1);
                        if (rawYear != -1) year = (int) rawYear;
                    }

                    movies.add(new Movie(title, year, genre, poster));
                } catch (JSONException e) {
                    Log.e(TAG, "Skipping invalid object at index " + i);
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Critical error loading JSON", e);
        }
        return movies;
    }
}