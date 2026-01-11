package com.example.taskmanagerapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class AddTaskActivity extends AppCompatActivity {

    EditText etTitle, etDescription;
    Button btnSave;

    DatabaseReference dbRef;
    String taskKey = null;   // used for EDIT

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        etTitle = findViewById(R.id.etTaskTitle);
        etDescription = findViewById(R.id.etTaskDescription);
        btnSave = findViewById(R.id.btnSaveTask);

        dbRef = FirebaseDatabase.getInstance()
                .getReference("tasks")
                .child(FirebaseAuth.getInstance().getCurrentUser().getUid());

        // 🔹 Check if EDIT mode
        if (getIntent().hasExtra("key")) {
            taskKey = getIntent().getStringExtra("key");
            etTitle.setText(getIntent().getStringExtra("title"));
            etDescription.setText(getIntent().getStringExtra("desc"));
            btnSave.setText("Update Task");
        }

        btnSave.setOnClickListener(v -> saveOrUpdateTask());
    }

    private void saveOrUpdateTask() {
        String title = etTitle.getText().toString().trim();
        String desc = etDescription.getText().toString().trim();

        if (title.isEmpty() || desc.isEmpty()) {
            Toast.makeText(this, "Enter title and description", Toast.LENGTH_SHORT).show();
            return;
        }

        if (taskKey == null) {
            // ➕ ADD TASK
            String key = dbRef.push().getKey();
            TaskModel task = new TaskModel(title, desc);
            dbRef.child(key).setValue(task);
            Toast.makeText(this, "Task added", Toast.LENGTH_SHORT).show();
        } else {
            // ✏️ UPDATE TASK
            dbRef.child(taskKey).child("title").setValue(title);
            dbRef.child(taskKey).child("description").setValue(desc);
            Toast.makeText(this, "Task updated", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}
