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

        findViewById(R.id.btn_open_constraint_linear_table).setOnClickListener(
                v -> startActivity(new Intent(this, ConstraintLinearTableActivity.class)));
        findViewById(R.id.btn_open_relative_layout).setOnClickListener(
                v -> startActivity(new Intent(this, RelativeLayoutActivity.class)));
        findViewById(R.id.btn_open_widgets_demo).setOnClickListener(
                v -> startActivity(new Intent(this, WidgetsDemoActivity.class)));
        findViewById(R.id.btn_open_event_handling).setOnClickListener(
                v -> startActivity(new Intent(this, EventHandlingActivity.class)));
    }
}