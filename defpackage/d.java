package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class d extends z81 implements gx {
    public int h;
    public final /* synthetic */ ol0 i;
    public final /* synthetic */ b40 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ol0 ol0Var, b40 b40Var, hl hlVar) {
        super(2, hlVar);
        this.i = ol0Var;
        this.j = b40Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((d) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new d(this.i, this.j, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            this.h = 1;
            if (this.i.a(this.j, this) == coroutineSingletons) {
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
