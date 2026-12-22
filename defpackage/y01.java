package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class y01 extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ xp j;
    public final /* synthetic */ p11 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y01(xp xpVar, p11 p11Var, hl hlVar) {
        super(2, hlVar);
        this.j = xpVar;
        this.k = p11Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((y01) h((hl) obj2, (m11) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        y01 y01Var = new y01(this.j, this.k, hlVar);
        y01Var.i = obj;
        return y01Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            f4 f4Var = new f4(19, (m11) this.i, this.k);
            this.h = 1;
            if (this.j.f(f4Var, this) == coroutineSingletons) {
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
