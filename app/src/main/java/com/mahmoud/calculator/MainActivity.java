package com.mahmoud.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

 private TextView tvDisplay;
 private StringBuilder input = new StringBuilder();

 @Override
 protected void onCreate(Bundle savedInstanceState) {
 super.onCreate(savedInstanceState);
 setContentView(R.layout.activity_main);

 tvDisplay = findViewById(R.id.tvDisplay);

 findViewById(R.id.btn0).setOnClickListener(this);
 findViewById(R.id.btn1).setOnClickListener(this);
 findViewById(R.id.btn2).setOnClickListener(this);
 findViewById(R.id.btn3).setOnClickListener(this);
 findViewById(R.id.btn4).setOnClickListener(this);
 findViewById(R.id.btn5).setOnClickListener(this);
 findViewById(R.id.btn6).setOnClickListener(this);
 findViewById(R.id.btn7).setOnClickListener(this);
 findViewById(R.id.btn8).setOnClickListener(this);
 findViewById(R.id.btn9).setOnClickListener(this);
 findViewById(R.id.btnDot).setOnClickListener(this);

 findViewById(R.id.btnAdd).setOnClickListener(this);
 findViewById(R.id.btnSub).setOnClickListener(this);
 findViewById(R.id.btnMul).setOnClickListener(this);
 findViewById(R.id.btnDiv).setOnClickListener(this);

 findViewById(R.id.btnEq).setOnClickListener(this);
 findViewById(R.id.btnC).setOnClickListener(this);
 findViewById(R.id.btnBack).setOnClickListener(this);
 }

 @Override
 public void onClick(View v) {
 int id = v.getId();
 if (id >= R.id.btn0 && id <= R.id.btn9) {
 input.append(id - R.id.btn0);
 } else if (id == R.id.btnDot) {
 input.append(".");
 } else if (id == R.id.btnAdd) {
 input.append("+");
 } else if (id == R.id.btnSub) {
 input.append("-");
 } else if (id == R.id.btnMul) {
 input.append("*");
 } else if (id == R.id.btnDiv) {
 input.append("/");
 } else if (id == R.id.btnEq) {
 try {
 String expression = input.toString();
 double result = evaluate(expression);
 tvDisplay.setText(String.valueOf((long) result));
 input.setLength(0);
 input.append(result);
 } catch (Exception e) {
 tvDisplay.setText("Error");
 input.setLength(0);
 }
 } else if (id == R.id.btnC) {
 input.setLength(0);
 tvDisplay.setText("0");
 } else if (id == R.id.btnBack) {
 if (input.length() > 0) {
 input.deleteCharAt(input.length() - 1);
 tvDisplay.setText(input.length() == 0 ? "0" : input.toString());
 }
 }
 }

 private double evaluate(String expression) {
 // Simple evaluator for single operation
 String[] parts = expression.split("[+\\-*/]");
 if (parts.length != 2) return 0;
 double a = Double.parseDouble(parts[0]);
 double b = Double.parseDouble(parts[1]);
 char op = expression.charAt(parts[0].length());
 if (op == '+') return a + b;
 if (op == '-') return a - b;
 if (op == '*') return a * b;
 if (op == '/') return a / b;
 return 0;
 }
}