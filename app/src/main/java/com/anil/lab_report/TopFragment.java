package com.anil.lab_report;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class TopFragment extends Fragment {

    private TopFragmentListener listener;

    public interface TopFragmentListener {
        void onInputSent(CharSequence input);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_top, container, false);

        EditText etFragmentData = v.findViewById(R.id.etFragmentData);
        Button btnSendToBottom = v.findViewById(R.id.btnSendToBottom);

        btnSendToBottom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                CharSequence input = etFragmentData.getText();
                if (listener != null) {
                    listener.onInputSent(input);
                }
            }
        });

        return v;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof TopFragmentListener) {
            listener = (TopFragmentListener) context;
        } else {
            throw new RuntimeException(context.toString() + " must implement TopFragmentListener");
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        listener = null;
    }
}