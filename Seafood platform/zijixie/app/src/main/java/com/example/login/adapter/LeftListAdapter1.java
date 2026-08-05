package com.example.login.adapter;
import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.login.R;

import java.util.ArrayList;
import java.util.List;
public class LeftListAdapter1 extends RecyclerView.Adapter<LeftListAdapter1.MyHolder1>{

    private List<String> dataList = new ArrayList<>();
    private int currentIndex = 0;
    public LeftListAdapter1(List<String> dataList) {
        this.dataList = dataList;
    }


    @NonNull
    @Override
    public MyHolder1 onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.left_list_item, null);
        return new MyHolder1(view);
    }

    @Override
    @SuppressLint("RecyclerView")
    public void onBindViewHolder(@NonNull MyHolder1 holder1, int position) {
        String name = dataList.get(position);
        holder1.tv_name.setText(name);

        //分类的点击事件
        holder1.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (null != mLeftListOnClickItemListener1) {
                    mLeftListOnClickItemListener1.onItemClick(position);
                }
            }
        });
        if (currentIndex == position) {
            holder1.itemView.setBackgroundResource(R.drawable.type_selector_bg);
        } else {
            holder1.itemView.setBackgroundResource(R.drawable.type_selector_normal_bg);
        }
    }

    @Override
    public int getItemCount() {
        return dataList.size();
    }

    static class MyHolder1 extends RecyclerView.ViewHolder {
        TextView tv_name;

        public MyHolder1(@NonNull View itemview) {
            super(itemview);
            tv_name = itemview.findViewById(R.id.name);
        }
    }

    private LeftListOnClickItemListener1 mLeftListOnClickItemListener1;


    public void setmLeftListOnClickItemListener1(LeftListOnClickItemListener1 mLeftListOnClickItemListener1) {
        this.mLeftListOnClickItemListener1 = mLeftListOnClickItemListener1;
    }

    public interface LeftListOnClickItemListener1 {
        void onItemClick(int position);
    }



    public void setCurrentIndex1(int position){
        this.currentIndex=position;
        //这句话不能少
        notifyDataSetChanged();
    }



}
