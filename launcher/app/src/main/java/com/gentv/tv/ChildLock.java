package com.gentv.tv;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;

/**
 * Disabled stub replacing the removed Child Mode / quiz lock feature.
 * Always reports unlocked and never shows any overlay or prompt.
 */
final class ChildLock {
    static final String PREFS = "child_lock";

    ChildLock(Activity home) { }

    static SharedPreferences state(Context context) {
        return (android.os.Build.VERSION.SDK_INT >= 24
                ? context.createDeviceProtectedStorageContext() : context)
                .getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    static boolean locked(Context context) { return false; }

    boolean showIfLocked() { return false; }

    void dismiss() { }
}
