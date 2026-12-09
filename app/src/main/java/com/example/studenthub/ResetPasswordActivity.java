package com.example.studenthub;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ResetPasswordActivity extends AppCompatActivity {

    EditText etNewPass, etConfirmPass;
    Button btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        etNewPass = findViewById(R.id.etNewPass);
        etConfirmPass = findViewById(R.id.etConfirmPass);
        btnReset = findViewById(R.id.btnReset);

        btnReset.setOnClickListener(v -> {
            String pass = etNewPass.getText().toString().trim();
            String confirm = etConfirmPass.getText().toString().trim();

            if (TextUtils.isEmpty(pass) || pass.length() < 6) {
                etNewPass.setError("Password must be at least 6 characters");
                return;
            }
            if (!pass.equals(confirm)) {
                etConfirmPass.setError("Passwords do not match");
                return;
            }
            Toast.makeText(this, "Password reset successful!", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}