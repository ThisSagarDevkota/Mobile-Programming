package com.timeandupdate.mobileprogramming;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates common Android widgets (TextView, EditText, Button, CheckBox,
 * RadioGroup/RadioButton, Spinner) alongside string, string-array, and color resources.
 */
public class WidgetsDemoActivity extends AppCompatActivity {

    private EditText etFullName;
    private EditText etEmail;
    private EditText etPassword;
    private RadioGroup rgGender;
    private Spinner spProgram;
    private Spinner spSemester;
    private CheckBox cbJava;
    private CheckBox cbKotlin;
    private CheckBox cbFlutter;
    private CheckBox cbAgreeTerms;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_widgets_demo);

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

        etFullName = findViewById(R.id.et_full_name);
        etEmail = findViewById(R.id.et_email);
        etPassword = findViewById(R.id.et_password);
        rgGender = findViewById(R.id.rg_gender);
        spProgram = findViewById(R.id.sp_program);
        spSemester = findViewById(R.id.sp_semester);
        cbJava = findViewById(R.id.cb_java);
        cbKotlin = findViewById(R.id.cb_kotlin);
        cbFlutter = findViewById(R.id.cb_flutter);
        cbAgreeTerms = findViewById(R.id.cb_agree_terms);
        tvResult = findViewById(R.id.tv_registration_result);

        // Load string-array resource in Java and bind to Spinner with ArrayAdapter
        String[] programs = getResources().getStringArray(R.array.programs);
        ArrayAdapter<String> programAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                programs
        );
        spProgram.setAdapter(programAdapter);

        findViewById(R.id.btn_register).setOnClickListener(v -> handleRegister());
        findViewById(R.id.btn_reset).setOnClickListener(v -> handleReset());
    }

    private void handleRegister() {
        String name = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        if (name.isEmpty() || email.isEmpty() || !cbAgreeTerms.isChecked()) {
            tvResult.setText(R.string.error_missing_fields);
            tvResult.setTextColor(ContextCompat.getColor(this, R.color.status_error));
            return;
        }

        int checkedGenderId = rgGender.getCheckedRadioButtonId();
        String gender = getString(R.string.not_selected);
        if (checkedGenderId != -1) {
            RadioButton selectedGender = findViewById(checkedGenderId);
            gender = selectedGender.getText().toString();
        }

        String program = spProgram.getSelectedItem().toString();
        String semester = spSemester.getSelectedItem().toString();

        List<String> skills = new ArrayList<>();
        if (cbJava.isChecked()) skills.add(getString(R.string.skill_java));
        if (cbKotlin.isChecked()) skills.add(getString(R.string.skill_kotlin));
        if (cbFlutter.isChecked()) skills.add(getString(R.string.skill_flutter));
        String skillsText = skills.isEmpty() ? getString(R.string.none) : String.join(", ", skills);

        String summary = getString(
                R.string.registration_summary,
                name,
                email,
                gender,
                program,
                semester,
                skillsText
        );
        tvResult.setText(summary);
        tvResult.setTextColor(ContextCompat.getColor(this, R.color.status_success));
        Toast.makeText(this, R.string.btn_register, Toast.LENGTH_SHORT).show();
    }

    private void handleReset() {
        etFullName.setText("");
        etEmail.setText("");
        etPassword.setText("");
        rgGender.clearCheck();
        spProgram.setSelection(0);
        spSemester.setSelection(0);
        cbJava.setChecked(false);
        cbKotlin.setChecked(false);
        cbFlutter.setChecked(false);
        cbAgreeTerms.setChecked(false);
        tvResult.setText(R.string.result_placeholder);
        tvResult.setTextColor(ContextCompat.getColor(this, R.color.text_secondary));
    }
}
