package com.geeks.homeworkapp3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends BaseActivity {

    private Button historyButton;

    private TextView textView;
    private double x, y;

    private char operator = ' ';
    private boolean isOperationClick;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });

        historyButton = findViewById(R.id.btn_history);
        historyButton.setVisibility(View.GONE);

        textView = findViewById(R.id.text_view);
        initListeners();
        historyButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, SecondActivity.class);
            intent.putExtra("RESULT_KEY", textView.getText().toString());
            startActivity(intent);
            historyButton.setVisibility(View.GONE);
        });
    }

    private void initListeners() {
        findViewById(R.id.btn_one).setOnClickListener(view -> {
            onNumberClick(view);
        });
        findViewById(R.id.btn_two).setOnClickListener(view -> {
            onNumberClick(view);
        });
        findViewById(R.id.btn_three).setOnClickListener(view -> {
            onNumberClick(view);
        });
        findViewById(R.id.btn_four).setOnClickListener(view -> {
            onNumberClick(view);
        });
        findViewById(R.id.btn_five).setOnClickListener(view -> {
            onNumberClick(view);
        });
        findViewById(R.id.btn_six).setOnClickListener(view -> {
            onNumberClick(view);
        });
        findViewById(R.id.btn_seven).setOnClickListener(view -> {
            onNumberClick(view);
        });
        findViewById(R.id.btn_eight).setOnClickListener(view -> {
            onNumberClick(view);
        });
        findViewById(R.id.btn_nine).setOnClickListener(view -> {
            onNumberClick(view);
        });
        findViewById(R.id.btn_zero).setOnClickListener(view -> {
            onNumberClick(view);
        });
        findViewById(R.id.btn_clean).setOnClickListener(view -> {
            onNumberClick(view);
        });
        findViewById(R.id.btn_plus).setOnClickListener(view -> {
            onOperationClick(view);
        });
        findViewById(R.id.btn_multiplication).setOnClickListener(view -> {
            onOperationClick(view);
        });
        findViewById(R.id.btn_minus).setOnClickListener(view -> {
           onOperationClick(view);
        });
        findViewById(R.id.btn_division).setOnClickListener(view -> {
            onOperationClick(view);
        });
        findViewById(R.id.btn_equal).setOnClickListener(view -> {
            onOperationClick(view);
        });
    }

    private void onNumberClick(View view){
       String text = ((MaterialButton) view).getText().toString();
       if (text.equals("AC")){
           textView.setText("0");
           x = 0;
           y = 0;
           operator = ' ';
       } else if (textView.getText().toString().equals("0") || isOperationClick){
       textView.setText(text);
       } else {
           textView.append(text);
       }
       if (historyButton.getVisibility() == View.VISIBLE){
           historyButton.setVisibility(View.GONE);
       }
       isOperationClick = false;
    }

    private void onOperationClick(View view){
        int id = view.getId();
       if (view.getId() == R.id.btn_plus || view.getId() == R.id.btn_minus || view.getId() == R.id.btn_multiplication
       || view.getId() == R.id.btn_division){
          x = Double.parseDouble(textView.getText().toString());
          if (view.getId() == R.id.btn_plus){
              historyButton.setVisibility(View.GONE);
              operator = '+';
          } else if (view.getId() == R.id.btn_minus){
              historyButton.setVisibility(View.GONE);
              operator = '-';
          } else if (view.getId() == R.id.btn_multiplication){
              historyButton.setVisibility(View.GONE);
              operator = '*';
          } else if (view.getId() == R.id.btn_division){
              historyButton.setVisibility(View.GONE);
              operator = '/';
          }
       } else if (view.getId() == R.id.btn_equal){
           historyButton.setVisibility(View.VISIBLE);
           y = Double.parseDouble(textView.getText().toString());
           double result = 0;
           switch (operator){
               case '+':
                   result = x + y;
                   break;
               case '-':
                   result = x - y;
                   break;
               case '*':
                   result = x * y;
                   break;
               case '/':
                   if (y != 0){
                       result = x / y;
                   } else {
                       textView.setText("Error");
                       isOperationClick = true;
                       return;
                   }
                   break;
               default:
                   result = y;
                   break;
           }
           textView.setText(String.valueOf(result));
           operator = ' ';
       }

       isOperationClick = true;
    }
}