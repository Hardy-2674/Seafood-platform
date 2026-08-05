package com.example.login.fragment;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import com.example.login.R;
import com.example.login.activity.ProductDetailsActivity;
import com.example.login.activity.SousuodianjiActivity;
import com.example.login.adapter.OrderListAdapter1;
import com.example.login.db.OrderDbHelper;
import com.example.login.entity.OrderInfo;

import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SousuoFragment extends Fragment {

    private EditText sousuokuang;

    private View rootView;
    private OrderListAdapter1 mListAdapter1;
    private RecyclerView recyclerView;
    private LinearLayoutCompat ll_empty;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        rootView = inflater.inflate(R.layout.fragment_sousuo, container, false);
        sousuokuang = rootView.findViewById(R.id.sousuokuang);
        recyclerView = rootView.findViewById(R.id.recyclerView12);
        ll_empty = rootView.findViewById(R.id.ll_empty);
        mListAdapter1 = new OrderListAdapter1();
        recyclerView.setAdapter(mListAdapter1);
        mListAdapter1.setOnItemClickListener(new OrderListAdapter1.onItemClickListener() {
            @Override
            public void onItemClick(int position, OrderInfo orderInfo) {

                Intent intent = new Intent(getActivity(), SousuodianjiActivity.class);
                // 传递实现了 Serializable 接口的对象
                intent.putExtra("orderInfo", orderInfo);
                startActivity(intent);
            }
        });


        return rootView;
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        rootView.findViewById(R.id.sousuodianji).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String jiaoyan = sousuokuang.getText().toString();
                // 先检查输入是否为空
                if (TextUtils.isEmpty(jiaoyan)) {
                    Toast.makeText(getActivity(), "搜索内容不能为空", Toast.LENGTH_SHORT).show();
                } else {
                    try {
                        // 尝试将输入转换为整数
                        int jiaoyan1 = Integer.parseInt(jiaoyan);
                        List<OrderInfo> orderInfoList = OrderDbHelper.getInstance(getActivity()).queryOrderByJiaoyanma(jiaoyan1);
                        if (mListAdapter1 != null) {
                            mListAdapter1.setListData(orderInfoList);
                        }
                        if (orderInfoList.size() == 0) {
                            ll_empty.setVisibility(View.VISIBLE);
                        } else {
                            ll_empty.setVisibility(View.GONE);
                        }
                    } catch (NumberFormatException e) {
                        // 处理非数字输入的情况
                        Toast.makeText(getActivity(), "请输入有效的数字", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

    }
}