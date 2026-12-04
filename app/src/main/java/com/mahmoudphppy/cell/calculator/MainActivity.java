package com.mahmoudphppy.cell.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Stack;

public class MainActivity extends AppCompatActivity {

 private TextView tvDisplay;
 private StringBuilder expression = new StringBuilder();
 private boolean isNewNumber = true;

 @Override
 protected void onCreate(Bundle savedInstanceState) {
 super.onCreate(savedInstanceState);
 setContentView(R.layout.activity_main);

 tvDisplay = findViewById(R.id.tvDisplay);

 // Assign click listeners
 assignClick(R.id.btnC, "C");
 assignClick(R.id.btnOpen, "(");
 assignClick(R.id.btnClose, ")");
 assignClick(R.id.btnDiv, "/");
 assignClick(R.id.btn7, "7");
 assignClick(R.id.btn8, "8");
 assignClick(R.id.btn9, "9");
 assignClick(R.id.btnMul, "*");
 assignClick(R.id.btn4, "4");
 assignClick(R.id.btn5, "5");
 assignClick(R.id.btn6, "6");
 assignClick(R.id.btnSub, "-");
 assignClick(R.id.btn1, "1");
 assignClick(R.id.btn2, "2");
 assignClick(R.id.btn3, "3");
 assignClick(R.id.btnAdd, "+");
 assignClick(R.id.btn0, "0");
 assignClick(R.id.btnDot, ".");
 assignClick(R.id.btnEqual, "=");
 }

 private void assignClick(int id, String value) {
 Button btn = findViewById(id);
 if (btn != null) {
 btn.setOnClickListener(v -> handleInput(value));
 }
 }

 private void handleInput(String input) {
 if (input.equals("C")) {
 expression.setLength(0);
 isNewNumber = true;
 tvDisplay.setText("0");
 return;
 }

 if (input.equals("=")) {
 try {
 String result = evaluate(expression.toString());
 tvDisplay.setText(result);
 expression.setLength(0);
 expression.append(result);
 isNewNumber = true;
 } catch (Exception e) {
 tvDisplay.setText("Error");
 expression.setLength(0);
 isNewNumber = true;
 }
 return;
 }

 // Handle numbers and operators
 if (isNewNumber && (input.equals("+") || input.equals("-") || input.equals("*") || input.equals("/"))) {
 // Do nothing if operator is at start
 return;
 }

 expression.append(input);
 isNewNumber = false;
 tvDisplay.setText(expression.toString());
 }

 private String evaluate(String expression) {
 // Using a simple stack-based evaluator for basic arithmetic
 // Note: This is a simplified evaluator. For complex cases, consider a library.
 // Here we implement basic precedence for +, -, *, /

 // Replace variables if any (none here)
 String expr = expression.toString();

 // Tokenize
 java.util.List<String> tokens = new java.util.ArrayList<>();
 java.util.Scanner scanner = new java.util.Scanner(expr);
 scanner.useDelimiter("(?=[-+*/()])|(?<=[-+*/()])");
 while (scanner.hasNext()) {
 tokens.add(scanner.next());
 }

 // Convert to RPN (Shunting-yard algorithm)
 java.util.List<String> rpn = new java.util.ArrayList<>();
 Stack<String> ops = new Stack<>();

 for (String token : tokens) {
 if (isNumber(token)) {
 rpn.add(token);
 } else if (token.equals("(")) {
 ops.push(token);
 } else if (token.equals(")")) {
 while (!ops.isEmpty() && !ops.peek().equals("(")) {
 rpn.add(ops.pop());
 }
 if (!ops.isEmpty()) ops.pop(); // Pop the (
 } else {
 while (!ops.isEmpty() && precedence(ops.peek()) >= precedence(token)) {
 rpn.add(ops.pop());
 }
 ops.push(token);
 }
 }

 while (!ops.isEmpty()) {
 rpn.add(ops.pop());
 }

 // Evaluate RPN
 Stack<Double> stack = new Stack<>();
 for (String token : rpn) {
 if (isNumber(token)) {
 stack.push(Double.parseDouble(token));
 } else {
 double b = stack.pop();
 double a = stack.pop();
 switch (token) {
 case "+": stack.push(a + b); break;
 case "-": stack.push(a - b); break;
 case "*": stack.push(a * b); break;
 case "/": stack.push(a / b); break;
 }
 }
 }

 double result = stack.pop();
 // Format to remove trailing zeros
 if (result == (long) result)
 return String.valueOf((long) result);
 else
 return String.valueOf(result);
 }

 private boolean isNumber(String token) {
 try {
 Double.parseDouble(token);
 return true;
 } catch (NumberFormatException e) {
 return false;
 }
 }

 private int precedence(String op) {
 if (op.equals("+") || op.equals("-")) return 1;
 if (op.equals("*") || op.equals("/")) return 2;
 return 0;
 }
}
