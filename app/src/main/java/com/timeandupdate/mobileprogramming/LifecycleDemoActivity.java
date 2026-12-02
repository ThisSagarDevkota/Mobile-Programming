package com.timeandupdate.mobileprogramming;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Demonstrates all 7 Android Activity lifecycle callbacks and onSaveInstanceState.
 */
public class LifecycleDemoActivity extends AppCompatActivity {

    private static final String TAG = "LifecycleDemo";
    private static final String KEY_COUNTER = "key_counter";
    private static final String KEY_LOG_HISTORY = "key_log_history";
    private static final String KEY_EVENT_NUM = "key_event_num";

    private TextView tvCounter;
    private TextView tvLifecycleLog;
    private int counter = 0;
    private int eventNumber = 0;
    private final StringBuilder logHistory = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lifecycle_demo);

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

        tvCounter = findViewById(R.id.tv_lifecycle_counter);
        tvLifecycleLog = findViewById(R.id.tv_lifecycle_log);

        if (savedInstanceState != null) {
            counter = savedInstanceState.getInt(KEY_COUNTER, 0);
            eventNumber = savedInstanceState.getInt(KEY_EVENT_NUM, 0);
            String savedLog = savedInstanceState.getString(KEY_LOG_HISTORY, "");
            logHistory.append(savedLog);
            appendLifecycleEvent("onCreate() [restored savedInstanceState]");
        } else {
            appendLifecycleEvent("onCreate() [fresh launch]");
        }

        updateCounterLabel();

        findViewById(R.id.btn_increment_counter).setOnClickListener(v -> {
            counter++;
            updateCounterLabel();
        });

        findViewById(R.id.btn_clear_log).setOnClickListener(v -> {
            logHistory.setLength(0);
            eventNumber = 0;
            tvLifecycleLog.setText("");
        });

        findViewById(R.id.btn_finish_activity).setOnClickListener(v -> finish());
    }

    @Override
    protected void onStart() {
        super.onStart();
        appendLifecycleEvent("onStart()");
    }

    @Override
    protected void onResume() {
        super.onResume();
        appendLifecycleEvent("onResume()");
    }

    @Override
    protected void onPause() {
        super.onPause();
        appendLifecycleEvent("onPause()");
    }

    @Override
    protected void onStop() {
        super.onStop();
        appendLifecycleEvent("onStop()");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        appendLifecycleEvent("onRestart()");
    }

    @Override
    protected void onDestroy() {
        appendLifecycleEvent("onDestroy()");
        super.onDestroy();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        appendLifecycleEvent("onSaveInstanceState()");
        outState.putInt(KEY_COUNTER, counter);
        outState.putInt(KEY_EVENT_NUM, eventNumber);
        outState.putString(KEY_LOG_HISTORY, logHistory.toString());
    }

    private void updateCounterLabel() {
        tvCounter.setText(getString(R.string.lifecycle_counter_label, counter));
    }

    private void appendLifecycleEvent(String methodName) {
        eventNumber++;
        String line = eventNumber + ". " + methodName;
        Log.d(TAG, line);
        logHistory.append(line).append('\n');
        if (tvLifecycleLog != null) {
            tvLifecycleLog.setText(logHistory.toString());
        }
    }
}
