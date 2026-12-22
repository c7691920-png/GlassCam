package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class h extends z81 implements gx {
    public int h;
    public final /* synthetic */ dg i;
    public final /* synthetic */ ju0 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(dg dgVar, ju0 ju0Var, hl hlVar) {
        super(2, hlVar);
        this.i = dgVar;
        this.j = ju0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((h) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new h(this.i, this.j, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            ol0 ol0Var = this.i.s;
            if (ol0Var != null) {
                ku0 ku0Var = new ku0(this.j);
                this.h = 1;
                if (ol0Var.a(ku0Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
