package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class s71 extends z81 implements gx {
    public int h;
    public final /* synthetic */ ef i;
    public final /* synthetic */ float j;
    public final /* synthetic */ nd1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s71(ef efVar, float f, nd1 nd1Var, hl hlVar) {
        super(2, hlVar);
        this.i = efVar;
        this.j = f;
        this.k = nd1Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((s71) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new s71(this.i, this.j, this.k, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            j6 j6Var = (j6) this.i.c;
            Float f = new Float(this.j);
            this.h = 1;
            if (j6.b(j6Var, f, this.k, null, this, 12) == coroutineSingletons) {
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
