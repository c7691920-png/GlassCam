package defpackage;

import androidx.compose.foundation.MutatePriority;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class hn extends z81 implements gx {
    public int h;
    public final /* synthetic */ jn i;
    public final /* synthetic */ MutatePriority j;
    public final /* synthetic */ gx k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn(jn jnVar, MutatePriority mutatePriority, gx gxVar, hl hlVar) {
        super(2, hlVar);
        this.i = jnVar;
        this.j = mutatePriority;
        this.k = gxVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((hn) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new hn(this.i, this.j, this.k, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            jn jnVar = this.i;
            qm0 qm0Var = jnVar.c;
            in inVar = jnVar.b;
            gn gnVar = new gn(jnVar, this.k, null);
            this.h = 1;
            qm0Var.getClass();
            if (wi0.x(new pm0(this.j, qm0Var, gnVar, inVar, null), this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        return ie1.a;
    }
}
