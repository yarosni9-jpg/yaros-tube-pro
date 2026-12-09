package com.newtube.mobile.ui.common;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * YAROS TUBE PRO(focus mode): Settings > Customization > Focus Mode (Distraction-Free).
 * Hides the Shorts tab and the comments section when enabled.
 */
public final class FocusMode {
    private static final String PREFS = "meetube_app";
    private static final String KEY = "focus_mode";

    private FocusMode() {
    }

    public static boolean isOn(Context context) {
        return prefs(context).getBoolean(KEY, false);
    }

    public static void setOn(Context context, boolean on) {
        prefs(context).edit().putBoolean(KEY, on).apply();
    }

    private static SharedPreferences prefs(Context context) {
        return context.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }
}
