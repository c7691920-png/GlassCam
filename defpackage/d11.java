package defpackage;

import androidx.compose.foundation.MutatePriority;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class d11 extends z81 implements gx {
    public int h;
    public final /* synthetic */ g11 i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d11(g11 g11Var, long j, hl hlVar) {
        super(2, hlVar);
        this.i = g11Var;
        this.j = j;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((d11) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new d11(this.i, this.j, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            p11 p11Var = this.i.F;
            MutatePriority mutatePriority = MutatePriority.e;
            c11 c11Var = new c11(this.j, null);
            this.h = 1;
            if (p11Var.e(mutatePriority, c11Var, this) == coroutineSingletons) {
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
