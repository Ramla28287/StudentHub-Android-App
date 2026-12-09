package com.example.studenthub;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.util.Patterns;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;

public class ForgotPasswordActivity extends AppCompatActivity {

    EditText forgotEmail;
    Button recoverBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        forgotEmail = findViewById(R.id.forgotEmail);
        recoverBtn = findViewById(R.id.recoverBtn);

        recoverBtn.setOnClickListener(v -> {

            String email = forgotEmail.getText().toString().trim();

            if (email.isEmpty()) {
                forgotEmail.setError("Email is required");
            }
            else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                forgotEmail.setError("Enter a valid email");
            }

                else {
                    Toast.makeText(this,
                            "Password recovery initiated (Demo)",
                            Toast.LENGTH_LONG).show();

                    Intent intent = new Intent(
                            ForgotPasswordActivity.this,
                            ResetPasswordActivity.class
                    );

                    startActivity(intent);
                }

        });
    }
}
