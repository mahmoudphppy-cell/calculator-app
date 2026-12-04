package com.mahmoud.calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.app.Activity;
import android.view.View;

public class MainActivity extends Activity implements View.OnClickListener {

 private TextView tvDisplay;
 private String currentInput = "";
 private String operator = "";
 private double firstValue = 0;
 private boolean isNewNumber = true;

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
 findViewById(R.id.btnPercent).setOnClickListener(this);
 findViewById(R.id.btnEq).setOnClickListener(this);
 findViewById(R.id.btnC).setOnClickListener(this);
 findViewById(R.id.btnSign).setOnClickListener(this);
 findViewById(R.id.btnDot).setOnClickListener(this);
 }

 @Override
 public void onClick(View v) {
 String text = ((Button) v).getText().toString();

 switch (text) {
 case "0": case "1": case "2": case "3": case "4":
 case "5": case "6": case "7": case "8": case "9":
 case ".":
 if (isNewNumber) {
 currentInput = "";
 isNewNumber = false;
 }
 if (text.equals(".") && currentInput.contains(".")) return;
 currentInput += text;
 break;

 case "+": case "-": case "×": case "÷": case "%":
 calculate();
 operator = text;
 isNewNumber = true;
 break;

 case "=":
 calculate();
 operator = "";
 isNewNumber = true;
 break;

 case "C":
 currentInput = "";
 operator = "";
 firstValue = 0;
 isNewNumber = true;
 break;

 case "±":
 if (!currentInput.isEmpty()) {
 if (currentInput.startsWith("-")) {
 currentInput = currentInput.substring(1);
 } else {
 currentInput = "-" + currentInput;
 }
 }
 break;

 default:
 return;
 }

 tvDisplay.setText(currentInput.isEmpty() ? "0" : currentInput);
 }

 private void calculate() {
 if (operator.isEmpty() || currentInput.isEmpty()) return;
 double secondValue = Double.parseDouble(currentInput);
 switch (operator) {
 case "+": firstValue += secondValue; break;
 case "-": firstValue -= secondValue; break;
 case "×": firstValue *= secondValue; break;
 case "÷": if (secondValue != 0) firstValue /= secondValue; break;
 case "%": firstValue %= secondValue; break;
 }
 currentInput = String.valueOf(firstValue);
 if (currentInput.endsWith(".0")) {
 currentInput = currentInput.substring(0, currentInput.length() - 2);
 }
 }
}
