package com.timeandupdate.mobileprogramming;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Displays the selected student's profile and returns the marked attendance
 * back to StudentListActivity using setResult() and finish().
 */
public class StudentProfileActivity extends AppCompatActivity {

    public static final String EXTRA_STUDENT_INDEX = "EXTRA_STUDENT_INDEX";
    public static final String EXTRA_STUDENT_NAME = "EXTRA_STUDENT_NAME";
    public static final String EXTRA_CURRENT_ATTENDANCE = "EXTRA_CURRENT_ATTENDANCE";
    public static final String EXTRA_ATTENDANCE_STATUS = "EXTRA_ATTENDANCE_STATUS";

    private int studentIndex;
    private String studentName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_student_profile);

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

        Intent incoming = getIntent();
        studentIndex = incoming.getIntExtra(EXTRA_STUDENT_INDEX, -1);
        studentName = incoming.getStringExtra(EXTRA_STUDENT_NAME);
        if (studentName == null) {
            studentName = "";
        }
        String currentAttendance = incoming.getStringExtra(EXTRA_CURRENT_ATTENDANCE);
        if (currentAttendance == null) {
            currentAttendance = getString(R.string.attendance_not_marked);
        }

        TextView tvStudentName = findViewById(R.id.tv_profile_student_name);
        TextView tvCurrentAttendance = findViewById(R.id.tv_profile_current_attendance);
        RadioGroup rgAttendance = findViewById(R.id.rg_attendance_status);
        EditText etNote = findViewById(R.id.et_attendance_note);

        tvStudentName.setText(studentName);
        tvCurrentAttendance.setText(getString(R.string.profile_current_attendance, currentAttendance));

        // Pre-select status & remark if already marked
        if (currentAttendance.startsWith(getString(R.string.attendance_present))) {
            rgAttendance.check(R.id.rb_present);
        } else if (currentAttendance.startsWith(getString(R.string.attendance_absent))) {
            rgAttendance.check(R.id.rb_absent);
        } else if (currentAttendance.startsWith(getString(R.string.attendance_late))) {
            rgAttendance.check(R.id.rb_late);
        }

        int openParen = currentAttendance.indexOf('(');
        int closeParen = currentAttendance.lastIndexOf(')');
        if (openParen != -1 && closeParen > openParen) {
            etNote.setText(currentAttendance.substring(openParen + 1, closeParen));
        }

        findViewById(R.id.btn_save_attendance).setOnClickListener(v -> {
            int checkedId = rgAttendance.getCheckedRadioButtonId();
            if (checkedId == -1) {
                Toast.makeText(this, R.string.error_select_attendance, Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton selected = findViewById(checkedId);
            String status = selected.getText().toString();
            String note = etNote.getText().toString().trim();
            if (!note.isEmpty()) {
                status = status + " (" + note + ")";
            }

            Intent resultIntent = new Intent();
            resultIntent.putExtra(EXTRA_STUDENT_INDEX, studentIndex);
            resultIntent.putExtra(EXTRA_STUDENT_NAME, studentName);
            resultIntent.putExtra(EXTRA_ATTENDANCE_STATUS, status);
            setResult(RESULT_OK, resultIntent);
            finish();
        });

        findViewById(R.id.btn_cancel_attendance).setOnClickListener(v -> {
            setResult(RESULT_CANCELED);
            finish();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        setResult(RESULT_CANCELED);
        finish();
        return true;
    }
}
