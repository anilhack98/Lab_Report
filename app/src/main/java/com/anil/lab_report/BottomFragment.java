package com.anil.lab_report;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class BottomFragment extends Fragment {

    private TextView tvDisplay;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_bottom, container, false);
        tvDisplay = v.findViewById(R.id.tvDisplayFragmentData);
        return v;
    }

    public void updateDisplay(CharSequence data) {
        if (tvDisplay != null) {
            tvDisplay.setText(data);
        }
    }
}