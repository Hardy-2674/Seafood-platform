package com.example.login.fragment;

import android.os.Bundle;
import android.content.Intent;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;


import com.example.login.R;
import com.example.login.activity.ProductDetailsActivity;
import com.example.login.activity.ShangjiaXiangqingActivity;
import com.example.login.activity.TianjiaActivity;
import com.example.login.adapter.LeftListAdapter;
import com.example.login.adapter.LeftListAdapter1;
import com.example.login.adapter.RightListAdapter;
import com.example.login.adapter.TianjiaCeshiAdapter;
import com.example.login.db.CeshiDbHelper;
import com.example.login.entity.CeshiInfo;
import com.example.login.entity.CeshiService;
import com.example.login.entity.DataService;
import com.example.login.entity.ProductInfo;

import java.util.ArrayList;
import java.util.List;


public class ShangjiaHomeFragment extends Fragment {

    private View rootView1;
    private RecyclerView leftRecyclerView1;
    private RecyclerView recyclerView;
    private LeftListAdapter1 mLeftListAdapter1;
    private RecyclerView CeshiRecyclerView;
    private TianjiaCeshiAdapter mRistAdapter;
    private List<String> leftDataList1 = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView1 = inflater.inflate(R.layout.fragment_ceshi, container, false);

        //初始化控件
        interViews();

        //初始化适配器
        mRistAdapter=new TianjiaCeshiAdapter();

        //设置适配器
        recyclerView.setAdapter(mRistAdapter);
        //receycierView
        mRistAdapter.setmOnItemClickListener(new TianjiaCeshiAdapter.onItemClickListener() {
            @Override
            public void onItemClick(int position, CeshiInfo ceshiInfo) {
                Intent intent =new Intent(getActivity(), ShangjiaXiangqingActivity.class);
                //intent 传递对象的时候，实体类一定要实现serislizable
                intent.putExtra("ceshiInfo",ceshiInfo);
                startActivityForResult(intent,1000);
            }
        });

        //设置点击事件
        setListener();




        //加载数据
        initDate();





        return rootView1;
    }

    private void initDate() {

        int position=0;
        if (position==0){
            List<CeshiInfo> ceshiInfos = CeshiDbHelper.getInstance(getActivity()).queryDataByProductLeixing(position);
            if (mRistAdapter!=null){
                mRistAdapter.setCeshiInforList(ceshiInfos);
            }
        }
    }

    private void setListener() {
        leftDataList1.add("鱼类");
        leftDataList1.add("虾类");
        leftDataList1.add("海参");
        leftDataList1.add("扇贝");
        leftDataList1.add("生蚝");
        leftDataList1.add("海螺");
        leftDataList1.add("套餐");
        mLeftListAdapter1 = new LeftListAdapter1(leftDataList1);
        leftRecyclerView1.setAdapter(mLeftListAdapter1);




        //左侧按键点击事件
        mLeftListAdapter1.setmLeftListOnClickItemListener1(new LeftListAdapter1.LeftListOnClickItemListener1() {
            @Override
            public void onItemClick(int position) {

                mLeftListAdapter1.setCurrentIndex1(position);
                if (position==0){
                    List<CeshiInfo> ceshiInfos = CeshiDbHelper.getInstance(getActivity()).queryDataByProductLeixing(position);
                    if (mRistAdapter!=null){
                        mRistAdapter.setCeshiInforList(ceshiInfos);
                    }
                }else if (position==1){
                    List<CeshiInfo> ceshiInfos = CeshiDbHelper.getInstance(getActivity()).queryDataByProductLeixing(position);
                    if (mRistAdapter!=null){
                        mRistAdapter.setCeshiInforList(ceshiInfos);
                    }
                }else if (position==2){
                    List<CeshiInfo> ceshiInfos = CeshiDbHelper.getInstance(getActivity()).queryDataByProductLeixing(position);
                    if (mRistAdapter!=null){
                        mRistAdapter.setCeshiInforList(ceshiInfos);
                    }
                } else if (position==3){
                    List<CeshiInfo> ceshiInfos = CeshiDbHelper.getInstance(getActivity()).queryDataByProductLeixing(position);
                    if (mRistAdapter!=null){
                        mRistAdapter.setCeshiInforList(ceshiInfos);
                    }
                }else if (position==4){
                    List<CeshiInfo> ceshiInfos = CeshiDbHelper.getInstance(getActivity()).queryDataByProductLeixing(position);
                    if (mRistAdapter!=null){
                        mRistAdapter.setCeshiInforList(ceshiInfos);
                    }
                }else if (position==5){
                    List<CeshiInfo> ceshiInfos = CeshiDbHelper.getInstance(getActivity()).queryDataByProductLeixing(position);
                    if (mRistAdapter!=null){
                        mRistAdapter.setCeshiInforList(ceshiInfos);
                    }
                }else if (position==6){
                    List<CeshiInfo> ceshiInfos = CeshiDbHelper.getInstance(getActivity()).queryDataByProductLeixing(position);
                    if (mRistAdapter!=null){
                        mRistAdapter.setCeshiInforList(ceshiInfos);
                    }
                }

            }
        });


//添加
        rootView1.findViewById(R.id.tianjiaanjian).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //跳转至添加页面
                //startActivity(new Intent(getActivity(), TianjiaActivity.class));
                Intent intent =new Intent(getActivity(),TianjiaActivity.class);

                startActivityForResult(intent,1000);
            }
        });

    }

    private void interViews() {
        recyclerView = rootView1.findViewById(R.id.recyclerView1);
        leftRecyclerView1 = rootView1.findViewById(R.id.leftRecyclerView1);

    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(resultCode==1000){

            initDate();
        }
    }
}







