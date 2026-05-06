package com.example.assignment1;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.example.assignment1.databinding.Fragment2Binding;

public class Fragment2 extends Fragment {
    private Fragment2Binding binding;

    // واجهة لنقل البيانات (مطلوبة في الواجب)
    public interface OnDataPass {
        void onDataSubmitted(String name);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = Fragment2Binding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    public String getUserName() {
        if (binding != null && binding.editText != null) {
            return binding.editText.getText().toString().trim();
        }
        return "";
    }
}