package com.example.taskflowapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;
    private TextView tvUserName, tvUserEmail;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        initializeViews();
        displayUserInfo();
        setupBottomNavigation();
    }

    private void initializeViews() {
        bottomNavigationView = findViewById(R.id.bottomNavigationView);
        tvUserName = findViewById(R.id.tvUserName);
        tvUserEmail = findViewById(R.id.tvUserEmail);
    }

    private void displayUserInfo() {
        // Get user email from SharedPreferences or Firebase
        SharedPreferences prefs = getSharedPreferences("user_prefs", MODE_PRIVATE);
        String userEmail = prefs.getString("user_email", "");

        // If not found in prefs, try Firebase
        if (userEmail.isEmpty()) {
            FirebaseUser currentUser = mAuth.getCurrentUser();
            if (currentUser != null) {
                userEmail = currentUser.getEmail();
            }
        }

        // Extract name from email (everything before @)
        String userName = "";
        if (!userEmail.isEmpty() && userEmail.contains("@")) {
            userName = userEmail.substring(0, userEmail.indexOf("@"));
            // Capitalize first letter of each word
            userName = capitalizeWords(userName.replace(".", " "));
        }

        // Update the TextViews
        if (tvUserName != null) {
            tvUserName.setText(userName);
        }
        if (tvUserEmail != null) {
            tvUserEmail.setText(userEmail);
        }
    }

    private String capitalizeWords(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }

        String[] words = text.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1).toLowerCase())
                        .append(" ");
            }
        }

        return result.toString().trim();
    }

    private void setupBottomNavigation() {
        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                // Already on home page, do nothing or refresh
                return true;
            } else if (itemId == R.id.nav_tasks) {
                // Show coming soon message for Tasks
                Toast.makeText(MainActivity.this, "Tasks - Coming Soon!", Toast.LENGTH_SHORT).show();
                return true;
            } else if (itemId == R.id.nav_add) {
                // Navigate to Add Tasks activity
                Intent intent = new Intent(MainActivity.this, AddTasks.class);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_calendar) {
                // Show coming soon message for Calendar
                Toast.makeText(MainActivity.this, "Calendar - Coming Soon!", Toast.LENGTH_SHORT).show();
                return true;
            } else if (itemId == R.id.nav_profile) {
                // Navigate to Profile activity
                Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
                startActivity(intent);
                return true;
            }
            return false;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh user info when returning to this activity
        displayUserInfo();
        // Reset navigation to home
        bottomNavigationView.setSelectedItemId(R.id.nav_home);
    }
}