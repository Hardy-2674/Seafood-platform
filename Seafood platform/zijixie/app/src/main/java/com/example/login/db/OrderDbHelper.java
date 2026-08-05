package com.example.login.db;
import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;
import com.example.login.entity.CarInfo;
import com.example.login.entity.OrderInfo;

import android.content.ContentValues;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;

public class OrderDbHelper extends SQLiteOpenHelper {
    private static OrderDbHelper sHelper;
    private static final String DB_NAME = "order.db";   //数据库名
    private static final int VERSION = 1;    //版本号

    //必须实现其中一个构方法
    public OrderDbHelper(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }
    //创建单例，供使用调用该类里面的的增删改查的方法
    public synchronized static OrderDbHelper getInstance(Context context) {
        if (null == sHelper) {
            sHelper = new OrderDbHelper(context, DB_NAME, null, VERSION);
        }
        return sHelper;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        //创建orderdb_table表
        db.execSQL("create table order_table(order_id integer primary key autoincrement, " +
                "username text," +       //用户名
                "product_img Blob," +     //
                "product_title text," +     //
                "product_price integer," +     //
                "product_count integer," +     //
                "product_ph text,"+
                "jiaoyanma integer,"+
                "product_details text,"+
                "address text," +
                "mobile text" +
                ")");
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {

    }

    /**
     * 生成唯一的 6 位校验码
     * @param db 数据库实例
     * @return 唯一的 6 位校验码
     */
    @SuppressLint("Range")
    private int generateUniqueVerificationCode(SQLiteDatabase db) {
        Random random = new Random();
        HashSet<Integer> existingCodes = new HashSet<>();

        // 查询已有的校验码
        Cursor cursor = db.rawQuery("SELECT jiaoyanma FROM order_table", null);
        while (cursor.moveToNext()) {
            existingCodes.add(cursor.getInt(cursor.getColumnIndex("jiaoyanma")));
        }
        cursor.close();

        int code;
        do {
            code = 100000 + random.nextInt(900000); // 生成 100000 到 999999 之间的随机数
        } while (existingCodes.contains(code));

        return code;
    }

    //批量插入数据
    public void insertByAll(List<CarInfo> list, String address, String mobile) {
        //获取数据库实例
        SQLiteDatabase db = getWritableDatabase();
        //开始事务
        db.beginTransaction();
        try {
            for (int i = 0; i < list.size(); i++) {
                ContentValues values = new ContentValues();
                values.put("username", list.get(i).getUsername());
                values.put("product_img", list.get(i).getProduct_img());
                values.put("product_title", list.get(i).getProduct_title());
                values.put("product_price", list.get(i).getProduct_price());
                values.put("product_count", list.get(i).getProduct_count());
                values.put("product_ph", list.get(i).getProduct_ph());
                // 生成唯一的校验码
                int verificationCode = generateUniqueVerificationCode(db);
                values.put("jiaoyanma", verificationCode);
                values.put("product_details", list.get(i).getProduct_details());
                values.put("address", address);
                values.put("mobile", mobile);
                db.insert("order_table", null, values);
            }
            //标记事物成功
            db.setTransactionSuccessful();
        } finally {
            //结束事务
            db.endTransaction();
        }

        //关闭数据库
//        db.close();
    }

    /**
     * 查询订单数据
     */
    @SuppressLint("Range")
    public List<OrderInfo> queryOrderListData(String username) {
        //获取SQLiteDatabase实例
        SQLiteDatabase db = getReadableDatabase();
        List<OrderInfo> list = new ArrayList<>();
        String sql = "select order_id,username,product_img,product_title,product_price,product_count,address,mobile,product_ph,jiaoyanma,product_details  from order_table where username=?";
        String[] selectionArgs = {username};
        Cursor cursor = db.rawQuery(sql, selectionArgs);
        while (cursor.moveToNext()) {
            int order_id = cursor.getInt(cursor.getColumnIndex("order_id"));
            String userName = cursor.getString(cursor.getColumnIndex("username"));
            byte[] product_img = cursor.getBlob(cursor.getColumnIndex("product_img"));
            String product_title = cursor.getString(cursor.getColumnIndex("product_title"));
            int product_price = cursor.getInt(cursor.getColumnIndex("product_price"));
            int product_count = cursor.getInt(cursor.getColumnIndex("product_count"));
            String product_ph = cursor.getString(cursor.getColumnIndex("product_ph"));
            int jiaoyanma = cursor.getInt(cursor.getColumnIndex("jiaoyanma"));
            String address = cursor.getString(cursor.getColumnIndex("address"));
            String mobile = cursor.getString(cursor.getColumnIndex("mobile"));
            String product_details = cursor.getString(cursor.getColumnIndex("product_details"));
            list.add(new OrderInfo(order_id, userName, product_img, product_title,product_price,product_count,address,mobile,product_ph,jiaoyanma,product_details));
        }
        cursor.close();
        //db.close();
        return list;
    }

    /**
     * 删除订单
     */
    public int delete(String order_id) {
        //获取SQLiteDatabase实例
        SQLiteDatabase db = getWritableDatabase();
        // 执行SQL
        int delete = db.delete("order_table", " order_id=?", new String[]{order_id});
        // 关闭数据库连接
        //db.close();
        return delete;
    }

    /**
     * 通过校验码 jiaoyanma 从 order_table 表中查询对应的订单数据
     * @param jiaoyanma 校验码
     * @return 符合条件的订单信息列表
     */
    @SuppressLint("Range")
    public List<OrderInfo> queryOrderByJiaoyanma(int jiaoyanma) {
        // 获取 SQLiteDatabase 实例
        SQLiteDatabase db = getReadableDatabase();
        List<OrderInfo> list = new ArrayList<>();
        // 定义查询 SQL 语句
        String sql = "select order_id,username,product_img,product_title,product_price,product_count,address,mobile,product_ph,jiaoyanma,product_details  from order_table where jiaoyanma=?";
        String[] selectionArgs = {String.valueOf(jiaoyanma)};
        // 执行查询
        Cursor cursor = db.rawQuery(sql, selectionArgs);
        while (cursor.moveToNext()) {
            int order_id = cursor.getInt(cursor.getColumnIndex("order_id"));
            String userName = cursor.getString(cursor.getColumnIndex("username"));
            byte[] product_img = cursor.getBlob(cursor.getColumnIndex("product_img"));
            String product_title = cursor.getString(cursor.getColumnIndex("product_title"));
            int product_price = cursor.getInt(cursor.getColumnIndex("product_price"));
            int product_count = cursor.getInt(cursor.getColumnIndex("product_count"));
            String product_ph = cursor.getString(cursor.getColumnIndex("product_ph"));
            int jiaoyanmaResult = cursor.getInt(cursor.getColumnIndex("jiaoyanma"));
            String address = cursor.getString(cursor.getColumnIndex("address"));
            String mobile = cursor.getString(cursor.getColumnIndex("mobile"));
            String product_details = cursor.getString(cursor.getColumnIndex("product_details"));
            list.add(new OrderInfo(order_id, userName, product_img, product_title,product_price,product_count,address,mobile,product_ph,jiaoyanmaResult,product_details));
        }
        // 关闭游标
        cursor.close();
        return list;
    }
}
