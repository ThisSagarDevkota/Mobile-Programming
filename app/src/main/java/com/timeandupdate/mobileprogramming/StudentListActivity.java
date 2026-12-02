package com.timeandupdate.mobileprogramming;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;

/**
 * Displays a list of students and their attendance.
 * Demonstrates passing data to StudentProfileActivity via Intent extras
 * and receiving attendance results back via ActivityResultLauncher.
 */
public class StudentListActivity extends AppCompatActivity {

    private static final String KEY_ATTENDANCE_LIST = "key_attendance_list";

    private String[] studentNames;
    private String[] attendanceList;
    private LinearLayout llStudentContainer;
    private TextView tvAttendanceSummary;
    private ActivityResultLauncher<Intent> attendanceLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_student_list);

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

        llStudentContainer = findViewById(R.id.ll_student_container);
        tvAttendanceSummary = findViewById(R.id.tv_attendance_summary);

        studentNames = getResources().getStringArray(R.array.student_names);
        if (savedInstanceState != null && savedInstanceState.containsKey(KEY_ATTENDANCE_LIST)) {
            attendanceList = savedInstanceState.getStringArray(KEY_ATTENDANCE_LIST);
        }
        if (attendanceList == null || attendanceList.length != studentNames.length) {
            attendanceList = new String[studentNames.length];
            Arrays.fill(attendanceList, getString(R.string.attendance_not_marked));
        }

        // Register Activity Result API launcher before onStart
        attendanceLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Intent data = result.getData();
                        int index = data.getIntExtra(StudentProfileActivity.EXTRA_STUDENT_INDEX, -1);
                        String studentName = data.getStringExtra(StudentProfileActivity.EXTRA_STUDENT_NAME);
                        String status = data.getStringExtra(StudentProfileActivity.EXTRA_ATTENDANCE_STATUS);

                        if (index >= 0 && index < attendanceList.length && status != null) {
                            attendanceList[index] = status;
                            renderStudentList();
                            Toast.makeText(
                                    this,
                                    getString(R.string.attendance_updated_toast, studentName, status),
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    } else if (result.getResultCode() == RESULT_CANCELED) {
                        Toast.makeText(this, R.string.attendance_cancelled_toast, Toast.LENGTH_SHORT).show();
                    }
                }
        );

        renderStudentList();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putStringArray(KEY_ATTENDANCE_LIST, attendanceList);
    }

    private void renderStudentList() {
        llStudentContainer.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(this);
        String notMarked = getString(R.string.attendance_not_marked);
        int markedCount = 0;

        for (int i = 0; i < studentNames.length; i++) {
            final int index = i;
            final String name = studentNames[i];
            final String attendance = attendanceList[i];

            if (!notMarked.equals(attendance)) {
                markedCount++;
            }

            View row = inflater.inflate(R.layout.item_student_row, llStudentContainer, false);
            TextView tvName = row.findViewById(R.id.tv_row_student_name);
            TextView tvAttendance = row.findViewById(R.id.tv_row_attendance);

            tvName.setText(name);
            tvAttendance.setText(attendance);
            tvAttendance.setTextColor(resolveAttendanceColor(attendance));

            row.setOnClickListener(v -> {
                Intent intent = new Intent(StudentListActivity.this, StudentProfileActivity.class);
                intent.putExtra(StudentProfileActivity.EXTRA_STUDENT_INDEX, index);
                intent.putExtra(StudentProfileActivity.EXTRA_STUDENT_NAME, name);
                intent.putExtra(StudentProfileActivity.EXTRA_CURRENT_ATTENDANCE, attendance);
                attendanceLauncher.launch(intent);
            });

            llStudentContainer.addView(row);

            if (i < studentNames.length - 1) {
                View divider = new View(this);
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        getResources().getDimensionPixelSize(android.R.dimen.app_icon_size) > 0 ? 2 : 2
                );
                divider.setLayoutParams(params);
                divider.setBackgroundColor(ContextCompat.getColor(this, R.color.row_divider));
                llStudentContainer.addView(divider);
            }
        }

        tvAttendanceSummary.setText(
                getString(R.string.attendance_summary_format, markedCount, studentNames.length)
        );
    }

    private int resolveAttendanceColor(String attendance) {
        if (attendance.startsWith(getString(R.string.attendance_present))) {
            return ContextCompat.getColor(this, R.color.status_present);
        } else if (attendance.startsWith(getString(R.string.attendance_absent))) {
            return ContextCompat.getColor(this, R.color.status_absent);
        } else if (attendance.startsWith(getString(R.string.attendance_late))) {
            return ContextCompat.getColor(this, R.color.status_late);
        }
        return ContextCompat.getColor(this, R.color.status_unmarked);
    }
}
