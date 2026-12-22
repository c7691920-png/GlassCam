package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class k6 extends z81 implements gx {
    public int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ j6 j;
    public final /* synthetic */ gm0 k;
    public final /* synthetic */ gm0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(Object obj, j6 j6Var, gm0 gm0Var, gm0 gm0Var2, hl hlVar) {
        super(2, hlVar);
        this.i = obj;
        this.j = j6Var;
        this.k = gm0Var;
        this.l = gm0Var2;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((k6) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new k6(this.i, this.j, this.k, this.l, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        j6 j6Var = this.j;
        if (i == 0) {
            k2.B(obj);
            if (!g60.p(this.i, j6Var.e.getValue())) {
                c71 c71Var = m6.a;
                b7 b7Var = (b7) this.k.getValue();
                this.h = 1;
                if (j6.b(this.j, this.i, b7Var, null, this, 12) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return ie1.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        k2.B(obj);
        c71 c71Var2 = m6.a;
        ex exVar = (ex) this.l.getValue();
        if (exVar != null) {
            exVar.g(j6Var.c());
        }
        return ie1.a;
    }
}
