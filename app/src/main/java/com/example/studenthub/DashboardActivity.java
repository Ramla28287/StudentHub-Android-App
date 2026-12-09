package com.example.studenthub;
import android.content.Intent;
import android.widget.Toast;
import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        LinearLayout cardProfile = findViewById(R.id.cardProfile);
        LinearLayout cardSettings = findViewById(R.id.cardSettings);
        LinearLayout cardReports = findViewById(R.id.cardReports);
        LinearLayout cardLogout = findViewById(R.id.cardLogout);

        cardProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));

        cardSettings.setOnClickListener(v ->
                Toast.makeText(this, "Settings module coming soon", Toast.LENGTH_SHORT).show());
        cardReports.setOnClickListener(v ->
                Toast.makeText(this, "Reports module coming soon", Toast.LENGTH_SHORT).show());

        cardLogout.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class)
                    .setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK));
            finish();
        });
    }
}