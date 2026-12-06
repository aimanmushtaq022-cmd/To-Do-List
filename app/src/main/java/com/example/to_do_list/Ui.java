package com.example.to_do_list;

import android.view.View;
import android.widget.EditText;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/** Small UI helpers shared by all screens. */
public final class Ui {

    private Ui() {
    }

    /** Keeps content clear of the status bar, navigation bar and keyboard. */
    public static void applyInsets(View root) {
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });
    }

    /** Returns the trimmed text of an EditText (never null). */
    public static String text(EditText editText) {
        return editText.getText() == null ? "" : editText.getText().toString().trim();
    }
}
