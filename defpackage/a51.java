package defpackage;

import androidx.compose.foundation.MutatePriority;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class a51 extends z81 implements gx {
    public int h;
    public final /* synthetic */ c51 i;
    public final /* synthetic */ fq j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a51(c51 c51Var, fq fqVar, hl hlVar) {
        super(2, hlVar);
        this.i = c51Var;
        this.j = fqVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((a51) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new a51(this.i, this.j, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        c51 c51Var = this.i;
        if (i == 0) {
            k2.B(obj);
            c51Var.k.setValue(Boolean.TRUE);
            this.h = 1;
            MutatePriority mutatePriority = MutatePriority.e;
            fq fqVar = this.j;
            qm0 qm0Var = c51Var.p;
            qm0Var.getClass();
            if (wi0.x(new pm0(mutatePriority, qm0Var, fqVar, c51Var.o, null), this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        c51Var.k.setValue(Boolean.FALSE);
        return ie1.a;
    }
}
