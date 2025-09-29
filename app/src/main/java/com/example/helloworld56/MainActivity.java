package com.example.helloworld56;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView tvDemoLabel;

    Button changeColorButton;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        
        this.tvDemoLabel = findViewById(R.id.tvDemoLabel);
         changeColorButton = findViewById(R.id.btnChangeColor);
         changeColorButton.setonClickListener(new View.OnClickListener(){
             @Override
             public void onClick(View v) {
                 tvDemolabel.setBackgroundColor(Color.Blue); // Example: Change to blue
             }
         });
    }

    public void changeTextClick(View view) {

        tvDemolabel.setText("Hello World! Changed");
    }
}