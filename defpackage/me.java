package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes.dex */
public final class me extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ tu j;
    public final /* synthetic */ pe k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(tu tuVar, pe peVar, hl hlVar) {
        super(2, hlVar);
        this.j = tuVar;
        this.k = peVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((me) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        me meVar = new me(this.j, this.k, hlVar);
        meVar.i = obj;
        return meVar;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        ie1 ie1Var = ie1.a;
        if (i == 0) {
            k2.B(obj);
            wl wlVar = (wl) this.i;
            pe peVar = this.k;
            int i2 = peVar.e;
            if (i2 == -3) {
                i2 = -2;
            }
            CoroutineStart coroutineStart = CoroutineStart.f;
            gx neVar = new ne(peVar, null);
            ab abVarA = vi1.a(i2, 4, peVar.f);
            pl plVarR = yi0.r(wlVar.getCoroutineContext(), peVar.d, true);
            fn fnVar = mo.a;
            if (plVarR != fnVar && plVarR.c(d2.s) == null) {
                plVarR = plVarR.u(fnVar);
            }
            ru0 ru0Var = new ru0(plVarR, abVarA);
            ru0Var.h0(coroutineStart, ru0Var, neVar);
            this.h = 1;
            Object objJ = yi0.j(this.j, ru0Var, true, this);
            if (objJ != coroutineSingletons) {
                objJ = ie1Var;
            }
            if (objJ == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        return ie1Var;
    }
}
