package defpackage;

import androidx.compose.foundation.gestures.Orientation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class z01 extends z81 implements gx {
    public int h;
    public final /* synthetic */ g11 i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z01(g11 g11Var, long j, hl hlVar) {
        super(2, hlVar);
        this.i = g11Var;
        this.j = j;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((z01) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new z01(this.i, this.j, hlVar);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    @Override // defpackage.b9
    public final Object k(Object obj) {
        Object objK;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        ie1 ie1Var = ie1.a;
        if (i == 0) {
            k2.B(obj);
            p11 p11Var = this.i.F;
            this.h = 1;
            Orientation orientation = p11Var.d;
            Orientation orientation2 = Orientation.e;
            long j = this.j;
            long jA = orientation == orientation2 ? cf1.a(j, 0.0f, 0.0f, 1) : cf1.a(j, 0.0f, 0.0f, 2);
            n11 n11Var = new n11(p11Var, null);
            tq0 tq0Var = p11Var.b;
            if (tq0Var == null || !(p11Var.a.b() || p11Var.a.d())) {
                n11 n11Var2 = new n11(n11Var.k, this);
                n11Var2.j = jA;
                objK = n11Var2.k(ie1Var);
                if (objK != coroutineSingletons) {
                    objK = ie1Var;
                }
            } else {
                objK = tq0Var.l(jA, n11Var, this);
                if (objK != coroutineSingletons) {
                    objK = ie1Var;
                }
            }
            if (objK == coroutineSingletons) {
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
