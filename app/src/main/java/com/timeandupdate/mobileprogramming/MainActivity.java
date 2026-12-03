package com.timeandupdate.mobileprogramming;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

public class MainActivity extends AppCompatActivity {

    private TextView tvContextArea;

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

        // 1. Fragments: load initial fragment only on fresh creation
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
        }
        findViewById(R.id.btn_show_home).setOnClickListener(v -> loadFragment(new HomeFragment()));
        findViewById(R.id.btn_show_profile).setOnClickListener(v -> loadFragment(new ProfileFragment()));

        // 2. Menus: Popup Menu & Context Menu
        View btnPopup = findViewById(R.id.btn_popup_menu);
        btnPopup.setOnClickListener(this::showPopupMenu);

        tvContextArea = findViewById(R.id.tv_context_area);
        registerForContextMenu(tvContextArea);

        // 3. Dialogs: AlertDialog & Custom DialogFragment
        findViewById(R.id.btn_alert_dialog).setOnClickListener(v ->
                new ConfirmExitDialogFragment().show(getSupportFragmentManager(), "ConfirmExitTag"));
        findViewById(R.id.btn_custom_dialog).setOnClickListener(v ->
                new CustomInputDialogFragment().show(getSupportFragmentManager(), "CustomInputTag"));
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    private void showPopupMenu(View anchor) {
        PopupMenu popup = new PopupMenu(this, anchor);
        popup.getMenuInflater().inflate(R.menu.popup_menu, popup.getMenu());
        popup.setOnMenuItemClickListener(item -> {
            Toast.makeText(this, "Popup: " + item.getTitle(), Toast.LENGTH_SHORT).show();
            return true;
        });
        popup.show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_about) {
            Toast.makeText(this, "Unit 5: Fragments, Menus & Dialogs", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_settings) {
            Toast.makeText(this, "Settings clicked", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_exit) {
            new ConfirmExitDialogFragment().show(getSupportFragmentManager(), "ConfirmExitTag");
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.ctx_blue) {
            tvContextArea.setBackgroundColor(ContextCompat.getColor(this, R.color.primary_blue_light));
            return true;
        } else if (id == R.id.ctx_orange) {
            tvContextArea.setBackgroundColor(ContextCompat.getColor(this, R.color.accent_orange_light));
            return true;
        } else if (id == R.id.ctx_reset) {
            tvContextArea.setBackgroundColor(ContextCompat.getColor(this, R.color.surface_card));
            return true;
        }
        return super.onContextItemSelected(item);
    }
}