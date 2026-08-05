package com.example.login.adapter;


import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.login.R;
import com.example.login.entity.CeshiInfo;
import com.example.login.entity.ProductInfo;
import com.example.login.entity.ProductInfo1;

import java.sql.Blob;
import java.util.ArrayList;
import java.util.List;

public class TianjiaCeshiAdapter extends RecyclerView.Adapter<TianjiaCeshiAdapter.MyHolder> {
 List<CeshiInfo> mCeshiInforList=new ArrayList<>();
 public void setListData1(List<CeshiInfo>list){
     this.mCeshiInforList=list;
     //一定要刷新
     notifyDataSetChanged();
 }

    public void setCeshiInforList(List<CeshiInfo> mCeshiInforList) {
        this.mCeshiInforList = mCeshiInforList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MyHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.note_list_item, parent, false);
        return new MyHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyHolder holder, int position) {
        CeshiInfo ceshiInfo = mCeshiInforList.get(position);
        holder.product_title.setText(ceshiInfo.getProduct_title());
        // 处理图片数据
        byte[] productImg = ceshiInfo.getProduct_img();
        if (productImg != null) {
            Bitmap bitmap = BitmapFactory.decodeByteArray(productImg, 0, productImg.length);
            holder.product_img.setImageBitmap(bitmap);
        }
        // 设置其他数据
       // holder.product_title.setText(ceshiInfo.getProduct_title());
        holder.product_details.setText(ceshiInfo.getProduct_details());
        // 这里一定注意只能 string
        holder.product_price.setText(ceshiInfo.getProduct_price1() + "");

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (null!=mOnItemClickListener){
                    mOnItemClickListener.onItemClick(position,ceshiInfo);
                }
            }
        });

    }

    @Override
    public int getItemCount() {
        return mCeshiInforList.size();
    }

    static class MyHolder extends RecyclerView.ViewHolder{
        ImageView product_img;
        TextView product_title;
        TextView product_details;
        TextView product_price;
    public MyHolder(@NonNull View itemView){
        super(itemView);
        product_img = itemView.findViewById(R.id.product_img);
        product_title = itemView.findViewById(R.id.product_title);
        product_details = itemView.findViewById(R.id.product_details);
        product_price = itemView.findViewById(R.id.product_price);


    }

}


    private TianjiaCeshiAdapter.onItemClickListener mOnItemClickListener;

    public void setmOnItemClickListener(onItemClickListener mOnItemClickListener) {
        this.mOnItemClickListener = mOnItemClickListener;
    }

    public interface onItemClickListener{
        void onItemClick(int position,CeshiInfo ceshiInfo);

    }

}
