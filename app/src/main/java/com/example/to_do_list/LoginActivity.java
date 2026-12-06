package com.example.to_do_list;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {

    private TextInputLayout tilIdentifier;
    private TextInputLayout tilPassword;
    private TextInputEditText etIdentifier;
    private TextInputEditText etPassword;
    private UserStore store;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        Ui.applyInsets(findViewById(R.id.root));

        store = new UserStore(this);
        tilIdentifier = findViewById(R.id.til_identifier);
        tilPassword = findViewById(R.id.til_password);
        etIdentifier = findViewById(R.id.et_identifier);
        etPassword = findViewById(R.id.et_password);

        MaterialButton btnLogin = findViewById(R.id.btn_login);
        MaterialButton btnRegister = findViewById(R.id.btn_register);
        MaterialButton btnForgot = findViewById(R.id.btn_forgot);

        btnLogin.setOnClickListener(v -> attemptLogin());
        btnRegister.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
        btnForgot.setOnClickListener(v ->
                startActivity(new Intent(this, ForgotPasswordActivity.class)));
    }

    private void attemptLogin() {
        tilIdentifier.setError(null);
        tilPassword.setError(null);

        String identifier = Ui.text(etIdentifier);
        String password = Ui.text(etPassword);
        boolean valid = true;

        if (Validator.isEmpty(identifier)) {
            tilIdentifier.setError(getString(R.string.err_required));
            valid = false;
        }
        if (Validator.isEmpty(password)) {
            tilPassword.setError(getString(R.string.err_required));
            valid = false;
        }
        if (!valid) {
            return;
        }

        if (store.checkLogin(identifier, password)) {
            Intent intent = new Intent(this, DashboardActivity.class);
            startActivity(intent);
            finish();
        } else {
            tilPassword.setError(getString(R.string.err_login_failed));
        }
    }
}
