package defpackage;

import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: classes.dex */
public final class he extends p implements CoroutineExceptionHandler {
    public final /* synthetic */ ie e;

    /* JADX WARN: Illegal instructions before constructor call */
    public he(ie ieVar) {
        d2 d2Var = d2.t;
        this.e = ieVar;
        super(d2Var);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void e(pl plVar, Throwable th) {
        Object value;
        be beVar;
        String message;
        p71 p71Var = this.e.h;
        do {
            value = p71Var.getValue();
            beVar = (be) value;
            message = th.getMessage();
            if (message == null) {
                message = th.getClass().getSimpleName();
            }
        } while (!p71Var.i(value, be.a(beVar, 0, 0, 0, message, 15)));
    }
}
