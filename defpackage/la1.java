package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class la1 extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ g91 j;
    public final /* synthetic */ hx k;
    public final /* synthetic */ ex l;
    public final /* synthetic */ ex m;
    public final /* synthetic */ ex n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la1(g91 g91Var, hx hxVar, ex exVar, ex exVar2, ex exVar3, hl hlVar) {
        super(2, hlVar);
        this.j = g91Var;
        this.k = hxVar;
        this.l = exVar;
        this.m = exVar2;
        this.n = exVar3;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((la1) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        la1 la1Var = new la1(this.j, this.k, this.l, this.m, this.n, hlVar);
        la1Var.i = obj;
        return la1Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            wl wlVar = (wl) this.i;
            g91 g91Var = this.j;
            hu0 hu0Var = new hu0(g91Var);
            ka1 ka1Var = new ka1(wlVar, this.k, this.l, this.m, this.n, hu0Var, null);
            this.h = 1;
            if (vi1.k(g91Var, ka1Var, this) == coroutineSingletons) {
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
