package com.example.currencyconverter;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.DecimalFormat;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    
    private EditText etAmount;
    private Button btnConvert;
    private TextView tvResult;
    private ListView lvHistory;
    private ArrayList<String> conversionHistory;
    private ArrayAdapter<String> historyAdapter;
    private DecimalFormat df;
    
    private static final double EXCHANGE_RATE = 10.43;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        initializeViews();
        setupAdapter();
        setupClickListener();
        df = new DecimalFormat("#.##");
    }

    private void initializeViews() {
        etAmount = findViewById(R.id.et_amount);
        btnConvert = findViewById(R.id.btn_convert);
        tvResult = findViewById(R.id.tv_result);
        lvHistory = findViewById(R.id.lv_history);
        conversionHistory = new ArrayList<>();
    }

    private void setupAdapter() {
        historyAdapter = new ArrayAdapter<>(this, 
            android.R.layout.simple_list_item_1, conversionHistory);
        lvHistory.setAdapter(historyAdapter);
    }

    private void setupClickListener() {
        btnConvert.setOnClickListener(v -> convertCurrency());
    }

    private void convertCurrency() {
        String input = etAmount.getText().toString().trim();
        
        if (input.isEmpty()) {
            showToast("Please enter an amount");
            return;
        }

        try {
            double euroAmount = Double.parseDouble(input);
            if (euroAmount < 0) {
                showToast("Amount cannot be negative");
                return;
            }
            
            double dirhamAmount = euroAmount * EXCHANGE_RATE;
            String result = df.format(dirhamAmount);
            
            tvResult.setText(result + " MAD");
            
            String historyEntry = df.format(euroAmount) + " EUR → " + result + " MAD";
            conversionHistory.add(0, historyEntry);
            historyAdapter.notifyDataSetChanged();
            
            etAmount.setText("");
            
        } catch (NumberFormatException e) {
            showToast("Invalid number format");
        }
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}