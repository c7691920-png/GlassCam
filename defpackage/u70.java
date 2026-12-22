package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class u70 implements fw0 {
    public final gx d;
    public final gl e;
    public g71 f;

    public u70(pl plVar, gx gxVar) {
        this.d = gxVar;
        this.e = wi0.g(plVar);
    }

    @Override // defpackage.fw0
    public final void a() {
        g71 g71Var = this.f;
        if (g71Var != null) {
            g71Var.C(new af());
        }
        this.f = null;
    }

    @Override // defpackage.fw0
    public final void c() {
        g71 g71Var = this.f;
        if (g71Var != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            g71Var.a(cancellationException);
        }
        this.f = yi0.y(this.e, null, null, this.d, 3);
    }

    @Override // defpackage.fw0
    public final void d() {
        g71 g71Var = this.f;
        if (g71Var != null) {
            g71Var.C(new af());
        }
        this.f = null;
    }
}
