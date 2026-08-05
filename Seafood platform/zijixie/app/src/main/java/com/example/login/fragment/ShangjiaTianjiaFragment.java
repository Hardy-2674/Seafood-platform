package com.example.login.fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.login.R;
import com.example.login.activity.TianjiaActivity;
import com.example.login.activity.TianjiaceshiActivity;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.provider.MediaStore;
import android.widget.ImageView;

public class ShangjiaTianjiaFragment extends Fragment {
    private View rootView;
    private static final int REQUST_CODE_STORAGE_PERMISSION = 1;
    private static final int REQUEST_CODE_SELECT_IMAGE = 2;
    private ImageView imageSelected;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        rootView = inflater.inflate(R.layout.fragment_shangjia_tianjia, container, false);
        rootView.findViewById(R.id.buttonSelectImage1).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getActivity(), TianjiaceshiActivity.class));

            }
        });
        return rootView;
    }

}