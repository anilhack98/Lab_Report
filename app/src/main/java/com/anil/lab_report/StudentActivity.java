package com.anil.lab_report;

import android.database.Cursor;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class StudentActivity extends AppCompatActivity {

    private EditText etName, etMarks, etId;
    private Button btnAdd, btnUpdate, btnDelete;
    private RecyclerView recyclerView;
    private StudentAdapter adapter;
    private StudentDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        dbHelper = new StudentDbHelper(this);

        etName = findViewById(R.id.etName);
        etMarks = findViewById(R.id.etMarks);
        etId = findViewById(R.id.etId);
        btnAdd = findViewById(R.id.btnAdd);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        
        recyclerView = findViewById(R.id.recyclerViewStudent);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        adapter = new StudentAdapter(new ArrayList<StudentInfo>());
        recyclerView.setAdapter(adapter);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString().trim();
                String marksStr = etMarks.getText().toString().trim();
                if (!name.isEmpty() && !marksStr.isEmpty()) {
                    int marks = Integer.parseInt(marksStr);
                    if (dbHelper.insertStudent(name, marks)) {
                        Toast.makeText(StudentActivity.this, "Student Added", Toast.LENGTH_SHORT).show();
                        refreshDisplay();
                    }
                }
            }
        });

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String idStr = etId.getText().toString().trim();
                String name = etName.getText().toString().trim();
                String marksStr = etMarks.getText().toString().trim();
                if (!idStr.isEmpty() && !name.isEmpty() && !marksStr.isEmpty()) {
                    int marks = Integer.parseInt(marksStr);
                    if (dbHelper.updateStudent(Integer.parseInt(idStr), name, marks)) {
                        Toast.makeText(StudentActivity.this, "Student Updated", Toast.LENGTH_SHORT).show();
                        refreshDisplay();
                    }
                }
            }
        });

        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String idStr = etId.getText().toString().trim();
                if (!idStr.isEmpty()) {
                    if (dbHelper.deleteStudent(Integer.parseInt(idStr))) {
                        Toast.makeText(StudentActivity.this, "Student Deleted", Toast.LENGTH_SHORT).show();
                        refreshDisplay();
                    }
                }
            }
        });

        refreshDisplay();
    }

    private void refreshDisplay() {
        List<StudentInfo> studentList = new ArrayList<>();
        Cursor cursor = dbHelper.getAllStudents();
        if (cursor != null) {
            while (cursor.moveToNext()) {
                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                int marks = cursor.getInt(2);
                studentList.add(new StudentInfo(id, name, marks));
            }
            cursor.close();
        }
        adapter.updateList(studentList);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}