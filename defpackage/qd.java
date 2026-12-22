package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class qd extends di {
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(qd.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public qd(pd pdVar, Throwable th, boolean z) {
        if (th == null) {
            th = new CancellationException("Continuation " + pdVar + " was cancelled normally");
        }
        super(th, z);
        this._resumed$volatile = 0;
    }
}
