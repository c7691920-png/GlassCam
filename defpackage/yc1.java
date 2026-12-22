package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class yc1 extends z81 implements gx {
    public float h;
    public int i;
    public /* synthetic */ Object j;
    public final /* synthetic */ ad1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc1(ad1 ad1Var, hl hlVar) {
        super(2, hlVar);
        this.k = ad1Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((yc1) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        yc1 yc1Var = new yc1(this.k, hlVar);
        yc1Var.j = obj;
        return yc1Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        float fT;
        wl wlVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.i;
        if (i == 0) {
            k2.B(obj);
            wl wlVar2 = (wl) this.j;
            fT = k2.t(wlVar2.getCoroutineContext());
            wlVar = wlVar2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fT = this.h;
            wlVar = (wl) this.j;
            k2.B(obj);
        }
        while (wi0.K(wlVar)) {
            xc1 xc1Var = new xc1(this.k, fT);
            this.j = wlVar;
            this.h = fT;
            this.i = 1;
            pl plVar = this.e;
            g60.s(plVar);
            if (wk0.x(plVar).l(xc1Var, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return ie1.a;
    }
}
