package com.example.largequotesapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private Button btnRandom;
    private TextView statusText;

    private List<String> quotes = new ArrayList<>();
    private Random random = new Random();


    private ExecutorService executorService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnRandom = findViewById(R.id.btnRandomQuote);
        statusText = findViewById(R.id.statusText);

        executorService = Executors.newSingleThreadExecutor();


        loadQuotesInBackground();


        btnRandom.setOnClickListener(v -> {
            if (!quotes.isEmpty()) {
                String selectedQuote = quotes.get(random.nextInt(quotes.size()));

                Intent intent = new Intent(MainActivity.this, QuoteDetailActivity.class);
                intent.putExtra("QUOTE_TEXT", selectedQuote);
                startActivity(intent);
            }
        });
    }

    private void loadQuotesInBackground() {
        statusText.setText("Loading quotes...");

        executorService.execute(() -> {
            try {
                InputStream inputStream = getResources().openRawResource(R.raw.quotes);
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));

                String line;
                while ((line = reader.readLine()) != null) {
                    quotes.add(line);
                }

                reader.close();


                runOnUiThread(() -> statusText.setText("Quotes Loaded!"));

            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() -> statusText.setText("Error loading quotes"));
            }
        });
    }
}