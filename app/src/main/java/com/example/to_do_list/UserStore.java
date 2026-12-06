package com.example.to_do_list;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Simulated local "database" for the single demo user.
 * A default account is created on first run so the app can be tested at once.
 */
public class UserStore {

    private static final String PREFS = "todolist_user";
    private static final String KEY_NAME = "name";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_PASSWORD = "password";

    private final SharedPreferences prefs;

    public UserStore(Context context) {
        prefs = context.getApplicationContext()
                .getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        if (!prefs.contains(KEY_EMAIL)) {
            // Hard-coded demo account
            saveUser("Aiman Mushtaq", "aiman@example.com", "Pass@123");
        }
    }

    public void saveUser(String name, String email, String password) {
        prefs.edit()
                .putString(KEY_NAME, name)
                .putString(KEY_EMAIL, email)
                .putString(KEY_PASSWORD, password)
                .apply();
    }

    public String getName() {
        return prefs.getString(KEY_NAME, "");
    }

    public String getEmail() {
        return prefs.getString(KEY_EMAIL, "");
    }

    /** Username is the part of the email before the @ sign. */
    public String getUsername() {
        String email = getEmail();
        int at = email.indexOf('@');
        return at > 0 ? email.substring(0, at) : email;
    }

    public boolean emailExists(String email) {
        return getEmail().equalsIgnoreCase(email);
    }

    /** Accepts either email or username together with the password. */
    public boolean checkLogin(String identifier, String password) {
        boolean idMatches = getEmail().equalsIgnoreCase(identifier)
                || getUsername().equalsIgnoreCase(identifier);
        return idMatches && prefs.getString(KEY_PASSWORD, "").equals(password);
    }

    public void setPassword(String newPassword) {
        prefs.edit().putString(KEY_PASSWORD, newPassword).apply();
    }
}
