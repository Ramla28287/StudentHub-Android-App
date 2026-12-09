package com.example.studenthub;
import android.os.Bundle;
import android.widget.*;
import android.util.Patterns;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText name, email, password, confirm;
    Button register;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        name = findViewById(R.id.name);
        email = findViewById(R.id.regEmail);
        password = findViewById(R.id.regPassword);
        confirm = findViewById(R.id.confirmPassword);
        register = findViewById(R.id.registerSubmit);

        register.setOnClickListener(v -> {

            String n = name.getText().toString().trim();
            String e = email.getText().toString().trim();
            String p = password.getText().toString();
            String c = confirm.getText().toString();

            if (n.isEmpty() || e.isEmpty() ||
                    p.isEmpty() || c.isEmpty()) {

                Toast.makeText(this, "Fill all fields",
                        Toast.LENGTH_SHORT).show();

            } else if (!Patterns.EMAIL_ADDRESS.matcher(e).matches()) {

                Toast.makeText(this, "Enter valid email",
                        Toast.LENGTH_SHORT).show();

            } else if (!p.equals(c)) {

                Toast.makeText(this, "Passwords do not match",
                        Toast.LENGTH_SHORT).show();

            } else {

                Toast.makeText(this, "Registration successful!",
                        Toast.LENGTH_SHORT).show();

                finish();
            }
        });
    }
}
