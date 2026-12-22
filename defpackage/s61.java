package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class s61 {
    public static volatile int a = 100;
    public static volatile int b = 0;
    public static volatile int c = 50;
    public static volatile int d = 1;
    public static volatile boolean e = true;
    public static boolean f = false;
    public static WeakReference g = new WeakReference(null);

    public static void a(r61 r61Var) {
        r61Var.D2 = Math.max(0.5f, Math.min(1.5f, a / 100.0f));
        r61Var.e0 = r61Var.C2 * r61Var.D2;
        r61Var.X = b == 0;
        r61Var.W = b != 2;
        r61Var.E2 = Math.max(0, Math.min(2, d));
        r61Var.F2 = e;
    }

    public static synchronized void b(Context context) {
        if (!f && context != null) {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("smoothcam_softgyro", 0);
            a = Math.max(50, Math.min(150, sharedPreferences.getInt("strength_pct", 100)));
            b = Math.max(0, Math.min(2, sharedPreferences.getInt("warp_mode", 0)));
            c = Math.max(0, Math.min(100, sharedPreferences.getInt("crop_pct", 50)));
            d = Math.max(0, Math.min(2, sharedPreferences.getInt("responsiveness", 1)));
            e = sharedPreferences.getBoolean("adaptive_zoom", true);
            f = true;
        }
    }

    public static synchronized void c(Context context) {
        if (context == null) {
            return;
        }
        context.getApplicationContext().getSharedPreferences("smoothcam_softgyro", 0).edit().putInt("strength_pct", a).putInt("warp_mode", b).putInt("crop_pct", c).putInt("responsiveness", d).putBoolean("adaptive_zoom", e).apply();
        r61 r61Var = (r61) g.get();
        if (r61Var != null) {
            a(r61Var);
        }
    }

    public static String d(String str, String str2) {
        String str3 = r7.b;
        return ("id".equals(str3) || "ms".equals(str3)) ? str2 : str;
    }
}
