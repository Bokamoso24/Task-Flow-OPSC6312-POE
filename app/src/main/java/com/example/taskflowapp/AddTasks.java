package com.example.taskflowapp;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Toast;

public class AddTasks extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_addtasks); // Make sure this matches your XML file name

        // You can add your Add Tasks functionality here
        Toast.makeText(this, "Add New Task", Toast.LENGTH_SHORT).show();
    }
}
