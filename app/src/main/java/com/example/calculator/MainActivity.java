package com.example.calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Stack;

public class MainActivity extends AppCompatActivity {

 private TextView tvDisplay;
 private String currentInput = "0";
 private String operator = "";
 private double firstValue = 0;
 private boolean isNewInput = true;

 @Override
 protected void onCreate(Bundle savedInstanceState) {
 super.onCreate(savedInstanceState);
 setContentView(R.layout.activity_main);

 tvDisplay = findViewById(R.id.tvDisplay);

 // Number buttons
 setNumberButton(R.id.btn0, "0");
 setNumberButton(R.id.btn1, "1");
 setNumberButton(R.id.btn2, "2");
 setNumberButton(R.id.btn3, "3");
 setNumberButton(R.id.btn4, "4");
 setNumberButton(R.id.btn5, "5");
 setNumberButton(R.id.btn6, "6");
 setNumberButton(R.id.btn7, "7");
 setNumberButton(R.id.btn8, "8");
 setNumberButton(R.id.btn9, "9");

 // Dot
 findViewById(R.id.btnDot).setOnClickListener(v -> appendDot());

 // Operators
 findViewById(R.id.btnAdd).setOnClickListener(v -> handleOperator("+"));
 findViewById(R.id.btnSub).setOnClickListener(v -> handleOperator("-"));
 findViewById(R.id.btnMul).setOnClickListener(v -> handleOperator("*"));
 findViewById(R.id.btnDiv).setOnClickListener(v -> handleOperator("/"));

 // Equals
 findViewById(R.id.btnEq).setOnClickListener(v -> calculate());

 // Clear
 findViewById(R.id.btnC).setOnClickListener(v -> clear());

 // Sign
 findViewById(R.id.btnSign).setOnClickListener(v -> toggleSign());

 // Percent
 findViewById(R.id.btnPercent).setOnClickListener(v -> handlePercent());
 }

 private void setNumberButton(int id, String digit) {
 findViewById(id).setOnClickListener(v -> {
 if (isNewInput) {
 currentInput = digit;
 isNewInput = false;
 } else {
 currentInput += digit;
 }
 updateDisplay();
 });
 }

 private void appendDot() {
 if (isNewInput) {
 currentInput = "0.";
 isNewInput = false;
 } else if (!currentInput.contains(".")) {
 currentInput += ".";
 }
 updateDisplay();
 }

 private void handleOperator(String op) {
 if (operator != "") {
 calculate();
 }
 firstValue = Double.parseDouble(currentInput);
 operator = op;
 isNewInput = true;
 }

 private void calculate() {
 if (operator == "" || isNewInput) return;

 double secondValue = Double.parseDouble(currentInput);
 double result = 0;

 switch (operator) {
 case "+": result = firstValue + secondValue; break;
 case "-": result = firstValue - secondValue; break;
 case "*": result = firstValue * secondValue; break;
 case "/":
 if (secondValue == 0) {
 Toast.makeText(this, "القسمة على صفر", Toast.LENGTH_SHORT).show();
 clear();
 return;
 }
 result = firstValue / secondValue;
 break;
 }

 currentInput = formatResult(result);
 operator = "";
 isNewInput = true;
 updateDisplay();
 }

 private void clear() {
 currentInput = "0";
 operator = "";
 firstValue = 0;
 isNewInput = true;
 updateDisplay();
 }

 private void toggleSign() {
 if (!currentInput.equals("0")) {
 if (currentInput.startsWith("-")) {
 currentInput = currentInput.substring(1);
 } else {
 currentInput = "-" + currentInput;
 }
 updateDisplay();
 }
 }

 private void handlePercent() {
 double value = Double.parseDouble(currentInput);
 currentInput = formatResult(value / 100);
 updateDisplay();
 }

 private String formatResult(double value) {
 if (value == (long) value) {
 return String.valueOf((long) value);
 } else {
 return String.valueOf(value);
 }
 }

 private void updateDisplay() {
 tvDisplay.setText(currentInput);
 }
}
