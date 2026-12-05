package com.mohammed.usersroomapp;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import androidx.room.TypeConverter;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.Date;
public class Converter {


    @TypeConverter
    public static byte[] getBitmapAsByteArray(Bitmap bitmap){
        if (bitmap == null) return null;
        ByteArrayOutputStream outputStream =new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 70, outputStream);
        return outputStream.toByteArray();
    }
    @TypeConverter
    public static Bitmap getByteArrayAsBitmap(byte[]bytes){
        if (bytes == null || bytes.length == 0) return null;
        return BitmapFactory.decodeByteArray(bytes,0,bytes.length);
    }
}



