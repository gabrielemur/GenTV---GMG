package com.gentv.tv;

import android.app.Activity;
import android.content.Context;

import java.util.Map;

/**
 * No-op stub replacing the removed Umeng U-App / U-APM SDK integration.
 * No analytics, telemetry, or crash data is collected or transmitted.
 */
final class UmengMetrics {
    static boolean available() { return false; }
    static boolean apmEnabled() { return false; }
    static boolean consented(Context context) { return false; }
    static void prepare(Context context) { }
    static void onActivityResumed(Activity activity) { }
    static void onActivityPaused(Activity activity) { }
    static String page(Activity a) { return "other"; }
    static void event(Context context, String id, Map<String, Object> attributes) { }
    static void action(Context context, String action) { }
}
