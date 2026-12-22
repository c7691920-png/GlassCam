package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class j61 extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ pl j;
    public final /* synthetic */ n71 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j61(pl plVar, n71 n71Var, hl hlVar) {
        super(2, hlVar);
        this.j = plVar;
        this.k = n71Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((j61) h((hl) obj2, (qu0) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        j61 j61Var = new j61(this.j, this.k, hlVar);
        j61Var.i = obj;
        return j61Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            qu0 qu0Var = (qu0) this.i;
            or orVar = or.d;
            pl plVar = this.j;
            boolean zP = g60.p(plVar, orVar);
            n71 n71Var = this.k;
            if (zP) {
                h61 h61Var = new h61(qu0Var, 0);
                this.h = 1;
                if (n71Var.c(h61Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                i61 i61Var = new i61(n71Var, qu0Var, null);
                this.h = 2;
                if (yi0.H(plVar, i61Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        return ie1.a;
    }
}
