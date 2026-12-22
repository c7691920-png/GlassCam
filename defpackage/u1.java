package defpackage;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public abstract class u1 {
    public static final long a;
    public static final /* synthetic */ int b = 0;

    static {
        long id;
        vi1.H(t1.f);
        try {
            id = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            id = -1;
        }
        a = id;
    }
}
