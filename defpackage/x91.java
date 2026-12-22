package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class x91 extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ g91 j;
    public final /* synthetic */ cg k;
    public final /* synthetic */ h2 l;
    public final /* synthetic */ hu0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x91(g91 g91Var, cg cgVar, h2 h2Var, hu0 hu0Var, hl hlVar) {
        super(2, hlVar);
        this.j = g91Var;
        this.k = cgVar;
        this.l = h2Var;
        this.m = hu0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((x91) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        h2 h2Var = this.l;
        hu0 hu0Var = this.m;
        x91 x91Var = new x91(this.j, this.k, h2Var, hu0Var, hlVar);
        x91Var.i = obj;
        return x91Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            w91 w91Var = new w91((wl) this.i, this.k, this.l, this.m, null);
            this.h = 1;
            if (vi1.k(this.j, w91Var, this) == coroutineSingletons) {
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
