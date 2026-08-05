package com.example.login.fragment;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.login.R;
import com.example.login.activity.SousuoActivity;
import com.example.login.activity.SousuodianjiActivity;
import com.example.login.adapter.OrderListAdapter;
import com.example.login.db.OrderDbHelper;
import com.example.login.entity.OrderInfo;
import com.example.login.entity.UserInfo;

import java.util.List;

public class OrderFragment extends Fragment {
    private View rootView;
    private RecyclerView recyclerView;
    private OrderListAdapter mOrderListAdapter;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        rootView=inflater.inflate(R.layout.fragment_order, container, false);

        //初始化控件
        recyclerView=rootView.findViewById(R.id.recyclerView);

        return rootView;
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        //初始化mOrderListAdapter
        mOrderListAdapter=new OrderListAdapter();

        //设置OrderListAdapte
        recyclerView.setAdapter(mOrderListAdapter);
        //recyclerView点击事件
        mOrderListAdapter.setOnItemClickListener(new OrderListAdapter.onItemClickListener(){
            @Override
            public void onItemClick(OrderInfo orderInfo,int position){

                new AlertDialog.Builder(getActivity())
                        .setTitle("温馨提示")
                        .setMessage("确定要删除订单嘛")
                        .setNegativeButton("取消", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {

                            }
                        })
                        .setPositiveButton("确定", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                int row = OrderDbHelper.getInstance(getActivity()).delete(orderInfo.getOrder_id() + "");
                                if (row>0){
                                    loadData();
                                    Toast.makeText(getActivity(),"删除成功",Toast.LENGTH_SHORT).show();
                                }else {
                                    Toast.makeText(getActivity(),"删除失败",Toast.LENGTH_SHORT).show();
                                }

                            }
                        })
                        .show();
            }
        });
        //获取数据
        loadData();
        rootView.findViewById(R.id.jiaoyanmachaxun).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent =new Intent(getActivity(), SousuoActivity.class);
                startActivityForResult(intent,1000);
            }
        });
    }

    public void loadData(){
        UserInfo userInfo=UserInfo.getsUserInfo();
        if (null!=userInfo){
            List<OrderInfo> orderInfos = OrderDbHelper.getInstance(getActivity()).queryOrderListData(userInfo.getUsername());
            mOrderListAdapter.setListData(orderInfos);

        }
    }
}