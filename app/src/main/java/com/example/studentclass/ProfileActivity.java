package com.example.studentclass; // <--- MAKE SURE TO UPDATE THIS

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView textViewProfileName, textViewProfileId, textViewProfileTopic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Get references to TextViews
        textViewProfileName = findViewById(R.id.textViewProfileName);
        textViewProfileId = findViewById(R.id.textViewProfileId);
        textViewProfileTopic = findViewById(R.id.textViewProfileTopic);

        // Get the Intent that started this activity
        Intent intent = getIntent();

        // Check if data was passed
        if (intent != null && intent.getExtras() != null) {
            // Retrieve the data using the *exact* same keys defined in MainActivity
            String name = intent.getStringExtra(MainActivity.EXTRA_NAME);
            String studentId = intent.getStringExtra(MainActivity.EXTRA_STUDENT_ID);
            String researchTopic = intent.getStringExtra(MainActivity.EXTRA_RESEARCH_TOPIC);

            // Display the data
            textViewProfileName.setText("Name: " + (name != null ? name : "N/A"));
            textViewProfileId.setText("Student ID: " + (studentId != null ? studentId : "N/A"));

            // Check for empty topic before displaying
            if (researchTopic != null && !researchTopic.isEmpty()) {
                textViewProfileTopic.setText("Research Topic: " + researchTopic);
            } else {
                textViewProfileTopic.setText("Type: Regular Student (No Topic)");
            }
        } else {
            // Fallback error message
            textViewProfileName.setText("Name: Data Load Error");
            textViewProfileId.setText("Student ID: Data Load Error");
            textViewProfileTopic.setText("");
        }
    }
}