package com.example.studenthub;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Splash screen ka layout set karein (agar banaya hai to)
        // Agar layout nahi banaya to bas code chhod dein, error nahi aayega.

        // 2 second baad Login screen par bhej dein
        new Handler().postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, LoginActivity.class));
            finish();
        }, 2000); // 2000 milliseconds = 2 seconds
    }
}
