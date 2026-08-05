package com.example.login.adapter;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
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

import java.util.ArrayList;
import java.util.List;

public class RightListAdapter extends RecyclerView.Adapter<RightListAdapter.MyHolder> {
    private List<CeshiInfo> mPrductInfos = new ArrayList<>();

    public void setListData(List<CeshiInfo> list) {
        this.mPrductInfos = list;

//一定要刷新
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MyHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {


        //加载布局
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.right_list_item, null);
        return new MyHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyHolder holder, int position) {
//绑定数据
        CeshiInfo ceshiInfo = mPrductInfos.get(position);
        byte[] productImg = ceshiInfo.getProduct_img();
        if (productImg != null) {
            Bitmap bitmap = BitmapFactory.decodeByteArray(productImg, 0, productImg.length);
            holder.product_img.setImageBitmap(bitmap);
        }
        holder.product_title.setText(ceshiInfo.getProduct_title());
        holder.product_details.setText(ceshiInfo.getProduct_details());
        //这里一定注意只能string
        holder.product_price.setText(ceshiInfo.getProduct_price1()+"");

        //点击事件
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(null!=mOnItemClickListener){
                    mOnItemClickListener.onItemClick(position,ceshiInfo);
                }
            }
        });

    }

    @Override
    public int getItemCount() {
        return mPrductInfos.size();
    }

    static class MyHolder extends RecyclerView.ViewHolder {
        ImageView product_img;
        TextView product_title;
        TextView product_details;
        TextView product_price;

        public MyHolder(@NonNull View itemView) {
            super(itemView);
            product_img = itemView.findViewById(R.id.product_img);
            product_title = itemView.findViewById(R.id.product_title);
            product_details = itemView.findViewById(R.id.product_details);
            product_price = itemView.findViewById(R.id.product_price);
        }
    }


    private onItemClickListener mOnItemClickListener;


    public void setOnItemClickListener(onItemClickListener OnItemClickListener) {
        this.mOnItemClickListener = OnItemClickListener;
    }

    public interface onItemClickListener{
        void onItemClick(int position,CeshiInfo ceshiInfo);

    }

}
