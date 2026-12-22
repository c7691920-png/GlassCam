package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class o11 extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ p11 j;
    public final /* synthetic */ z81 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o11(p11 p11Var, gx gxVar, hl hlVar) {
        super(2, hlVar);
        this.j = p11Var;
        this.k = (z81) gxVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((o11) h((hl) obj2, (m01) obj)).k(ie1.a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gx, z81] */
    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        o11 o11Var = new o11(this.j, this.k, hlVar);
        o11Var.i = obj;
        return o11Var;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [gx, z81] */
    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            m01 m01Var = (m01) this.i;
            p11 p11Var = this.j;
            p11Var.h = m01Var;
            this.h = 1;
            if (this.k.f(p11Var.i, this) == coroutineSingletons) {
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
