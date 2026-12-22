package defpackage;

import androidx.compose.foundation.gestures.a;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class f11 extends z81 implements gx {
    public int h;
    public /* synthetic */ long i;
    public final /* synthetic */ g11 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f11(g11 g11Var, hl hlVar) {
        super(2, hlVar);
        this.j = g11Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        long j = ((io0) obj).a;
        f11 f11Var = new f11(this.j, (hl) obj2);
        f11Var.i = j;
        return f11Var.k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        f11 f11Var = new f11(this.j, hlVar);
        f11Var.i = ((io0) obj).a;
        return f11Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            long j = this.i;
            p11 p11Var = this.j.F;
            this.h = 1;
            obj = a.a(p11Var, j, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        return obj;
    }
}
