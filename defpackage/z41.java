package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class z41 extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ c51 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z41(c51 c51Var, hl hlVar) {
        super(2, hlVar);
        this.j = c51Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((z41) h((hl) obj2, (g91) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        z41 z41Var = new z41(this.j, hlVar);
        z41Var.i = obj;
        return z41Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            g91 g91Var = (g91) this.i;
            c51 c51Var = this.j;
            y41 y41Var = new y41(c51Var, null);
            v41 v41Var = new v41(c51Var, 2);
            this.h = 1;
            if (na1.d(g91Var, null, y41Var, v41Var, this, 3) == coroutineSingletons) {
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
