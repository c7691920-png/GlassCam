package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class q11 extends z81 implements gx {
    public int h;
    public final /* synthetic */ ex i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q11(ex exVar, hl hlVar) {
        super(2, hlVar);
        this.i = exVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((q11) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new q11(this.i, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            this.h = 1;
            if (f60.p(16L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        return this.i.g(new Long(System.nanoTime()));
    }
}
