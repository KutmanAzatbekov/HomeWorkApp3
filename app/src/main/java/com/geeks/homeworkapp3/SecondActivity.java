package com.geeks.homeworkapp3;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends BaseActivity {
    private boolean isFavorite = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String result = getIntent().getStringExtra("RESULT_KEY");
        TextView resultTextView = findViewById(R.id.text_view1);
        resultTextView.setText("Результат: " + result);
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Spinner dropdown = findViewById(R.id.spinnerType);
        String[] items = new String[]{"item 1", "item 2", "item 3"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, items);
        dropdown.setAdapter(adapter);
        dropdown.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedItem = parent.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        ImageView heartIcon = findViewById(R.id.btn_hurt);
        heartIcon.setOnClickListener(v -> {
           if (isFavorite){
             heartIcon.setImageResource(R.drawable.heart_bg);
             heartIcon.setColorFilter(Color.GRAY);
           } else {
               heartIcon.setImageResource(R.drawable.heart_bg);
               heartIcon.setColorFilter(Color.RED);
           }
           isFavorite = !isFavorite;
        });

        findViewById(R.id.btn_next).setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
        });
    }
}