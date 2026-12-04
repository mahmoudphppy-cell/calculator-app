package com.mahmoud.calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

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
 findViewById(R.id.btnAdd).setOnClickListener(this);
 findViewById(R.id.btnSub).setOnClickListener(this);
 findViewById(R.id.btnMul).setOnClickListener(this);
 findViewById(R.id.btnDiv).setOnClickListener(this);
 findViewById(R.id.btnEq).setOnClickListener(this);
 findViewById(R.id.btnC).setOnClickListener(this);
 findViewById(R.id.btnDot).setOnClickListener(this);
 }

 @Override
 public void onClick(View v) {
 int id = v.getId();
 if (id == R.id.btnC) {
 currentInput = "0";
 operator = "";
 firstValue = 0;
 isNewInput = true;
 } else if (id == R.id.btnEq) {
 calculate();
 } else if (id == R.id.btnAdd || id == R.id.btnSub || id == R.id.btnMul || id == R.id.btnDiv) {
 if (!operator.isEmpty() && !isNewInput) {
 calculate();
 }
 firstValue = Double.parseDouble(currentInput);
 operator = v.getTag().toString();
 isNewInput = true;
 } else if (id == R.id.btnDot) {
 if (!currentInput.contains(".")) {
 currentInput += ".";
 }
 } else {
 if (isNewInput) {
 currentInput = "";
 isNewInput = false;
 }
 currentInput += ((Button) v).getText().toString();
 }
 updateDisplay();
 }

 private void calculate() {
 if (operator.isEmpty()) return;
 double secondValue = Double.parseDouble(currentInput);
 double result = 0;
 switch (operator) {
 case "+": result = firstValue + secondValue; break;
 case "-": result = firstValue - secondValue; break;
 case "*": result = firstValue * secondValue; break;
 case "/": result = firstValue / secondValue; break;
 }
 currentInput = String.valueOf(result);
 operator = "";
 isNewInput = true;
 }

 private void updateDisplay() {
 tvDisplay.setText(currentInput);
 }
}
