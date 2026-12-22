package defpackage;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class eu0 {
    public static final it0 a;

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        g60.u(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        a = lowerCase.equals("robolectric") ? new it0(1) : null;
    }
}
