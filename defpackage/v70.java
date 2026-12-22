package defpackage;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class v70 {
    public static final /* synthetic */ int a = 0;

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        g60.u(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        lowerCase.equals("robolectric");
    }
}
