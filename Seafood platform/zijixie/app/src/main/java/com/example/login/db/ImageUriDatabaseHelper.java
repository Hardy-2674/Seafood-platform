package com.example.login.db;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;

public class ImageUriDatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "image_uri_db";
    private static final int DATABASE_VERSION = 1;
    public static final String TABLE_NAME = "image_uris";
    public static final String COLUMN_ID = "_id";
    public static final String COLUMN_URI = "image_uri";
    public static final String COLUMN_IMAGE_DATA = "image_data";

    private static final String CREATE_TABLE = "CREATE TABLE " + TABLE_NAME + " (" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_URI + " TEXT, " +
            COLUMN_IMAGE_DATA + " BLOB);";

    public ImageUriDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    /**
     * 查询所有存储的二进制照片数据
     * @return 存储二进制照片数据的列表
     */
    public List<byte[]> getAllImageData() {
        List<byte[]> imageDataList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String[] projection = {COLUMN_IMAGE_DATA};
        Cursor cursor = db.query(TABLE_NAME, projection, null, null, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                byte[] imageData = cursor.getBlob(cursor.getColumnIndexOrThrow(COLUMN_IMAGE_DATA));
                imageDataList.add(imageData);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return imageDataList;
    }
}