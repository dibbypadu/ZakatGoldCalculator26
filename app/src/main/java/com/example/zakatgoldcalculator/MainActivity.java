package com.example.zakatgoldcalculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etWeight, etValue;
    private RadioGroup rgGoldType;
    private RadioButton rbKeep;
    private Button btnCalculate, btnClear;
    private TextView tvTotalValue, tvPayableValue, tvTotalZakat;

    // Use your exact assignment GitHub repository link here
    private final String GITHUB_URL = "https://github.com/adibisyraff/CrewSync";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind layout views to Java properties
        etWeight = findViewById(R.id.et_weight);
        etValue = findViewById(R.id.et_value);
        rgGoldType = findViewById(R.id.rg_gold_type);
        rbKeep = findViewById(R.id.rb_keep);
        btnCalculate = findViewById(R.id.btn_calculate);
        btnClear = findViewById(R.id.btn_clear);
        tvTotalValue = findViewById(R.id.tv_total_value);
        tvPayableValue = findViewById(R.id.tv_payable_value);
        tvTotalZakat = findViewById(R.id.tv_total_zakat);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateZakat();
            }
        });

        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFields();
            }
        });
    }

    private void calculateZakat() {
        String weightStr = etWeight.getText().toString().trim();
        String valueStr = etValue.getText().toString().trim();

        // Good Design Practice: Input Error Catching
        if (weightStr.isEmpty()) {
            etWeight.setError("Please enter the weight of the gold");
            etWeight.requestFocus();
            return;
        }
        if (valueStr.isEmpty()) {
            etValue.setError("Please enter the current gold value");
            etValue.requestFocus();
            return;
        }

        double weight = Double.parseDouble(weightStr);
        double valuePerGram = Double.parseDouble(valueStr);

        // Computation Steps
        double totalValue = weight * valuePerGram;
        double urufThreshold = rbKeep.isChecked() ? 85.0 : 200.0;

        double weightMinusUruf = weight - urufThreshold;
        double payableValue = 0.0;
        double totalZakat = 0.0;

        if (weightMinusUruf > 0) {
            payableValue = weightMinusUruf * valuePerGram;
            totalZakat = payableValue * 0.025; // 2.5% Zakat calculation
        }

        // Formatted String Display
        tvTotalValue.setText(String.format("Total Gold Value: RM %.2f", totalValue));
        tvPayableValue.setText(String.format("Zakat Payable Value: RM %.2f", payableValue));
        tvTotalZakat.setText(String.format("Total Zakat: RM %.2f", totalZakat));

        Toast.makeText(this, "Calculation Complete!", Toast.LENGTH_SHORT).show();
    }

    private void clearFields() {
        etWeight.setText("");
        etValue.setText("");
        rgGoldType.check(R.id.rb_keep);
        tvTotalValue.setText("Total Gold Value: RM 0.00");
        tvPayableValue.setText("Zakat Payable Value: RM 0.00");
        tvTotalZakat.setText("Total Zakat: RM 0.00");
        Toast.makeText(this, "Fields Cleared", Toast.LENGTH_SHORT).show();
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_share) {
            // Native Share Intent Capability
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Zakat Gold Calculator App");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Check out my assignment project layout here: " + GITHUB_URL);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
            return true;
        } else if (id == R.id.action_about) {
            // Route views to the secondary AboutActivity profile layout
            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}