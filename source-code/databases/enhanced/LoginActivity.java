package com.example.shalaby_mazen_modulesixsensorapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LoginActivity extends AppCompatActivity {

    private EditText editUsername, editPassword;
    private Button buttonLogin, buttonCreateAccount;
    private DatabaseHelper db;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        editUsername = findViewById(R.id.editUsername);
        editPassword = findViewById(R.id.editPassword);
        buttonLogin = findViewById(R.id.buttonLogin);
        buttonCreateAccount = findViewById(R.id.buttonCreateAccount);

        db = new DatabaseHelper(this);

        // Create account
        buttonCreateAccount.setOnClickListener(view -> {
            String username = editUsername.getText()
                    .toString().trim();
            String password = editPassword.getText()
                    .toString();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this,
                        "Enter username and password",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (password.length() < 8) {
                editPassword.setError(
                        "Password must contain at least 8 characters");
                return;
            }

            setBusy(true);

            executor.execute(() -> {
                boolean success = db.insertUser(username, password);

                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) {
                        return;
                    }

                    setBusy(false);

                    Toast.makeText(this,
                            success ? "Account created"
                                    : "Account creation failed",
                            Toast.LENGTH_SHORT).show();
                });
            });
        });

        // Login
        buttonLogin.setOnClickListener(view -> {
            String username = editUsername.getText()
                    .toString().trim();
            String password = editPassword.getText()
                    .toString();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this,
                        "Enter username and password",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            setBusy(true);

            executor.execute(() -> {
                int userId = db.checkUser(username, password);

                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) {
                        return;
                    }

                    setBusy(false);

                    if (userId > 0) {
                        Toast.makeText(this,
                                "Login successful",
                                Toast.LENGTH_SHORT).show();

                        // Pass user ID
                        Intent intent = new Intent(
                                this, InventoryActivity.class);

                        intent.putExtra("user_id", userId);
                        startActivity(intent);
                        finish();

                    } else {
                        Toast.makeText(this,
                                "Invalid login",
                                Toast.LENGTH_SHORT).show();
                    }
                });
            });
        });
    }

    // Control buttons
    private void setBusy(boolean busy) {
        buttonLogin.setEnabled(!busy);
        buttonCreateAccount.setEnabled(!busy);
    }

    // Close resources
    @Override
    protected void onDestroy() {
        executor.execute(() -> db.close());
        executor.shutdown();
        super.onDestroy();
    }
}