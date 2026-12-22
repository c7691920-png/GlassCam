package defpackage;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class n9 extends o {
    public final Thread g;
    public final js h;

    public n9(pl plVar, Thread thread, js jsVar) {
        super(plVar, true);
        this.g = thread;
        this.h = jsVar;
    }

    @Override // defpackage.a70
    public final void x(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.g;
        if (g60.p(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
