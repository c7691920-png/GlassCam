package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class gq extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ iq j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gq(iq iqVar, long j, hl hlVar) {
        super(2, hlVar);
        this.j = iqVar;
        this.k = j;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((gq) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        gq gqVar = new gq(this.j, this.k, hlVar);
        gqVar.i = obj;
        return gqVar;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            wl wlVar = (wl) this.i;
            hx hxVar = this.j.D;
            io0 io0Var = new io0(this.k);
            this.h = 1;
            if (hxVar.e(wlVar, io0Var, this) == coroutineSingletons) {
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
