package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class s6 extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ad1 j;
    public final /* synthetic */ gm0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(ad1 ad1Var, gm0 gm0Var, hl hlVar) {
        super(2, hlVar);
        this.j = ad1Var;
        this.k = gm0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((s6) h((hl) obj2, (qu0) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        s6 s6Var = new s6(this.j, this.k, hlVar);
        s6Var.i = obj;
        return s6Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            qu0 qu0Var = (qu0) this.i;
            ad1 ad1Var = this.j;
            d1 d1Var = new d1(new l61(new q6(ad1Var, 0), null));
            r6 r6Var = new r6(qu0Var, ad1Var, this.k, 0);
            this.h = 1;
            if (d1Var.c(r6Var, this) == coroutineSingletons) {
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
