package defpackage;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class t5 implements Choreographer.FrameCallback {
    public final /* synthetic */ int d = 1;
    public final /* synthetic */ pd e;
    public final /* synthetic */ ex f;

    public t5(pd pdVar, u5 u5Var, ex exVar) {
        this.e = pdVar;
        this.f = exVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object objM;
        Object objM2;
        pd pdVar = this.e;
        ex exVar = this.f;
        switch (this.d) {
            case 0:
                try {
                    objM = exVar.g(Long.valueOf(j));
                } catch (Throwable th) {
                    objM = k2.m(th);
                }
                pdVar.o(objM);
                break;
            default:
                lm lmVar = lm.d;
                try {
                    objM2 = exVar.g(Long.valueOf(j));
                } catch (Throwable th2) {
                    objM2 = k2.m(th2);
                }
                pdVar.o(objM2);
                break;
        }
    }

    public t5(pd pdVar, ex exVar) {
        this.e = pdVar;
        this.f = exVar;
    }
}
