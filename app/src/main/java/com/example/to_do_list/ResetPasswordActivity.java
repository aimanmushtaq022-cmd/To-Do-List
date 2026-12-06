package com.example.to_do_list;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ResetPasswordActivity extends AppCompatActivity {

    private TextInputLayout tilNew;
    private TextInputLayout tilConfirm;
    private TextInputEditText etNew;
    private TextInputEditText etConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);
        Ui.applyInsets(findViewById(R.id.root));

        tilNew = findViewById(R.id.til_new);
        tilConfirm = findViewById(R.id.til_confirm);
        etNew = findViewById(R.id.et_new);
        etConfirm = findViewById(R.id.et_confirm);

        findViewById(R.id.btn_reset).setOnClickListener(v -> resetPassword());
    }

    private void resetPassword() {
        tilNew.setError(null);
        tilConfirm.setError(null);

        String newPassword = Ui.text(etNew);
        String confirm = Ui.text(etConfirm);
        boolean valid = true;

        if (Validator.isEmpty(newPassword)) {
            tilNew.setError(getString(R.string.err_required));
            valid = false;
        } else if (!Validator.isValidPassword(newPassword)) {
            tilNew.setError(getString(R.string.err_short_password));
            valid = false;
        }
        if (Validator.isEmpty(confirm)) {
            tilConfirm.setError(getString(R.string.err_required));
            valid = false;
        } else if (!confirm.equals(newPassword)) {
            tilConfirm.setError(getString(R.string.err_mismatch));
            valid = false;
        }
        if (!valid) {
            return;
        }

        new UserStore(this).setPassword(newPassword);
        Toast.makeText(this, R.string.msg_password_reset, Toast.LENGTH_LONG).show();

        // Back to Login and clear the earlier screens
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }
}
