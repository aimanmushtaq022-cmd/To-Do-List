package com.example.to_do_list;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ForgotPasswordActivity extends AppCompatActivity {

    public static final String EXTRA_EMAIL = "extra_email";

    private TextInputLayout tilEmail;
    private TextInputEditText etEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);
        Ui.applyInsets(findViewById(R.id.root));

        tilEmail = findViewById(R.id.til_email);
        etEmail = findViewById(R.id.et_email);

        findViewById(R.id.btn_send).setOnClickListener(v -> sendRecovery());
        findViewById(R.id.btn_back).setOnClickListener(v -> finish());
    }

    private void sendRecovery() {
        tilEmail.setError(null);
        String email = Ui.text(etEmail);

        if (Validator.isEmpty(email)) {
            tilEmail.setError(getString(R.string.err_required));
            return;
        }
        if (!Validator.isValidEmail(email)) {
            tilEmail.setError(getString(R.string.err_invalid_email));
            return;
        }
        if (!new UserStore(this).emailExists(email)) {
            tilEmail.setError(getString(R.string.err_no_account));
            return;
        }

        // Simulated recovery: show a message and open the Reset Password screen
        Toast.makeText(this, R.string.msg_recovery_sent, Toast.LENGTH_LONG).show();
        Intent intent = new Intent(this, ResetPasswordActivity.class);
        intent.putExtra(EXTRA_EMAIL, email);
        startActivity(intent);
        finish();
    }
}
