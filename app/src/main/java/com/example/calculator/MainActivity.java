package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.regex.Pattern;

public class MainActivity extends AppCompatActivity {

 private EditText inputExpression;
 private Button btnCalculate;
 private TextView tvResult;

 @Override
 protected void onCreate(Bundle savedInstanceState) {
 super.onCreate(savedInstanceState);
 setContentView(R.layout.activity_main);

 inputExpression = findViewById(R.id.inputExpression);
 btnCalculate = findViewById(R.id.btnCalculate);
 tvResult = findViewById(R.id.tvResult);

 btnCalculate.setOnClickListener(new View.OnClickListener() {
 @Override
 public void onClick(View v) {
 String expression = inputExpression.getText().toString().trim();
 if (expression.isEmpty()) {
 Toast.makeText(MainActivity.this, "الرجاء إدخال معادلة", Toast.LENGTH_SHORT).show();
 return;
 }

 try {
 double result = evaluateExpression(expression);
 tvResult.setText("النتيجة: " + result);
 } catch (Exception e) {
 tvResult.setText("خطأ في المعادلة");
 Toast.makeText(MainActivity.this, "خطأ في المعادلة", Toast.LENGTH_SHORT).show();
 }
 }
 });
 }

 private double evaluateExpression(String expression) {
 // Simple parser for basic arithmetic
 // This is a placeholder implementation
 return 0.0;
 }
}