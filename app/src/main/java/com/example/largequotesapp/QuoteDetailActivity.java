package com.example.largequotesapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class QuoteDetailActivity extends AppCompatActivity {

    private TextView quoteTextView;
    private Button btnClose;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quote_detail);

        quoteTextView = findViewById(R.id.quoteTextView);
        btnClose = findViewById(R.id.btnClose);

        String quote = getIntent().getStringExtra("QUOTE_TEXT");
        quoteTextView.setText(quote);

        btnClose.setOnClickListener(v -> finish());
    }
}