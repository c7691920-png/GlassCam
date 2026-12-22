package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class md extends CancellationException {
    public static final md d = new md();

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(hm.B);
        return this;
    }
}
