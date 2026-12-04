package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

 private TextView display;
 private String currentInput = "";
 private boolean operatorPressed = false;
 private double firstValue = 0;
 private char operator = 0;

 @Override
 protected void onCreate(Bundle savedInstanceState) {
 super.onCreate(savedInstanceState);
 setContentView(R.layout.activity_main);

 display = findViewById(R.id.tvDisplay);

 // Helper to set click listeners
 setClickListeners();
 }

 private void setClickListeners() {
 String[] ids = {"btnC", "btn0", "btn1", "btn2", "btn3", "btn4", "btn5", "btn6", "btn7", "btn8", "btn9", "btnDot", "btnPlus", "btnMinus", "btnMultiply", "btnDivide", "btnOpenParen", "btnCloseParen", "btnEqual"};
 String[] texts = {"C", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ".", "+", "-", "*", "/", "(", ")", "="};

 for (int i = 0; i < ids.length; i++) {
 Button btn = findViewById(getResources().getIdentifier(ids[i], "id", getPackageName()));
 if (btn != null) {
 final String text = texts[i];
 btn.setOnClickListener(new View.OnClickListener() {
 @Override
 public void onClick(View v) {
 handleInput(text);
 }
 });
 }
 }
 }

 private void handleInput(String text) {
 switch (text) {
 case "C":
 currentInput = "";
 firstValue = 0;
 operator = 0;
 operatorPressed = false;
 display.setText("0");
 break;
 case "=":
 calculate();
 break;
 case "+":
 case "-":
 case "*":
 case "/":
 if (!currentInput.isEmpty()) {
 if (operatorPressed) {
 // Change operator
 operator = text.charAt(0);
 } else {
 if (firstValue == 0) {
 firstValue = Double.parseDouble(currentInput);
 } else {
 calculate();
 }
 operator = text.charAt(0);
 operatorPressed = true;
 currentInput = "";
 }
 }
 break;
 case "(":
 case ")":
 // Simple parenthesis support: just append for now, full parser is complex
 // For this simple version, we will just append
 currentInput += text;
 display.setText(currentInput);
 break;
 default:
 if (operatorPressed) {
 currentInput = text;
 operatorPressed = false;
 } else {
 currentInput += text;
 }
 display.setText(currentInput);
 break;
 }
 }

 private void calculate() {
 if (currentInput.isEmpty()) return;

 double secondValue = 0;
 try {
 // If it's a simple number
 secondValue = Double.parseDouble(currentInput);
 } catch (NumberFormatException e) {
 // If it contains parentheses or complex math, we need a parser
 // For this simple app, let's try to evaluate simple expressions
 // We will replace the current input with the result of a simple eval
 // Note: A full calculator needs a proper expression parser.
 // Here we implement basic binary operation for simplicity.
 // If the user types "5+5", we handle it in the operator flow.
 // If they type complex stuff, we might need a library.
 // Let's stick to binary operations for now to keep it bug-free.
 // If currentInput has operators, we parse it.
 if (currentInput.contains("+")) {
 String[] parts = currentInput.split("\\+");
 if (parts.length == 2) {
 secondValue = Double.parseDouble(parts[1]);
 operator = '+';
 firstValue = Double.parseDouble(parts[0]);
 } else {
 display.setText("Error");
 return;
 }
 } else if (currentInput.contains("-")) {
 String[] parts = currentInput.split("\\-");
 if (parts.length == 2) {
 secondValue = Double.parseDouble(parts[1]);
 operator = '-';
 firstValue = Double.parseDouble(parts[0]);
 } else {
 display.setText("Error");
 return;
 }
 } else if (currentInput.contains("*")) {
 String[] parts = currentInput.split("\\*");
 if (parts.length == 2) {
 secondValue = Double.parseDouble(parts[1]);
 operator = '*';
 firstValue = Double.parseDouble(parts[0]);
 } else {
 display.setText("Error");
 return;
 }
 } else if (currentInput.contains("/")) {
 String[] parts = currentInput.split("\\/");
 if (parts.length == 2) {
 secondValue = Double.parseDouble(parts[1]);
 operator = '/';
 firstValue = Double.parseDouble(parts[0]);
 } else {
 display.setText("Error");
 return;
 }
 } else {
 display.setText(currentInput);
 return;
 }
 }

 double result = 0;
 switch (operator) {
 case '+':
 result = firstValue + secondValue;
 break;
 case '-':
 result = firstValue - secondValue;
 break;
 case '*':
 result = firstValue * secondValue;
 break;
 case '/':
 if (secondValue == 0) {
 display.setText("Error");
 return;
 }
 result = firstValue / secondValue;
 break;
 }

 // Format result to remove trailing zeros
 String resultStr = String.valueOf(result);
 if (resultStr.endsWith(".0")) {
 resultStr = resultStr.substring(0, resultStr.length() - 2);
 }
 
 display.setText(resultStr);
 currentInput = resultStr;
 operatorPressed = false;
 }
}
