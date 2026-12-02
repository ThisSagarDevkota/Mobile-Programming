package com.timeandupdate.mobileprogramming;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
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
 * Demonstrates Implicit Intents: ACTION_VIEW (browser), ACTION_DIAL (phone dialer),
 * and ACTION_SEND (share chooser).
 */
public class ImplicitIntentsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_implicit_intents);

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

        EditText etUrl = findViewById(R.id.et_url);
        EditText etPhone = findViewById(R.id.et_phone);
        EditText etShareMessage = findViewById(R.id.et_share_message);

        findViewById(R.id.btn_open_web).setOnClickListener(v -> {
            String url = etUrl.getText().toString().trim();
            if (url.isEmpty()) {
                etUrl.setError(getString(R.string.implicit_web_hint));
                return;
            }
            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                url = "https://" + url;
            }
            launchImplicitIntent(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        });

        findViewById(R.id.btn_dial_phone).setOnClickListener(v -> {
            String phone = etPhone.getText().toString().trim();
            if (phone.isEmpty()) {
                etPhone.setError(getString(R.string.implicit_dial_hint));
                return;
            }
            launchImplicitIntent(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + phone)));
        });

        findViewById(R.id.btn_share_text).setOnClickListener(v -> {
            String message = etShareMessage.getText().toString().trim();
            if (message.isEmpty()) {
                etShareMessage.setError(getString(R.string.implicit_share_hint));
                return;
            }
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, message);
            launchImplicitIntent(Intent.createChooser(shareIntent, getString(R.string.share_chooser_title)));
        });
    }

    private void launchImplicitIntent(Intent intent) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, R.string.error_no_app_found, Toast.LENGTH_SHORT).show();
        }
    }
}
