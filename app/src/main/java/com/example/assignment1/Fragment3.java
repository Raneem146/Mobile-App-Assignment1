package com.example.assignment1;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.example.assignment1.databinding.Fragment3Binding;

public class Fragment3 extends Fragment {
    private Fragment3Binding binding;

    public static Fragment3 newInstance(String name) {
        Fragment3 fragment = new Fragment3();
        Bundle args = new Bundle();
        args.putString("user_name", name);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // ربط الـ Binding بملف fragment_3.xml
        binding = Fragment3Binding.inflate(inflater, container, false);

        if (getArguments() != null) {
            binding.tvDisplayName.setText("Welcome, " + getArguments().getString("user_name"));
        }

        binding.cbConfirm.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity)getActivity()).updateUIFromFragment3(isChecked);
            }
        });

        return binding.getRoot();
    }
}