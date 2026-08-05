package com.example.login.activity;

import android.Manifest;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.example.login.R;
import com.example.login.db.ImageUriDatabaseHelper;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.List;

public class TianjiaceshiActivity extends AppCompatActivity {
    private static final int PICK_IMAGE_REQUEST = 1;
    private ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tianjiaceshi);
        imageView = findViewById(R.id.selectedImage);
        Button button = findViewById(R.id.buttonSelectImage);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openFileChooser();
            }
        });

        // 从数据库中提取并展示照片
        extractAndDisplayImages();
    }

    private void openFileChooser() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            Uri imageUri = data.getData();
            String imagePath = getRealPathFromURI(imageUri);
            imageView.setImageURI(imageUri);
            Toast.makeText(this, imagePath, Toast.LENGTH_SHORT).show();

            // 将图片转换为二进制数据
            byte[] imageData = getImageData(imageUri);

            // 存储到 SQLite 数据库
            ImageUriDatabaseHelper dbHelper = new ImageUriDatabaseHelper(this);
            SQLiteDatabase db = dbHelper.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put(ImageUriDatabaseHelper.COLUMN_URI, imageUri.toString());
            values.put(ImageUriDatabaseHelper.COLUMN_IMAGE_DATA, imageData);
            db.insert(ImageUriDatabaseHelper.TABLE_NAME, null, values);
            db.close();
        }
    }

    /**
     * 将 Uri 对应的图片转换为二进制数据
     * @param uri 图片的 Uri
     * @return 图片的二进制数据
     */
    private byte[] getImageData(Uri uri) {
        try {
            InputStream inputStream = getContentResolver().openInputStream(uri);
            Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private String getRealPathFromURI(Uri contentUri) {
        String[] proj = {MediaStore.Images.Media.DATA};
        Cursor cursor = getContentResolver().query(contentUri, proj, null, null, null);
        if (cursor != null) {
            int column_index = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA);
            cursor.moveToFirst();
            String result = cursor.getString(column_index);
            cursor.close();
            return result;
        }
        return null;
    }

    /**
     * 从数据库中提取并展示照片
     */
    private void extractAndDisplayImages() {
        ImageUriDatabaseHelper dbHelper = new ImageUriDatabaseHelper(this);
        List<byte[]> imageDataList = dbHelper.getAllImageData();
        if (!imageDataList.isEmpty()) {
            // 取第一个图片数据展示，你可以根据需求修改逻辑
            byte[] imageData = imageDataList.get(0);
            Bitmap bitmap = BitmapFactory.decodeByteArray(imageData, 0, imageData.length);
            imageView.setImageBitmap(bitmap);
        }
    }
}