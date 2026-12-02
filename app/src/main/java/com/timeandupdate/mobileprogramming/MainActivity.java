package com.timeandupdate.mobileprogramming;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        View root = findViewById(R.id.main);
        final int padLeft = root.getPaddingLeft();
        final int padTop = root.getPaddingTop();
        final int padRight = root.getPaddingRight();
        final int padBottom = root.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(
                    padLeft + systemBars.left,
                    padTop + systemBars.top,
                    padRight + systemBars.right,
                    padBottom + systemBars.bottom
            );
            return insets;
        });

        findViewById(R.id.btn_open_lifecycle).setOnClickListener(
                v -> startActivity(new Intent(this, LifecycleDemoActivity.class)));
        findViewById(R.id.btn_open_student_attendance).setOnClickListener(
                v -> startActivity(new Intent(this, StudentListActivity.class)));
        findViewById(R.id.btn_open_implicit_intents).setOnClickListener(
                v -> startActivity(new Intent(this, ImplicitIntentsActivity.class)));
        findViewById(R.id.btn_open_layout_data).setOnClickListener(
                v -> startActivity(new Intent(this, LayoutDataActivity.class)));
    }
}