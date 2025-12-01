package com.example.calculator;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView display;
    String currentInput = "";
    String operator = "";
    double firstValue = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);

        // Number buttons
        int[] numberButtons = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};

        for (int id : numberButtons) {
            findViewById(id).setOnClickListener(numberClick);
        }

        // Operator buttons
        int[] opButtons = {R.id.btnPlus, R.id.btnMinus, R.id.btnMultiply, R.id.btnDivide};
        for (int id : opButtons) {
            findViewById(id).setOnClickListener(operatorClick);
        }

        // Special buttons
        findViewById(R.id.btnEquals).setOnClickListener(equalsClick);
        findViewById(R.id.btnClear).setOnClickListener(clearClick);
        findViewById(R.id.btnDot).setOnClickListener(dotClick);
        findViewById(R.id.btnDelete).setOnClickListener(deleteClick);
    }

    private View.OnClickListener numberClick = v -> {
        Button b = (Button)v;
        currentInput += b.getText().toString();
        display.setText(currentInput);
    };

    private View.OnClickListener operatorClick = v -> {
        Button b = (Button)v;
        if (!currentInput.isEmpty()) {
            firstValue = Double.parseDouble(currentInput);
            operator = b.getText().toString();
            currentInput = "";
        }
    };

    private View.OnClickListener equalsClick = v -> {
        if (!currentInput.isEmpty() && !operator.isEmpty()) {
            double secondValue = Double.parseDouble(currentInput);
            double result = 0;

            switch (operator) {
                case "+": result = firstValue + secondValue; break;
                case "-": result = firstValue - secondValue; break;
                case "*": result = firstValue * secondValue; break;
                case "/":
                    if(secondValue != 0) result = firstValue / secondValue;
                    else { display.setText("Error"); return; }
                    break;
            }

            display.setText(String.valueOf(result));
            currentInput = "";
            operator = "";
        }
    };

    private View.OnClickListener clearClick = v -> {
        currentInput = "";
        operator = "";
        firstValue = 0;
        display.setText("0");
    };

    private View.OnClickListener dotClick = v -> {
        if(!currentInput.contains(".")) {
            currentInput += ".";
            display.setText(currentInput);
        }
    };

    private View.OnClickListener deleteClick = v -> {
        if(currentInput.length() > 0) {
            currentInput = currentInput.substring(0, currentInput.length() - 1);
            display.setText(currentInput.isEmpty() ? "0" : currentInput);
        }
    };
}
