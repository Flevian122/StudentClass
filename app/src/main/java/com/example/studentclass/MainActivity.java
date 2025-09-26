package com.example.studentclass; // <--- MAKE SURE TO UPDATE THIS

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Define keys for Intent extras (best practice)
    public static final String EXTRA_NAME = "com.yourdomain.yourappname.EXTRA_NAME";
    public static final String EXTRA_STUDENT_ID = "com.yourdomain.yourappname.EXTRA_STUDENT_ID";
    public static final String EXTRA_RESEARCH_TOPIC = "com.yourdomain.yourappname.EXTRA_RESEARCH_TOPIC";

    EditText editTextName, editTextStudentId, editTextResearchTopic;
    Button buttonSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Get references to UI elements
        editTextName = findViewById(R.id.editTextName);
        editTextStudentId = findViewById(R.id.editTextStudentId);
        editTextResearchTopic = findViewById(R.id.editTextResearchTopic);
        buttonSubmit = findViewById(R.id.buttonSubmit);

        buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. Retrieve the text input
                String name = editTextName.getText().toString().trim();
                String studentId = editTextStudentId.getText().toString().trim();
                String researchTopic = editTextResearchTopic.getText().toString().trim();

                // Basic validation
                if (name.isEmpty() || studentId.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Name and Student ID are required.", Toast.LENGTH_SHORT).show();
                    return;
                }

                // 2. Create an Intent to start ProfileActivity
                Intent intent = new Intent(MainActivity.this, ProfileActivity.class);

                // 3. Use putExtra() to add data to the Intent
                intent.putExtra(EXTRA_NAME, name);
                intent.putExtra(EXTRA_STUDENT_ID, studentId);
                intent.putExtra(EXTRA_RESEARCH_TOPIC, researchTopic);

                // 4. Start the ProfileActivity
                startActivity(intent);
            }
        });
    }
}