package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes.dex */
public abstract class o extends a70 implements hl, wl {
    public final pl f;

    public o(pl plVar, boolean z) {
        super(z);
        Q((r60) plVar.c(d2.B));
        this.f = plVar.u(this);
    }

    @Override // defpackage.a70
    public final String E() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // defpackage.a70
    public final void P(ei eiVar) {
        vi1.A(this.f, eiVar);
    }

    @Override // defpackage.a70
    public final void X(Object obj) {
        if (!(obj instanceof di)) {
            g0(obj);
        } else {
            di diVar = (di) obj;
            f0(diVar.a, di.b.get(diVar) != 0);
        }
    }

    public void f0(Throwable th, boolean z) {
    }

    public void g0(Object obj) {
    }

    @Override // defpackage.wl
    public final pl getCoroutineContext() {
        return this.f;
    }

    public final void h0(CoroutineStart coroutineStart, o oVar, gx gxVar) {
        Object objF;
        int iOrdinal = coroutineStart.ordinal();
        ie1 ie1Var = ie1.a;
        if (iOrdinal == 0) {
            try {
                wi0.Z(f60.t(f60.o(oVar, this, gxVar)), ie1Var);
                return;
            } catch (Throwable th) {
                o(k2.m(th));
                throw th;
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                g60.v(gxVar, "<this>");
                f60.t(f60.o(oVar, this, gxVar)).o(ie1Var);
                return;
            }
            if (iOrdinal != 3) {
                throw new ei();
            }
            try {
                pl plVar = this.f;
                Object objU = f60.U(plVar, null);
                try {
                    if (gxVar instanceof b9) {
                        od1.u(2, gxVar);
                        objF = gxVar.f(oVar, this);
                    } else {
                        objF = f60.V(gxVar, oVar, this);
                    }
                    f60.K(plVar, objU);
                    if (objF != CoroutineSingletons.d) {
                        o(objF);
                    }
                } catch (Throwable th2) {
                    f60.K(plVar, objU);
                    throw th2;
                }
            } catch (Throwable th3) {
                o(k2.m(th3));
            }
        }
    }

    @Override // defpackage.hl
    public final pl m() {
        return this.f;
    }

    @Override // defpackage.hl
    public final void o(Object obj) {
        Throwable thA = fx0.a(obj);
        if (thA != null) {
            obj = new di(thA, false);
        }
        Object objU = U(obj);
        if (objU == f60.l) {
            return;
        }
        z(objU);
    }
}
