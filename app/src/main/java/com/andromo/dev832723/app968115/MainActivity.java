package com.andromo.dev832723.app968115;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextBottleSize, editTextTargetLiters;
    private AppCompatButton btnCalcBottles, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextBottleSize = findViewById(R.id.editTextBottleSize);
        editTextTargetLiters = findViewById(R.id.editTextTargetLiters);
        btnCalcBottles = findViewById(R.id.btnCalcBottles);
        btnCopy = findViewById(R.id.btnCopy);
        btnShare = findViewById(R.id.btnShare);
        btnReset = findViewById(R.id.btnReset);
        resultCard = findViewById(R.id.resultCard);
        textResult = findViewById(R.id.textResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Bottles needed will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalcBottles.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateBottles();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateBottles() {
        String bottleStr = editTextBottleSize.getText().toString().trim();
        String literStr = editTextTargetLiters.getText().toString().trim();

        if (bottleStr.isEmpty() || literStr.isEmpty()) {
            Toast.makeText(this, "Enter both bottle size and target liters.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int bottleMl = Integer.parseInt(bottleStr);
            double targetLiters = Double.parseDouble(literStr);

            if (bottleMl <= 0 || targetLiters <= 0) {
                resultText = "Both values must be positive.";
            } else {
                double mlNeeded = targetLiters * 1000.0;
                int bottles = (int) Math.ceil(mlNeeded / bottleMl);
                resultText = String.format("You need %d bottle%s of %dml to make %.2fL.", bottles, bottles > 1 ? "s" : "", bottleMl, targetLiters);
            }
            textResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("HydroFill Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextBottleSize.setText("");
        editTextTargetLiters.setText("");
        resultText = "";
        textResult.setText("Bottles needed will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}