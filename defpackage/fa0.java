package defpackage;

import androidx.compose.foundation.MutatePriority;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class fa0 extends z81 implements gx {
    public int h;
    public final /* synthetic */ ga0 i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa0(ga0 ga0Var, int i, hl hlVar) {
        super(2, hlVar);
        this.i = ga0Var;
        this.j = i;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((fa0) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new fa0(this.i, this.j, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        ie1 ie1Var = ie1.a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            ca0 ca0Var = this.i.r;
            this.h = 1;
            int i2 = this.j;
            ca0Var.getClass();
            q7 q7Var = za0.w;
            za0 za0Var = ca0Var.a;
            za0Var.getClass();
            Object objA = za0Var.a(MutatePriority.d, new wa0(za0Var, i2, 0, null), this);
            if (objA != coroutineSingletons) {
                objA = ie1Var;
            }
            if (objA != coroutineSingletons) {
                objA = ie1Var;
            }
            if (objA == coroutineSingletons) {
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
