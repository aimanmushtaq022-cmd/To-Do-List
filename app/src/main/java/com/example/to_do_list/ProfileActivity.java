package com.example.to_do_list;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        Ui.applyInsets(findViewById(R.id.root));

        UserStore store = new UserStore(this);
        ((TextView) findViewById(R.id.tv_name)).setText(store.getName());
        ((TextView) findViewById(R.id.tv_email)).setText(store.getEmail());
        ((TextView) findViewById(R.id.tv_username)).setText(store.getUsername());

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());
        findViewById(R.id.btn_logout).setOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}
