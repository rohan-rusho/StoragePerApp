package com.newultra2wer4.storageperapp;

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

    private EditText editTextStorageUsed, editTextApps;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textStoragePerAppResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextStorageUsed = findViewById(R.id.editTextStorageUsed);
        editTextApps = findViewById(R.id.editTextApps);
        btnCalculate = findViewById(R.id.btnCalculateStoragePerApp);
        btnCopy = findViewById(R.id.btnCopyStoragePerApp);
        btnShare = findViewById(R.id.btnShareStoragePerApp);
        btnReset = findViewById(R.id.btnResetStoragePerApp);
        resultCard = findViewById(R.id.resultCardStoragePerApp);
        textStoragePerAppResult = findViewById(R.id.textStoragePerAppResult);

        resultCard.setVisibility(View.VISIBLE);
        textStoragePerAppResult.setText("Average storage per app will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateStoragePerApp();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateStoragePerApp() {
        String storageStr = editTextStorageUsed.getText().toString().trim();
        String appsStr = editTextApps.getText().toString().trim();

        if (storageStr.isEmpty() || appsStr.isEmpty()) {
            Toast.makeText(this, "Enter storage used and number of apps.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double storage = Double.parseDouble(storageStr);
            int apps = Integer.parseInt(appsStr);

            if (storage <= 0 || apps <= 0) {
                resultText = "Storage and apps must be greater than zero.";
            } else {
                double avgStorage = storage / apps;
                resultText = "Avg Storage/App: " + String.format("%.2f", avgStorage) + " MB/app";
            }
            textStoragePerAppResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textStoragePerAppResult.setText("Average storage per app will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("StoragePerApp Result", resultText);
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
        editTextStorageUsed.setText("");
        editTextApps.setText("");
        resultText = "";
        textStoragePerAppResult.setText("Average storage per app will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}