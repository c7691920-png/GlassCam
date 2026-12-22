package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {
    public static final a0 b;
    public static final a0 c;
    public final CancellationException a;

    static {
        if (g0.d) {
            c = null;
            b = null;
        } else {
            c = new a0(false, null);
            b = new a0(true, null);
        }
    }

    public a0(boolean z, CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
