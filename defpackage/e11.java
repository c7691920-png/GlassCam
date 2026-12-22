package defpackage;

import androidx.compose.foundation.gestures.a;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class e11 extends z81 implements gx {
    public int h;
    public final /* synthetic */ g11 i;
    public final /* synthetic */ float j;
    public final /* synthetic */ float k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e11(g11 g11Var, float f, float f2, hl hlVar) {
        super(2, hlVar);
        this.i = g11Var;
        this.j = f;
        this.k = f2;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((e11) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new e11(this.i, this.j, this.k, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            p11 p11Var = this.i.F;
            long jA = wk0.a(this.j, this.k);
            this.h = 1;
            if (a.a(p11Var, jA, this) == coroutineSingletons) {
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
