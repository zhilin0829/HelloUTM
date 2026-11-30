package com.example.helloutm;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvGreeting = findViewById(R.id.tvGreeting);
        Button btnHello = findViewById(R.id.btnHello);

        btnHello.setOnClickListener(v -> {
            tvGreeting.setText("Selamat datang ke UTMSPACE!");
            Toast.makeText(this, "Button tapped!",
                    Toast.LENGTH_SHORT).show();
        });
    }
}
