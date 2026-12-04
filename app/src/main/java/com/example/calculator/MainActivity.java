package com.example.calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

 private TextView tvDisplay;
 private StringBuilder expression = new StringBuilder();

 @Override
 protected void onCreate(Bundle savedInstanceState) {
 super.onCreate(savedInstanceState);
 setContentView(R.layout.activity_main);

 tvDisplay = findViewById(R.id.tvDisplay);

 // Numbers and Dot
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

 // Operators
 findViewById(R.id.btnAdd).setOnClickListener(this);
 findViewById(R.id.btnSub).setOnClickListener(this);
 findViewById(R.id.btnMul).setOnClickListener(this);
 findViewById(R.id.btnDiv).setOnClickListener(this);
 findViewById(R.id.btnLeft).setOnClickListener(this);
 findViewById(R.id.btnRight).setOnClickListener(this);

 // Actions
 findViewById(R.id.btnC).setOnClickListener(this);
 findViewById(R.id.btnEq).setOnClickListener(this);
 }

 @Override
 public void onClick(View v) {
 String text = ((Button) v).getText().toString();

 if (text.equals("C")) {
 expression.setLength(0);
 tvDisplay.setText("0");
 } else if (text.equals("=")) {
 try {
 String expr = expression.toString();
 if (!expr.isEmpty()) {
 double result = evaluateExpression(expr);
 tvDisplay.setText(String.valueOf(result));
 expression.setLength(0);
 expression.append(String.valueOf(result));
 }
 } catch (Exception e) {
 tvDisplay.setText("Error");
 expression.setLength(0);
 }
 } else {
 if (expression.length() == 0 && (text.equals("+") || text.equals("-") || text.equals("*") || text.equals("/"))) {
 return;
 }
 expression.append(text);
 tvDisplay.setText(expression.toString());
 }
 }

 private double evaluateExpression(String expression) {
 // Simple evaluator using ScriptEngine or basic parsing
 // For simplicity, we will use a basic recursive descent or just replace and use a simple logic
 // Since we can't import external libs easily in this snippet without build config, 
 // we will use a very basic approach or rely on Android's built-in capabilities if available.
 // However, standard Android doesn't have a JS engine by default in all versions.
 // Let's implement a basic shunting-yard algorithm or just use a simple regex replacement for basic math.
 
 // To keep it robust without external dependencies, we'll use a simple approach:
 // Replace operators with spaces, split, and calculate? No, precedence matters.
 // Let's use a simple recursive parser for +, -, *, /.
 
 return parseExpression(expression, new int[]{0});
 }

 private double parseExpression(String s, int[] pos) {
 double result = parseTerm(s, pos);
 while (pos[0] < s.length()) {
 char op = s.charAt(pos[0]);
 if (op == '+' || op == '-') {
 pos[0]++;
 double val = parseTerm(s, pos);
 if (op == '+') result += val;
 else result -= val;
 } else {
 break;
 }
 }
 return result;
 }

 private double parseTerm(String s, int[] pos) {
 double result = parseFactor(s, pos);
 while (pos[0] < s.length()) {
 char op = s.charAt(pos[0]);
 if (op == '*' || op == '/') {
 pos[0]++;
 double val = parseFactor(s, pos);
 if (op == '*') result *= val;
 else {
 if (val == 0) throw new ArithmeticException("Division by zero");
 result /= val;
 }
 } else {
 break;
 }
 }
 return result;
 }

 private double parseFactor(String s, int[] pos) {
 if (pos[0] >= s.length()) return 0;
 
 char c = s.charAt(pos[0]);
 if (c == '(') {
 pos[0]++;
 double result = parseExpression(s, pos);
 if (pos[0] < s.length() && s.charAt(pos[0]) == ')') {
 pos[0]++;
 }
 return result;
 } else if (c == '-') {
 pos[0]++;
 return -parseFactor(s, pos);
 } else {
 // Number
 int start = pos[0];
 while (pos[0] < s.length() && (Character.isDigit(s.charAt(pos[0])) || s.charAt(pos[0]) == '.')) {
 pos[0]++;
 }
 return Double.parseDouble(s.substring(start, pos[0]));
 }
 }
}
