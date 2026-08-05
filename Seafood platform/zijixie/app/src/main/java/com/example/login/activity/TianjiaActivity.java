package com.example.login.activity;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.login.R;
import com.example.login.base.BaseActivity;
import com.example.login.db.CeshiDbHelper;
import com.example.login.db.ImageUriDatabaseHelper;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.Socket;

public class TianjiaActivity extends BaseActivity {
    private EditText shangpinjiage;
    private EditText shangpinxiangqing;
    private EditText shangpinminghceng;
    private int leixing = 0;
    private int productid = 1001;
    private CheckBox[][] checkBoxes = new CheckBox[1][7];
    private static final int PICK_IMAGE_REQUEST = 1;
    private ImageView selectedImage;
    // 添加 phceshishuzhi 变量
    public double phceshishuzhi;

    @Override
    protected int getLayoutResId() {
        return R.layout.activity_tianjia;
    }

    @Override
    protected void initViews() {
        shangpinjiage = findViewById(R.id.shangpinjiage);
        shangpinxiangqing = findViewById(R.id.shangpinxiangqing);
        shangpinminghceng = findViewById(R.id.shangpinminghceng);
        selectedImage = findViewById(R.id.selectedImage);
        checkBoxes[0][0] = findViewById(R.id.fishi);
        checkBoxes[0][1] = findViewById(R.id.xia);
        checkBoxes[0][2] = findViewById(R.id.haishen);
        checkBoxes[0][3] = findViewById(R.id.shanbei);
        checkBoxes[0][4] = findViewById(R.id.shenghao);
        checkBoxes[0][5] = findViewById(R.id.hailuo);
        checkBoxes[0][6] = findViewById(R.id.taocan);
    }

    @Override
    protected void setListener() {
        // 返回
        findViewById(R.id.toolbartianjia).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        // 添加图片
        findViewById(R.id.buttonSelectImage).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openFileChooser();
            }
        });

        findViewById(R.id.shangjiashangpin).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                for (int i = 0; i < 1; i++) {
                    for (int j = 0; j < 7; j++) {
                        if (checkBoxes[i][j].isChecked()) {
                            leixing = j;
                        }
                    }
                }
                Integer productleixing = leixing;
                String xiangqing = shangpinxiangqing.getText().toString();
                String jiage1 = shangpinjiage.getText().toString();
                int jiage = 0;
                try {
                    jiage = Integer.parseInt(jiage1);
                } catch (NumberFormatException e) {
                    Toast.makeText(TianjiaActivity.this, "价格输入格式错误", Toast.LENGTH_SHORT).show();
                    return;
                }
                String mingcheng = shangpinminghceng.getText().toString();
                if (TextUtils.isEmpty(xiangqing) || TextUtils.isEmpty(jiage1) || TextUtils.isEmpty(mingcheng)) {
                    Toast.makeText(TianjiaActivity.this, "请完善信息", Toast.LENGTH_SHORT).show();
                } else {
                    Uri imageUri = getSelectedImageUri();
                    if (imageUri == null) {
                        Toast.makeText(TianjiaActivity.this, "请选择图片", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    // 发送请求并获取 PH 值
                    new RequestPhValueTask().execute();
                }
            }
        });
    }

    private void openFileChooser() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    private Uri selectedImageUri;

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            selectedImageUri = data.getData();
            selectedImage.setImageURI(selectedImageUri);
            String imagePath = getRealPathFromURI(selectedImageUri);
            Toast.makeText(this, imagePath, Toast.LENGTH_SHORT).show();
        }
    }

    private Uri getSelectedImageUri() {
        return selectedImageUri;
    }

    private byte[] getBytesFromUri(Uri uri) throws IOException {
        InputStream inputStream = getContentResolver().openInputStream(uri);
        ByteArrayOutputStream byteBuffer = new ByteArrayOutputStream();
        int bufferSize = 1024;
        byte[] buffer = new byte[bufferSize];

        int len;
        while ((len = inputStream.read(buffer)) != -1) {
            byteBuffer.write(buffer, 0, len);
        }
        if (inputStream != null) {
            inputStream.close();
        }
        return byteBuffer.toByteArray();
    }

    @Override
    protected void initData() {
        productid = getMaxProductId() + 1;
        if (productid < 1001) {
            productid = 1001;
        }
    }

    /**
     * 从数据库获取当前最大的 product_id
     * @return 当前最大的 product_id，如果没有数据则返回 1000
     */
    private int getMaxProductId() {
        int maxId = 1000;
        Cursor cursor = CeshiDbHelper.getInstance(this).getMaxProductId();
        if (cursor != null && cursor.moveToFirst()) {
            maxId = cursor.getInt(0);
            cursor.close();
        }
        return maxId;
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
     * 发送请求并获取 PH 值的异步任务
     */
    private class RequestPhValueTask extends AsyncTask<Void, Void, Double> {

        @Override
        protected Double doInBackground(Void... voids) {
            try (Socket socket = new Socket("192.168.188.38", 8800);
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                // 发送请求
                out.println("qingqiu");
                // 接收 PH 值
                String phValueStr = in.readLine();
                return Double.parseDouble(phValueStr);
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override
        protected void onPostExecute(Double phValue) {
            if (phValue != null) {
                // 将接收到的值赋给 phceshishuzhi
                phceshishuzhi = phValue;
                // 继续执行商品上架逻辑
                try {
                    Uri imageUri = getSelectedImageUri();
                    byte[] imageBytes = getBytesFromUri(imageUri);
                    int row = CeshiDbHelper.getInstance(TianjiaActivity.this).tianjia(leixing, productid, imageBytes, shangpinminghceng.getText().toString(), shangpinxiangqing.getText().toString(), Integer.parseInt(shangpinjiage.getText().toString()), "PH" + phceshishuzhi);
                    if (row > 0) {
                        productid++;
                        Toast.makeText(TianjiaActivity.this, "创建成功~~~~", Toast.LENGTH_SHORT).show();
                        setResult(1000);

                        // 将 ceshi_table 打包成 JSON 并发送
                        new SendJsonTask().execute();
                    } else {
                        Toast.makeText(TianjiaActivity.this, "创建失败~~~~", Toast.LENGTH_SHORT).show();
                    }
                } catch (IOException e) {
                    Toast.makeText(TianjiaActivity.this, "图片处理出错", Toast.LENGTH_SHORT).show();
                    e.printStackTrace();
                }
                finish();
            }
        }
    }

    private class SendJsonTask extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... voids) {
            try (Socket socket = new Socket("192.168.188.38", 8800);
                 PrintWriter out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

                // 获取 ceshi_table 数据并转换为 JSON
                JSONArray jsonArray = convertTableToJson();
                out.println(jsonArray.toString());

                // 可以在这里处理服务器的响应
                String response = in.readLine();
                if (response != null) {
                    // 处理响应
                    Log.d("ServerResponse", response);
                }
            } catch (IOException | JSONException e) {
                e.printStackTrace();
            }
            return null;
        }

        private JSONArray convertTableToJson() throws JSONException {
            JSONArray jsonArray = new JSONArray();
            CeshiDbHelper dbHelper = CeshiDbHelper.getInstance(TianjiaActivity.this);
            SQLiteDatabase db = dbHelper.getReadableDatabase();
            Cursor cursor = db.query("ceshi_table", null, null, null, null, null, null);

            if (cursor.moveToFirst()) {
                do {
                    JSONObject jsonObject = new JSONObject();
                    int columnCount = cursor.getColumnCount();
                    for (int i = 0; i < columnCount; i++) {
                        String columnName = cursor.getColumnName(i);
                        switch (cursor.getType(i)) {
                            case Cursor.FIELD_TYPE_NULL:
                                jsonObject.put(columnName, JSONObject.NULL);
                                break;
                            case Cursor.FIELD_TYPE_INTEGER:
                                jsonObject.put(columnName, cursor.getLong(i));
                                break;
                            case Cursor.FIELD_TYPE_FLOAT:
                                jsonObject.put(columnName, cursor.getDouble(i));
                                break;
                            case Cursor.FIELD_TYPE_STRING:
                                jsonObject.put(columnName, cursor.getString(i));
                                break;
                            case Cursor.FIELD_TYPE_BLOB:
                                jsonObject.put(columnName, cursor.getBlob(i));
                                break;
                        }
                    }
                    jsonArray.put(jsonObject);
                } while (cursor.moveToNext());
            }
            cursor.close();
            db.close();
            return jsonArray;
        }
    }
}