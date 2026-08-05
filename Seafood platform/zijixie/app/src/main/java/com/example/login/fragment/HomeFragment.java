package com.example.login.fragment;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.login.activity.ProductDetailsActivity;
import com.example.login.R;
import com.example.login.adapter.LeftListAdapter;
import com.example.login.adapter.RightListAdapter;
import com.example.login.db.CeshiDbHelper;
import com.example.login.entity.CeshiInfo;
import com.example.login.entity.DataService;
import com.example.login.entity.ProductInfo;

import java.util.ArrayList;
import java.util.List;


public class HomeFragment extends Fragment {

    private View rootView;
    private RecyclerView leftRecyclerView;
    private RecyclerView rightRecyclerView;
    private LeftListAdapter mLeftListAdapter;
    private RightListAdapter mRightListAdapter;

    private List<String> leftDataList = new ArrayList<>();


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        rootView = inflater.inflate(R.layout.fragment_home, container, false);
        //初始化控件
        leftRecyclerView = rootView.findViewById(R.id.leftRecyclerView);
        rightRecyclerView = rootView.findViewById(R.id.rightRecyclerView);
        return rootView;
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        leftDataList.add("鱼类");
        leftDataList.add("虾类");
        leftDataList.add("海参");
        leftDataList.add("扇贝");
        leftDataList.add("生蚝");
        leftDataList.add("海螺");
        leftDataList.add("套餐");

        mLeftListAdapter = new LeftListAdapter(leftDataList);
        leftRecyclerView.setAdapter(mLeftListAdapter);
        mRightListAdapter = new RightListAdapter();
        rightRecyclerView.setAdapter(mRightListAdapter);
        //默认加在视频数据
        int position=0;
        if (position==0){
            List<CeshiInfo> ceshiInfos = CeshiDbHelper.getInstance(getActivity()).queryDataByProductLeixing(position);
            if (mRightListAdapter!=null){
                mRightListAdapter.setListData(ceshiInfos);
            }
        }
//点击事件
        mRightListAdapter.setOnItemClickListener(new RightListAdapter.onItemClickListener() {
                                                     @Override
                                                     public void onItemClick(int position, CeshiInfo ceshiInfo) {
                                                         Intent intent = new Intent(getActivity(), ProductDetailsActivity.class);
                                                         //intent 传递对象的时候，实体类一定要实现serislizable
                                                         intent.putExtra("ceshiInfo", ceshiInfo);
                                                         startActivity(intent);
                                                     }
                                                 });

                //recyclerView点击事件
                mLeftListAdapter.setmLeftListOnClickItemListener(new LeftListAdapter.LeftListOnClickItemListener() {
                    @Override
                    public void onItemClick(int position) {

                        mLeftListAdapter.setCurrentIndex(position);
                        //点击左侧分类切换对应列表数据
                        if (position==0){
                            List<CeshiInfo> ceshiInfos = CeshiDbHelper.getInstance(getActivity()).queryDataByProductLeixing(position);
                            if (mRightListAdapter!=null){
                                mRightListAdapter.setListData(ceshiInfos);
                            }
                        }else if (position==1){
                            List<CeshiInfo> ceshiInfos = CeshiDbHelper.getInstance(getActivity()).queryDataByProductLeixing(position);
                            if (mRightListAdapter!=null){
                                mRightListAdapter.setListData(ceshiInfos);
                            }
                        }else if (position==2){
                            List<CeshiInfo> ceshiInfos = CeshiDbHelper.getInstance(getActivity()).queryDataByProductLeixing(position);
                            if (mRightListAdapter!=null){
                                mRightListAdapter.setListData(ceshiInfos);
                            }
                        } else if (position==3){
                            List<CeshiInfo> ceshiInfos = CeshiDbHelper.getInstance(getActivity()).queryDataByProductLeixing(position);
                            if (mRightListAdapter!=null){
                                mRightListAdapter.setListData(ceshiInfos);
                            }
                        }else if (position==4){
                            List<CeshiInfo> ceshiInfos = CeshiDbHelper.getInstance(getActivity()).queryDataByProductLeixing(position);
                            if (mRightListAdapter!=null){
                                mRightListAdapter.setListData(ceshiInfos);
                            }
                        }else if (position==5){
                            List<CeshiInfo> ceshiInfos = CeshiDbHelper.getInstance(getActivity()).queryDataByProductLeixing(position);
                            if (mRightListAdapter!=null){
                                mRightListAdapter.setListData(ceshiInfos);
                            }
                        }else if (position==6){
                            List<CeshiInfo> ceshiInfos = CeshiDbHelper.getInstance(getActivity()).queryDataByProductLeixing(position);
                            if (mRightListAdapter!=null){
                                mRightListAdapter.setListData(ceshiInfos);
                            }
                        }


                    }
                });
    }
}