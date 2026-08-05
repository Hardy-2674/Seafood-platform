package com.example.login.db;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.login.entity.CeshiInfo;
import com.example.login.entity.CeshiService;
import com.example.login.entity.OrderInfo;
import com.example.login.entity.ProductInfo1;

import android.content.ContentValues;

import android.annotation.SuppressLint;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class CeshiDbHelper extends SQLiteOpenHelper {
    private static CeshiDbHelper sHelper;
    private static final String DB_NAME = "ceshi.db";   //数据库名
    private static final int VERSION = 2;    // 升级数据库版本，因为表结构改变

    //必须实现其中一个构方法
    public CeshiDbHelper(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    //创建单例，供使用调用该类里面的的增删改查的方法
    public synchronized static CeshiDbHelper getInstance(Context context) {
        if (null == sHelper) {
            sHelper = new CeshiDbHelper(context, DB_NAME, null, VERSION);
        }
        return sHelper;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // 创建 ceshi_table 表，将 product_img 类型改为 BLOB
        db.execSQL("create table ceshi_table(ceshi_id integer primary key autoincrement, " +
                "product_leixing ingteger," +
                "product_id integer," +
                "product_img BLOB," +     // 修改为 BLOB 类型
                "product_title text," +
                "product_details text," +
                "product_price1 integer," +
                "product_ph text" +
                ")");
    }

    public int tianjia(int product_leixing, int product_id, byte[] product_img, String product_title, String product_details, int product_price1, String product_ph) {
        // 获取 SQLiteDatabase 实例
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("product_leixing", product_leixing);
        values.put("product_id", product_id);
        values.put("product_img", product_img); // 存储二进制数据
        values.put("product_title", product_title);
        values.put("product_details", product_details);
        values.put("product_price1", product_price1);
        values.put("product_ph", product_ph);

        long insert = db.insert("ceshi_table", null, values);
        return (int) insert;
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            // 删除旧表并重新创建
            sqLiteDatabase.execSQL("DROP TABLE IF EXISTS ceshi_table");
            onCreate(sqLiteDatabase);
        }
    }

    /**
     * 获取当前最大的 product_id
     *
     * @return 包含最大 product_id 的 Cursor
     */
    public Cursor getMaxProductId() {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT MAX(product_id) FROM ceshi_table"; // 替换 your_table_name 为实际表名
        return db.rawQuery(query, null);
    }

    /**
     * 查询 ceshi_table 表中的所有数据
     *
     * @return 包含所有 CeshiInfo 对象的列表
     */
    @SuppressLint("Range")
    public List<CeshiInfo> queryAllData() {
        List<CeshiInfo> ceshiInfoList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM ceshi_table";
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                int ceshiId = cursor.getInt(cursor.getColumnIndex("ceshi_id"));
                int productLeixing = cursor.getInt(cursor.getColumnIndex("product_leixing"));
                int productId = cursor.getInt(cursor.getColumnIndex("product_id"));
                byte[] productImg = cursor.getBlob(cursor.getColumnIndex("product_img"));
                String productTitle = cursor.getString(cursor.getColumnIndex("product_title"));
                String productDetails = cursor.getString(cursor.getColumnIndex("product_details"));
                int productPrice1 = cursor.getInt(cursor.getColumnIndex("product_price1"));
                String productPh = cursor.getString(cursor.getColumnIndex("product_ph"));

                CeshiInfo ceshiInfo = new CeshiInfo(ceshiId, productLeixing, productId, productImg, productTitle, productDetails, productPrice1, productPh);
                //ceshiInfo.setProduct_imgBytes(productImg); // 假设 CeshiInfo 类有这个方法
                ceshiInfoList.add(ceshiInfo);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return ceshiInfoList;
    }

    /**
     * 通过 product_leixing 从 ceshi_table 表中查询数据
     *
     * @param productLeixing 产品类型
     * @return 包含符合条件的 CeshiInfo 对象的列表
     */
    @SuppressLint("Range")
    public List<CeshiInfo> queryDataByProductLeixing(int productLeixing) {
        List<CeshiInfo> ceshiInfoList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String selection = "product_leixing = ?";
        String[] selectionArgs = {String.valueOf(productLeixing)};
        String query = "SELECT * FROM ceshi_table WHERE " + selection;
        Cursor cursor = db.query("ceshi_table", null, selection, selectionArgs, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                int ceshiId = cursor.getInt(cursor.getColumnIndex("ceshi_id"));
                int productId = cursor.getInt(cursor.getColumnIndex("product_id"));
                byte[] productImg = cursor.getBlob(cursor.getColumnIndex("product_img"));
                String productTitle = cursor.getString(cursor.getColumnIndex("product_title"));
                String productDetails = cursor.getString(cursor.getColumnIndex("product_details"));
                int productPrice1 = cursor.getInt(cursor.getColumnIndex("product_price1"));
                String productPh = cursor.getString(cursor.getColumnIndex("product_ph"));

                CeshiInfo ceshiInfo = new CeshiInfo(ceshiId, productLeixing, productId, productImg, productTitle, productDetails, productPrice1, productPh);
                ceshiInfoList.add(ceshiInfo);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return ceshiInfoList;
    }

    /**
     * 查询 ceshi_table 表的数据
     *
     * @return JSON 数组
     */
    public JSONArray getAllDataAsJson() {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] projection = null;
        String selection = null;
        String[] selectionArgs = null;
        String sortOrder = null;

        Cursor cursor = db.query("ceshi_table", projection, selection, selectionArgs, null, null, sortOrder);
        JSONArray jsonArray = new JSONArray();

        try {
            while (cursor.moveToNext()) {
                JSONObject jsonObject = new JSONObject();
                for (int i = 0; i < cursor.getColumnCount(); i++) {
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
            }
        } catch (JSONException e) {
            e.printStackTrace();
        } finally {
            cursor.close();
        }
        return jsonArray;
    }

    public void delete(String ceshiId) {
        SQLiteDatabase db = getWritableDatabase();
        String whereClause = "ceshi_id = ?";
        String[] whereArgs = {ceshiId};
        db.delete("ceshi_table", whereClause, whereArgs);
        db.close();
    }

    /**
     * 根据商品信息删除商品数据
     *
     * @param ceshiInfo 商品信息对象
     */
    public void deleteProduct(CeshiInfo ceshiInfo) {
        SQLiteDatabase db = getWritableDatabase();
        String whereClause = "product_id = ?"; // 假设 CeshiInfo 有 product_id 字段作为唯一标识
        String[] whereArgs = {String.valueOf(ceshiInfo.getProduct_id())}; // 请根据实际情况修改获取商品 ID 的方法
        db.delete("ceshi_table", whereClause, whereArgs); // 请将 your_table_name 替换为实际表名
        //db.close();
    }
}
