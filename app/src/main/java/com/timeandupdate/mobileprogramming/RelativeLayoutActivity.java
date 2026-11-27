package com.timeandupdate.mobileprogramming;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Demonstrates RelativeLayout sibling and parent-edge positioning.
 */
public class RelativeLayoutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_relative_layout);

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

        EditText etUsername = findViewById(R.id.et_rel_username);
        EditText etRole = findViewById(R.id.et_rel_role);

        findViewById(R.id.btn_rel_submit).setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String role = etRole.getText().toString().trim();
            if (username.isEmpty() || role.isEmpty()) {
                Toast.makeText(this, R.string.rel_toast_empty, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(
                        this,
                        getString(R.string.rel_toast_submitted, username, role),
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        findViewById(R.id.btn_rel_clear).setOnClickListener(v -> {
            etUsername.setText("");
            etRole.setText("");
        });
    }
}
