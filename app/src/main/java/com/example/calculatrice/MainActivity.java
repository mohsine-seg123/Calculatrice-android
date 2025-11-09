package com.example.calculatrice;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class MainActivity extends AppCompatActivity {

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        TextView tvView = findViewById(R.id.tvView);
        TextView resultsValue=findViewById(R.id.textTitle);


        Button btnCOS = findViewById(R.id.btnCos);
        Button btnSIN = findViewById(R.id.btnSin);
         Button btnSQRT = findViewById(R.id.btn13);
        Button btnCARE= findViewById(R.id.btn14);

        Button btnAC = findViewById(R.id.AC);
        Button btnC = findViewById(R.id.C);
        Button btnArcG = findViewById(R.id.Gauche);
        Button btnArcD = findViewById(R.id.Droit);

        Button btn0 = findViewById(R.id.btn0);
        Button btn1 = findViewById(R.id.btn1);
        Button btn2 = findViewById(R.id.btn2);
        Button btn3 = findViewById(R.id.btn3);
        Button btn4 = findViewById(R.id.btn4);
        Button btn5 = findViewById(R.id.btn5);
        Button btn6 = findViewById(R.id.btn6);
        Button btn7 = findViewById(R.id.btn7);
        Button btn8 = findViewById(R.id.btn8);
        Button btn9 = findViewById(R.id.btn9);

        Button btnPOINT = findViewById(R.id.btnPoint);
        Button plus = findViewById(R.id.plus);
        Button minus = findViewById(R.id.minus);
        Button multiply = findViewById(R.id.multiply);
        Button btnDevice = findViewById(R.id.Devise);
        Button btnEqual = findViewById(R.id.btnEqual);

        btnAC.setOnClickListener(v -> {
            tvView.setText("0");
            resultsValue.setText("0");
        });


        btnC.setOnClickListener(v -> {
            String val = tvView.getText().toString();
            if (!val.isEmpty()) {
                val = val.substring(0, val.length() - 1);
                tvView.setText(val);
            }else{
                tvView.setText("0");
            }
        });


        btnArcD.setOnClickListener(v ->
                tvView.setText(tvView.getText().toString() + "(")
        );
        btnArcG.setOnClickListener(v ->
                tvView.setText(tvView.getText().toString() + ")")
        );


        btn0.setOnClickListener(v -> {
            String current = tvView.getText().toString();
            tvView.setText(current.equals("0") ? "0" : current + "0");
        });

        btn1.setOnClickListener(v -> {
            String current = tvView.getText().toString();
            tvView.setText(current.equals("0") ? "1" : current + "1");
        });

        btn2.setOnClickListener(v -> {
            String current = tvView.getText().toString();
            tvView.setText(current.equals("0") ? "2" : current + "2");
        });

        btn3.setOnClickListener(v -> {
            String current = tvView.getText().toString();
            tvView.setText(current.equals("0") ? "3" : current + "3");
        });

        btn4.setOnClickListener(v -> {
            String current = tvView.getText().toString();
            tvView.setText(current.equals("0") ? "4" : current + "4");
        });

        btn5.setOnClickListener(v -> {
            String current = tvView.getText().toString();
            tvView.setText(current.equals("0") ? "5" : current + "5");
        });

        btn6.setOnClickListener(v -> {
            String current = tvView.getText().toString();
            tvView.setText(current.equals("0") ? "6" : current + "6");
        });

        btn7.setOnClickListener(v -> {
            String current = tvView.getText().toString();
            tvView.setText(current.equals("0") ? "7" : current + "7");
        });

        btn8.setOnClickListener(v -> {
            String current = tvView.getText().toString();
            tvView.setText(current.equals("0") ? "8" : current + "8");
        });

        btn9.setOnClickListener(v -> {
            String current = tvView.getText().toString();
            tvView.setText(current.equals("0") ? "9" : current + "9");
        });

        plus.setOnClickListener(v -> tvView.setText(tvView.getText().toString() + "+"));
        minus.setOnClickListener(v -> tvView.setText(tvView.getText().toString() + "-"));
        multiply.setOnClickListener(v -> tvView.setText(tvView.getText().toString() + "×"));
        btnDevice.setOnClickListener(v -> tvView.setText(tvView.getText().toString() + "÷"));
        btnPOINT.setOnClickListener(v -> tvView.setText(tvView.getText().toString() + "."));

        btnCOS.setOnClickListener(v->{
            tvView.setText(tvView.getText().toString() + "cos(");
        });

        btnSIN.setOnClickListener(v->{
            tvView.setText(tvView.getText().toString() + "sin(");
        });

        btnSQRT.setOnClickListener(v->{
            tvView.setText(tvView.getText().toString() + "sqrt(");
        });

        btnCARE.setOnClickListener(v->{
            tvView.setText(tvView.getText().toString() + "^2");
        });

        btnEqual.setOnClickListener(v -> {
            String expressionStr = tvView.getText().toString();
            expressionStr = expressionStr.replace("COS", "cos")
                    .replace("SIN", "sin")
                    .replace("×", "*")
                    .replace("÷", "/");


            try {
                Expression e = new ExpressionBuilder(expressionStr).build();
                double result = e.evaluate();

                if (result == (long) result) {
                    resultsValue.setText(String.valueOf((long) result));
                } else {
                    resultsValue.setText(String.valueOf(result));
                }

            } catch (Exception ex) {
                tvView.setText("Error");
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_calc, menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        LinearLayout linearLayout = findViewById(R.id.main);

        if (id == R.id.menu_history) {
            Snackbar.make(linearLayout, "Historique cliqué", Snackbar.LENGTH_LONG).show();
            return true;
        }
        else if (id == R.id.menu_settings) {
            Snackbar.make(linearLayout, "Paramètres cliqué", Snackbar.LENGTH_LONG).show();
            return true;
        }
        else if (id == R.id.menu_about) {
            Snackbar.make(linearLayout, "À propos cliqué", Snackbar.LENGTH_LONG).show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }


}
