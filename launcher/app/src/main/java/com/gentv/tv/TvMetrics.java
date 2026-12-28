package com.gentv.tv;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import androidx.multidex.MultiDex;

/**
 * Application entry point. All analytics, telemetry, MAC reading, and crash reporting have been removed.
 */
public final class TvMetrics extends Application implements Application.ActivityLifecycleCallbacks {
    private boolean aerialCleanupStarted;

    @Override protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
        MultiDex.install(this);
    }

    @Override public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 30 && BootThaw.isCurrentProcess()) return;
        TvScreen.initialize(this);
        LegacyTrust.install(this);
        TvHttp.initialize(this);
        registerActivityLifecycleCallbacks(this);
        startAerialCleanup();
    }

    /** Reclaim old aerial caches once credential-encrypted storage is readable. */
    private void startAerialCleanup() {
        if (aerialCleanupStarted
                || !CompatApi.userUnlocked(CompatApi.service(this, android.os.UserManager.class))) return;
        aerialCleanupStarted = true;
        Thread cacheCleanup = new Thread(() -> {
            try { new AerialCache(new java.io.File(getFilesDir(), "aerial-cache")).trim(); }
            catch (java.io.IOException | RuntimeException failure) {
                android.util.Log.w("GenTV.Aerial", "Cannot trim screensaver cache", failure);
            }
        }, "GenTV-aerial-cleanup");
        cacheCleanup.setDaemon(true);
        cacheCleanup.start();
    }

    static boolean emulator() {
        return Build.FINGERPRINT.startsWith("generic") || Build.FINGERPRINT.contains("emulator")
                || Build.MODEL.contains("sdk_gphone") || Build.MODEL.contains("Emulator") || Build.PRODUCT.contains("sdk");
    }

    static void action(Context c, String value) {
        // Analytics removed.
    }

    @Override public void onActivityResumed(Activity a) {
        if (a instanceof ScreensaverActivity) return;
        if (a instanceof MainActivity && ((MainActivity) a).waitingForUnlock()) return;
        startAerialCleanup();
    }

    @Override public void onActivityPaused(Activity a) {
        FocusBoundaryMotion.clear(a.getWindow());
    }

    @Override public void onActivityCreated(Activity a, Bundle b) { FocusBoundaryMotion.install(a.getWindow(), a); }
    @Override public void onActivityStarted(Activity a) { }
    @Override public void onActivityStopped(Activity a) { }
    @Override public void onActivitySaveInstanceState(Activity a, Bundle b) { }
    @Override public void onActivityDestroyed(Activity a) { FocusBoundaryMotion.clear(a.getWindow()); }
}
