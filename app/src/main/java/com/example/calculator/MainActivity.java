package com.example.calculator;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {

 private TextView tvDisplay;
 private StringBuilder expression = new StringBuilder();

 @Override
 protected void onCreate(Bundle savedInstanceState) {
 super.onCreate(savedInstanceState);
 setContentView(R.layout.activity_main);

 tvDisplay = findViewById(R.id.tvDisplay);

 // إضافة المستمع للأزرار
 Button[] buttons = findViewById(R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
 R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9,
 R.id.btnAdd, R.id.btnSub, R.id.btnMul, R.id.btnDiv,
 R.id.btnDot, R.id.btnOpen, R.id.btnClose, R.id.btnEq);

 for (Button btn : buttons) {
 btn.setOnClickListener(v -> onButtonClick(btn));
 }

 findViewById(R.id.btnEq).setOnClickListener(v -> {
 String result = evaluateExpression(expression.toString());
 tvDisplay.setText(result);
 expression.setLength(0);
 expression.append(result);
 });
 }

 private void onButtonClick(View v) {
 String text = ((Button) v).getText().toString();
 if (text.equals("=")) {
 String result = evaluateExpression(expression.toString());
 tvDisplay.setText(result);
 expression.setLength(0);
 expression.append(result);
 } else if (text.equals("C")) {
 tvDisplay.setText("0");
 expression.setLength(0);
 } else {
 expression.append(text);
 tvDisplay.append(text);
 }
 }

 private String evaluateExpression(String expr) {
 if (expr.isEmpty()) return "0";
 try {
 return String.valueOf(new javax.script.ScriptEngineManager().getEngineByName("nashorn").eval(expr));
 } catch (Exception e) {
 return "خطأ";
 }
 }
}