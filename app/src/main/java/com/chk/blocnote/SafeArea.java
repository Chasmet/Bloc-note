package com.chk.blocnote;

import android.app.Activity;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/** Keep interactive content clear of system bars, cutouts and the IME. */
final class SafeArea {
    private SafeArea() {}

    static void apply(Activity activity, View root) {
        if (Build.VERSION.SDK_INT < 30) return; // Legacy decor already fits system bars.
        final int left = root.getPaddingLeft(), top = root.getPaddingTop();
        final int right = root.getPaddingRight(), bottom = root.getPaddingBottom();
        activity.getWindow().setDecorFitsSystemWindows(false);
        root.setOnApplyWindowInsetsListener((view, insets) -> {
            Insets safe = insets.getInsets(WindowInsets.Type.systemBars()
                    | WindowInsets.Type.displayCutout() | WindowInsets.Type.ime());
            view.setPadding(left + safe.left, top + safe.top,
                    right + safe.right, bottom + safe.bottom);
            return insets;
        });
        root.requestApplyInsets();
    }
}
