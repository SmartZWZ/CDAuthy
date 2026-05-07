package com.example.cdauthy;

import androidx.room.TypeConverter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

public class Converters {
    @TypeConverter
    public static long[] fromString(String value) {
        Type listType = new TypeToken<long[]>() {}.getType();
        return new Gson().fromJson(value, listType);
    }

    @TypeConverter
    public static String fromLongArray(long[] list) {
        Gson gson = new Gson();
        return gson.toJson(list);
    }
}
