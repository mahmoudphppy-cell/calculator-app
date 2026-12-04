package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.GridLayout;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

 private TextView tvResult;
 private List<Button> numberButtons = new ArrayList<>();
 private List<Button> operatorButtons = new ArrayList<>();
 private String currentInput = "0";
 private String operator = "+";
 private boolean startNewInput = true;

 @Override
 protected void onCreate(Bundle savedInstanceState) {
 super.onCreate(savedInstanceState);
 setContentView(R.layout.activity_main);

 tvResult = findViewById(R.id.tvResult);
 updateDisplay();

 // Initialize number buttons
 for (int i = 0; i < 10; i++) {
 Button btn = findViewById(getButtonId(i));
 if (btn != null) {
 numberButtons.add(btn);
 }
 }

 // Initialize operator buttons
 Button btnAdd = findViewById(R.id.btnAdd);
 Button btnSubtract = findViewById(R.id.btnSubtract);
 Button btnMultiply = findViewById(R.id.btnMultiply);
 Button btnDivide = findViewById(R.id.btnDivide);

 if (btnAdd != null) operatorButtons.add(btnAdd);
 if (btnSubtract != null) operatorButtons.add(btnSubtract);
 if (btnMultiply != null) operatorButtons.add(btnMultiply);
 if (btnDivide != null) operatorButtons.add(btnDivide);

 // Set click listeners for number buttons
 for (Button btn : numberButtons) {
 btn.setOnClickListener(v -> {
 String text = ((Button) v).getText().toString();
 if (startNewInput) {
 currentInput = text;
 startNewInput = false;
 } else {
 currentInput += text;
 }
 updateDisplay();
 });
 }

 // Set click listeners for operator buttons
 for (Button btn : operatorButtons) {
 btn.setOnClickListener(v -> {
 operator = ((Button) v).getText().toString();
 startNewInput = true;
 });
 }

 // Clear button
 Button btnClear = findViewById(R.id.btnClear);
 if (btnClear != null) {
 btnClear.setOnClickListener(v -> {
 currentInput = "0";
 operator = "+";
 startNewInput = true;
 updateDisplay();
 });
 }

 // Equals button
 Button btnEquals = findViewById(R.id.btnEquals);
 if (btnEquals != null) {
 btnEquals.setOnClickListener(v -> {
 try {
 double result = calculate(currentInput, operator, currentInput);
 currentInput = String.valueOf(result);
 startNewInput = true;
 updateDisplay();
 } catch (Exception e) {
 currentInput = "Error";
 updateDisplay();
 }
 });
 }
 }

 private int getButtonId(int number) {
 return getResources().getIdentifier("btn" + number, "id", getPackageName());
 }

 private double calculate(String operand1, String operator, String operand2) {
 double num1 = Double.parseDouble(operand1);
 double num2 = Double.parseDouble(operand2);

 switch (operator) {
 case "+": return num1 + num2;
 case "-": return num1 - num2;
 case "*": return num1 * num2;
 case "/":
 if (num2 == 0) {
 return 0; // Handle division by zero
 } else {
 return num1 / num2;
 }
 default: return num2;
 }
 }

 private void updateDisplay() {
 tvResult.setText(currentInput);
 }
}