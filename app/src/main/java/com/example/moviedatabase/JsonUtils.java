package com.example.moviedatabase;

import android.content.Context;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class JsonUtils {

    public static List<Movie> loadMoviesFromJson(Context context) throws Exception {
        List<Movie> movieList = new ArrayList<>();
        String jsonString = "";

        try {
            InputStream is = context.getAssets().open("movies.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            jsonString = new String(buffer, "UTF-8");
        } catch (IOException e) {
            handleJsonException(e);
            throw new Exception("Error: movies.json file not found.");
        }

        try {
            JSONArray jsonArray = new JSONArray(jsonString);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);

                String title = obj.optString("title", null);
                if (title != null && title.equals("null")) title = null; // catch explicit string "null" if it occurs

                Integer year = 0;
                if (obj.has("year") && !obj.isNull("year")) {
                    try {
                        // Extract as double first to catch floats like 1972.5, then cast to int
                        year = (int) obj.getDouble("year");
                    } catch (JSONException e) {
                        // Fails if it's text like "nineteen-ninety-four", year remains 0
                        Log.e("JsonUtils", "Failed to parse year for: " + title);
                    }
                }

                String genre = obj.optString("genre", null);

                // Map the "poster" key from the JSON to the posterResource string
                String poster = obj.optString("poster", null);

                movieList.add(new Movie(title, year, genre, poster));
            }
        } catch (JSONException e) {
            handleJsonException(e);
            throw new Exception("Error: Invalid JSON format or parsing error.");
        }

        return movieList;
    }

    private static void handleJsonException(Exception e) {
        Log.e("JsonUtils", "JSON Processing Error: " + e.getMessage());
    }
}