package com.timeandupdate.mobileprogramming;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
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

/**
 * Demonstrates Android event handling approaches: anonymous inner class, lambda,
 * long-click, Activity implementing View.OnClickListener, OnCheckedChangeListener,
 * and OnItemSelectedListener.
 */
public class EventHandlingActivity extends AppCompatActivity implements View.OnClickListener {

    private TextView tvEventLog;
    private TextView tvClickCounter;
    private TextView tvColorPreview;
    private int lambdaClickCount = 0;
    private boolean isSpinnerInitialized = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_event_handling);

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

        tvEventLog = findViewById(R.id.tv_event_log);
        tvClickCounter = findViewById(R.id.tv_click_counter);
        tvColorPreview = findViewById(R.id.tv_color_preview);
        tvClickCounter.setText(getString(R.string.click_counter_text, lambdaClickCount));

        // 1. Anonymous inner class OnClickListener
        findViewById(R.id.btn_anonymous_click).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logEvent("Anonymous OnClickListener fired!");
            }
        });

        // 2. Java 8 Lambda OnClickListener
        findViewById(R.id.btn_lambda_click).setOnClickListener(v -> {
            lambdaClickCount++;
            tvClickCounter.setText(getString(R.string.click_counter_text, lambdaClickCount));
            logEvent("Lambda OnClickListener fired (" + lambdaClickCount + ")");
        });

        // 3. Long click listener
        findViewById(R.id.btn_long_click).setOnLongClickListener(v -> {
            logEvent("OnLongClickListener fired!");
            Toast.makeText(this, "Long click detected!", Toast.LENGTH_SHORT).show();
            return true;
        });

        // 4. Shared Activity-level View.OnClickListener
        findViewById(R.id.btn_color_teal).setOnClickListener(this);
        findViewById(R.id.btn_color_orange).setOnClickListener(this);

        // 5. CheckBox OnCheckedChangeListener
        CheckBox cbHighlight = findViewById(R.id.cb_highlight_banner);
        cbHighlight.setOnCheckedChangeListener((buttonView, isChecked) -> {
            int bgColor = ContextCompat.getColor(
                    this,
                    isChecked ? R.color.highlight_yellow : R.color.primary_blue_light
            );
            tvEventLog.setBackgroundColor(bgColor);
            logEvent("Banner highlight: " + (isChecked ? "ON" : "OFF"));
        });

        // 6. RadioGroup OnCheckedChangeListener
        RadioGroup rgDifficulty = findViewById(R.id.rg_difficulty);
        rgDifficulty.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId != -1) {
                RadioButton selected = findViewById(checkedId);
                logEvent("Difficulty selected: " + selected.getText());
            }
        });

        // 7. Spinner OnItemSelectedListener
        Spinner spTopics = findViewById(R.id.sp_topics);
        spTopics.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (!isSpinnerInitialized) {
                    isSpinnerInitialized = true;
                    return;
                }
                String topic = parent.getItemAtPosition(position).toString();
                logEvent("Spinner selected: " + topic);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.btn_color_teal) {
            tvColorPreview.setBackgroundColor(ContextCompat.getColor(this, R.color.teal_200));
            logEvent("Shared onClick: Teal color applied");
        } else if (id == R.id.btn_color_orange) {
            tvColorPreview.setBackgroundColor(ContextCompat.getColor(this, R.color.accent_orange_light));
            logEvent("Shared onClick: Orange color applied");
        }
    }

    private void logEvent(String message) {
        tvEventLog.setText("Event Log: " + message);
    }
}
