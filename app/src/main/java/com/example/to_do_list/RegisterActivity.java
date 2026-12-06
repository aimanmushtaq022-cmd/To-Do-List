package com.example.to_do_list;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class RegisterActivity extends AppCompatActivity {

    private TextInputLayout tilName;
    private TextInputLayout tilEmail;
    private TextInputLayout tilPassword;
    private TextInputLayout tilConfirm;
    private TextInputEditText etName;
    private TextInputEditText etEmail;
    private TextInputEditText etPassword;
    private TextInputEditText etConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        Ui.applyInsets(findViewById(R.id.root));

        tilName = findViewById(R.id.til_name);
        tilEmail = findViewById(R.id.til_email);
        tilPassword = findViewById(R.id.til_password);
        tilConfirm = findViewById(R.id.til_confirm);
        etName = findViewById(R.id.et_name);
        etEmail = findViewById(R.id.et_email);
        etPassword = findViewById(R.id.et_password);
        etConfirm = findViewById(R.id.et_confirm);

        findViewById(R.id.btn_create).setOnClickListener(v -> attemptRegister());
        findViewById(R.id.btn_back).setOnClickListener(v -> finish());
    }

    private void attemptRegister() {
        tilName.setError(null);
        tilEmail.setError(null);
        tilPassword.setError(null);
        tilConfirm.setError(null);

        String name = Ui.text(etName);
        String email = Ui.text(etEmail);
        String password = Ui.text(etPassword);
        String confirm = Ui.text(etConfirm);
        boolean valid = true;

        if (Validator.isEmpty(name)) {
            tilName.setError(getString(R.string.err_required));
            valid = false;
        }
        if (Validator.isEmpty(email)) {
            tilEmail.setError(getString(R.string.err_required));
            valid = false;
        } else if (!Validator.isValidEmail(email)) {
            tilEmail.setError(getString(R.string.err_invalid_email));
            valid = false;
        }
        if (Validator.isEmpty(password)) {
            tilPassword.setError(getString(R.string.err_required));
            valid = false;
        } else if (!Validator.isValidPassword(password)) {
            tilPassword.setError(getString(R.string.err_short_password));
            valid = false;
        }
        if (Validator.isEmpty(confirm)) {
            tilConfirm.setError(getString(R.string.err_required));
            valid = false;
        } else if (!confirm.equals(password)) {
            tilConfirm.setError(getString(R.string.err_mismatch));
            valid = false;
        }
        if (!valid) {
            return;
        }

        new UserStore(this).saveUser(name, email, password);
        Toast.makeText(this, R.string.msg_registered, Toast.LENGTH_LONG).show();

        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }
}
