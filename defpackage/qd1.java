package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class qd1 {
    public static final en0 a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new td1();
        } else if (i >= 28) {
            a = new sd1();
        } else {
            a = new rd1();
        }
        new w4(22);
    }
}
