package com.example.to_do_list;

import android.util.Patterns;

/** Input validation rules used by the forms. */
public final class Validator {

    public static final int MIN_PASSWORD_LENGTH = 6;

    private Validator() {
    }

    public static boolean isEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }

    public static boolean isValidEmail(String s) {
        return s != null && Patterns.EMAIL_ADDRESS.matcher(s).matches();
    }

    public static boolean isValidPassword(String s) {
        return s != null && s.length() >= MIN_PASSWORD_LENGTH;
    }
}
