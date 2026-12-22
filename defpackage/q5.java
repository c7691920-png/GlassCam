package defpackage;

import android.os.Looper;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class q5 extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        Choreographer choreographer = Choreographer.getInstance();
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            throw new IllegalStateException("no Looper on this thread");
        }
        s5 s5Var = new s5(choreographer, od1.A(looperMyLooper));
        return g60.R(s5Var, s5Var.o);
    }
}
