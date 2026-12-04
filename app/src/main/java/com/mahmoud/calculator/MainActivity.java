package com.mahmoud.calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.regex.Pattern;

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

 // Numbers and Dot
 setupNumberButton(R.id.btn0, "0");
 setupNumberButton(R.id.btn1, "1");
 setupNumberButton(R.id.btn2, "2");
 setupNumberButton(R.id.btn3, "3");
 setupNumberButton(R.id.btn4, "4");
 setupNumberButton(R.id.btn5, "5");
 setupNumberButton(R.id.btn6, "6");
 setupNumberButton(R.id.btn7, "7");
 setupNumberButton(R.id.btn8, "8");
 setupNumberButton(R.id.btn9, "9");
 setupNumberButton(R.id.btnDot, ".");

 // Operators
 findViewById(R.id.btnAdd).setOnClickListener(v -> handleOperator("+"));
 findViewById(R.id.btnSub).setOnClickListener(v -> handleOperator("-"));
 findViewById(R.id.btnMul).setOnClickListener(v -> handleOperator("*"));
 findViewById(R.id.btnDiv).setOnClickListener(v -> handleOperator("/"));
 findViewById(R.id.btnPercent).setOnClickListener(v -> handleOperator("%"));

 // Equals
 findViewById(R.id.btnEq).setOnClickListener(v -> calculateResult());

 // Clear
 findViewById(R.id.btnC).setOnClickListener(v -> clearAll());

 // Sign
 findViewById(R.id.btnSign).setOnClickListener(v -> toggleSign());
 }

 private void setupNumberButton(int id, String value) {
 Button btn = findViewById(id);
 btn.setOnClickListener(v -> {
 if (isNewInput) {
 currentInput = "";
 isNewInput = false;
 }
 if (value.equals(".") && currentInput.contains(".")) return;
 currentInput += value;
 updateDisplay();
 });
 }

 private void handleOperator(String op) {
 if (currentInput.isEmpty()) return;

 if (!operator.isEmpty() && !isNewInput) {
 calculateResult();
 }

 firstValue = Double.parseDouble(currentInput);
 operator = op;
 isNewInput = true;
 }

 private void calculateResult() {
 if (operator.isEmpty()) return;

 double secondValue = Double.parseDouble(currentInput);
 double result = 0;

 switch (operator) {
 case "+": result = firstValue + secondValue; break;
 case "-": result = firstValue - secondValue; break;
 case "*": result = firstValue * secondValue; break;
 case "/":
 if (secondValue == 0) {
 Toast.makeText(this, "القسمة على صفر", Toast.LENGTH_SHORT).show();
 clearAll();
 return;
 }
 result = firstValue / secondValue;
 break;
 case "%": result = firstValue % secondValue; break;
 }

 // Format result to remove unnecessary decimals
 String resultStr = String.valueOf(result);
 if (resultStr.endsWith(".0")) {
 resultStr = resultStr.substring(0, resultStr.length() - 2);
 }

 currentInput = resultStr;
 operator = "";
 isNewInput = true;
 updateDisplay();
 }

 private void clearAll() {
 currentInput = "0";
 operator = "";
 firstValue = 0;
 isNewInput = true;
 updateDisplay();
 }

 private void toggleSign() {
 if (currentInput.equals("0")) return;
 if (currentInput.startsWith("-")) {
 currentInput = currentInput.substring(1);
 } else {
 currentInput = "-" + currentInput;
 }
 updateDisplay();
 }

 private void updateDisplay() {
 tvDisplay.setText(currentInput);
 }
}
