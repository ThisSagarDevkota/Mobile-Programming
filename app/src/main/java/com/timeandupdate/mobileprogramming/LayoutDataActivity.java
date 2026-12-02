package com.timeandupdate.mobileprogramming;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Demonstrates getting data from layout EditText views, validating input,
 * and setting formatted results and colors to TextView views.
 */
public class LayoutDataActivity extends AppCompatActivity {

    private EditText etName;
    private EditText etMarks;
    private TextView tvOutputName;
    private TextView tvOutputMarks;
    private TextView tvOutputResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_layout_data);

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

        etName = findViewById(R.id.et_data_name);
        etMarks = findViewById(R.id.et_data_marks);
        tvOutputName = findViewById(R.id.tv_output_name);
        tvOutputMarks = findViewById(R.id.tv_output_marks);
        tvOutputResult = findViewById(R.id.tv_output_result);

        findViewById(R.id.btn_evaluate_data).setOnClickListener(v -> evaluateMarks());
        findViewById(R.id.btn_clear_data).setOnClickListener(v -> clearForm());
    }

    private void evaluateMarks() {
        String name = etName.getText().toString().trim();
        String marksStr = etMarks.getText().toString().trim();

        if (name.isEmpty()) {
            etName.setError(getString(R.string.error_empty_name));
            return;
        }
        if (marksStr.isEmpty()) {
            etMarks.setError(getString(R.string.error_empty_marks));
            return;
        }

        int marks;
        try {
            marks = Integer.parseInt(marksStr);
        } catch (NumberFormatException e) {
            etMarks.setError(getString(R.string.error_invalid_marks));
            return;
        }

        if (marks < 0 || marks > 100) {
            etMarks.setError(getString(R.string.error_invalid_marks));
            return;
        }

        String grade;
        int resultColor;
        if (marks >= 80) {
            grade = getString(R.string.grade_distinction);
            resultColor = ContextCompat.getColor(this, R.color.status_present);
        } else if (marks >= 60) {
            grade = getString(R.string.grade_first_division);
            resultColor = ContextCompat.getColor(this, R.color.primary_blue);
        } else if (marks >= 40) {
            grade = getString(R.string.grade_pass);
            resultColor = ContextCompat.getColor(this, R.color.status_late);
        } else {
            grade = getString(R.string.grade_fail);
            resultColor = ContextCompat.getColor(this, R.color.status_absent);
        }

        tvOutputName.setText(getString(R.string.output_name_format, name));
        tvOutputMarks.setText(getString(R.string.output_marks_format, marks));
        tvOutputResult.setText(getString(R.string.output_result_format, grade));
        tvOutputResult.setTextColor(resultColor);
    }

    private void clearForm() {
        etName.setText("");
        etMarks.setText("");
        etName.setError(null);
        etMarks.setError(null);
        tvOutputName.setText(R.string.output_name_default);
        tvOutputMarks.setText(R.string.output_marks_default);
        tvOutputResult.setText(R.string.output_result_default);
        tvOutputResult.setTextColor(ContextCompat.getColor(this, R.color.text_secondary));
    }
}
