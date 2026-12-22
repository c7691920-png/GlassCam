package defpackage;

import android.view.View;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class fi1 extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ aw0 j;
    public final /* synthetic */ ov0 k;
    public final /* synthetic */ rb0 l;
    public final /* synthetic */ gi1 m;
    public final /* synthetic */ View n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi1(aw0 aw0Var, ov0 ov0Var, rb0 rb0Var, gi1 gi1Var, View view, hl hlVar) {
        super(2, hlVar);
        this.j = aw0Var;
        this.k = ov0Var;
        this.l = rb0Var;
        this.m = gi1Var;
        this.n = view;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((fi1) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        fi1 fi1Var = new fi1(this.j, this.k, this.l, this.m, this.n, hlVar);
        fi1Var.i = obj;
        return fi1Var;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:38:0x009f  */
    @Override // defpackage.b9
    public final Object k(Object obj) throws Throwable {
        r60 r60Var;
        g71 g71VarY;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        rb0 rb0Var = this.l;
        ie1 ie1Var = ie1.a;
        gi1 gi1Var = this.m;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r60Var = (r60) this.i;
            try {
                k2.B(obj);
                if (r60Var != null) {
                    r60Var.a(null);
                }
                rb0Var.a().f(gi1Var);
                return ie1Var;
            } catch (Throwable th) {
                th = th;
                if (r60Var != null) {
                    r60Var.a(null);
                }
                rb0Var.a().f(gi1Var);
                throw th;
            }
        }
        k2.B(obj);
        wl wlVar = (wl) this.i;
        try {
            yk0 yk0Var = (yk0) this.j.d;
            if (yk0Var != null) {
                n71 n71VarA = ji1.a(this.n.getContext().getApplicationContext());
                yk0Var.d.h(((Number) n71VarA.getValue()).floatValue());
                g71VarY = yi0.y(wlVar, null, null, new ei1(n71VarA, yk0Var, null), 3);
            } else {
                g71VarY = null;
            }
            try {
                ov0 ov0Var = this.k;
                this.i = g71VarY;
                this.h = 1;
                nv0 nv0Var = new nv0(ov0Var, null);
                pl plVar = this.e;
                g60.s(plVar);
                Object objH = yi0.H(ov0Var.a, new lv0(ov0Var, nv0Var, wk0.x(plVar), null), this);
                if (objH != coroutineSingletons) {
                    objH = ie1Var;
                }
                if (objH != coroutineSingletons) {
                    objH = ie1Var;
                }
                if (objH == coroutineSingletons) {
                    return coroutineSingletons;
                }
                r60Var = g71VarY;
                if (r60Var != null) {
                    r60Var.a(null);
                }
                rb0Var.a().f(gi1Var);
                return ie1Var;
            } catch (Throwable th2) {
                r60Var = g71VarY;
                th = th2;
                if (r60Var != null) {
                    r60Var.a(null);
                }
                rb0Var.a().f(gi1Var);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r60Var = null;
        }
    }
}
