package com.example.calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONObject;
import org.json.JSONArray;
import java.util.Stack;

public class MainActivity extends AppCompatActivity {

 private TextView tvDisplay;
 private StringBuilder expression = new StringBuilder();

 @Override
 protected void onCreate(Bundle savedInstanceState) {
 super.onCreate(savedInstanceState);
 setContentView(R.layout.activity_main);

 tvDisplay = findViewById(R.id.tvDisplay);

 Button.OnClickListener listener = v -> {
 Button b = (Button) v;
 String text = b.getText().toString();
 handleInput(text);
 };

 findViewById(R.id.btn0).setOnClickListener(listener);
 findViewById(R.id.btn1).setOnClickListener(listener);
 findViewById(R.id.btn2).setOnClickListener(listener);
 findViewById(R.id.btn3).setOnClickListener(listener);
 findViewById(R.id.btn4).setOnClickListener(listener);
 findViewById(R.id.btn5).setOnClickListener(listener);
 findViewById(R.id.btn6).setOnClickListener(listener);
 findViewById(R.id.btn7).setOnClickListener(listener);
 findViewById(R.id.btn8).setOnClickListener(listener);
 findViewById(R.id.btn9).setOnClickListener(listener);
 findViewById(R.id.btnAdd).setOnClickListener(listener);
 findViewById(R.id.btnSub).setOnClickListener(listener);
 findViewById(R.id.btnMul).setOnClickListener(listener);
 findViewById(R.id.btnDiv).setOnClickListener(listener);
 findViewById(R.id.btnDot).setOnClickListener(listener);
 findViewById(R.id.btnOpen).setOnClickListener(listener);
 findViewById(R.id.btnClose).setOnClickListener(listener);
 findViewById(R.id.btnC).setOnClickListener(v -> clear());
 findViewById(R.id.btnEq).setOnClickListener(v -> calculate());
 }

 private void handleInput(String s) {
 if (s.equals("C")) return;
 expression.append(s);
 tvDisplay.setText(expression.toString());
 }

 private void clear() {
 expression.setLength(0);
 tvDisplay.setText("0");
 }

 private void calculate() {
 String expr = expression.toString();
 if (expr.isEmpty()) return;
 try {
 double result = evaluate(expr);
 tvDisplay.setText(String.valueOf(result));
 expression.setLength(0);
 expression.append(String.valueOf(result));
 } catch (Exception e) {
 Toast.makeText(this, "خطأ في المعادلة", Toast.LENGTH_SHORT).show();
 clear();
 }
 }

 private double evaluate(String s) throws Exception {
 Stack<Double> numbers = new Stack<>();
 Stack<Character> ops = new Stack<>();
 for (int i = 0; i < s.length(); i++) {
 char c = s.charAt(i);
 if (Character.isDigit(c) || c == '.') {
 numbers.push(Double.parseDouble(getNumber(s, i)));
 while (i < s.length() && (Character.isDigit(s.charAt(i)) || s.charAt(i) == '.')) i++;
 i--;
 } else if (c == '(') {
 ops.push(c);
 } else if (c == ')') {
 while (!ops.isEmpty() && ops.peek() != '(') {
 numbers.push(applyOp(ops.pop(), numbers.pop(), numbers.pop()));
 }
 ops.pop();
 } else if (c == '+' || c == '-' || c == '*' || c == '/') {
 while (!ops.isEmpty() && hasPrecedence(c, ops.peek())) {
 numbers.push(applyOp(ops.pop(), numbers.pop(), numbers.pop()));
 }
 ops.push(c);
 }
 }
 while (!ops.isEmpty()) {
 numbers.push(applyOp(ops.pop(), numbers.pop(), numbers.pop()));
 }
 return numbers.pop();
 }

 private String getNumber(String s, int start) {
 StringBuilder sb = new StringBuilder();
 for (int i = start; i < s.length(); i++) {
 char c = s.charAt(i);
 if (Character.isDigit(c) || c == '.') sb.append(c);
 else break;
 }
 return sb.toString();
 }

 private boolean hasPrecedence(char op1, char op2) {
 if (op2 == '(' || op2 == ')') return false;
 if ((op1 == '*' || op1 == '/') && (op2 == '+' || op2 == '-')) return false;
 return true;
 }

 private double applyOp(char op, double b, double a) {
 switch (op) {
 case '+': return a + b;
 case '-': return a - b;
 case '*': return a * b;
 case '/': return a / b;
 }
 return 0;
 }
}
