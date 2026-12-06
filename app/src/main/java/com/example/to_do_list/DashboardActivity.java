package com.example.to_do_list;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
        Ui.applyInsets(findViewById(R.id.root));

        String fullName = new UserStore(this).getName().trim();
        String firstName = fullName.isEmpty() ? "" : fullName.split("\\s+")[0];
        TextView tvGreeting = findViewById(R.id.tv_greeting);
        tvGreeting.setText(getString(R.string.greeting, firstName));

        // Profile opens a real screen
        findViewById(R.id.card_profile).setOnClickListener(v -> openProfile());
        findViewById(R.id.btn_profile_top).setOnClickListener(v -> openProfile());

        // My Tasks opens the Assignment 3 screen (list, tabs, drawer, menus)
        findViewById(R.id.card_tasks).setOnClickListener(v ->
                startActivity(new Intent(this, TasksActivity.class)));

        // Other modules show a short message (placeholders)
        int[] cardIds = {
                R.id.card_calendar, R.id.card_notes,
                R.id.card_reminders, R.id.card_settings
        };
        int[] nameIds = {
                R.string.module_calendar, R.string.module_notes,
                R.string.module_reminders, R.string.module_settings
        };
        for (int i = 0; i < cardIds.length; i++) {
            final int nameRes = nameIds[i];
            findViewById(cardIds[i]).setOnClickListener(v -> Toast.makeText(
                    this,
                    getString(R.string.msg_module_soon, getString(nameRes)),
                    Toast.LENGTH_SHORT).show());
        }
    }

    private void openProfile() {
        startActivity(new Intent(this, ProfileActivity.class));
    }
}