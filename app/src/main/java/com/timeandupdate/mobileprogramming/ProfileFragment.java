package com.timeandupdate.mobileprogramming;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/**
 * Second simple Fragment to demonstrate swapping Fragments with FragmentManager.
 */
public class ProfileFragment extends Fragment {

    private int count = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView tvCount = view.findViewById(R.id.tv_profile_count);
        Button btnCount = view.findViewById(R.id.btn_profile_count);

        tvCount.setText(getString(R.string.profile_count_format, count));
        btnCount.setOnClickListener(v -> {
            count++;
            tvCount.setText(getString(R.string.profile_count_format, count));
        });
    }
}
