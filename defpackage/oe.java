package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class oe extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ pe j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe(pe peVar, hl hlVar) {
        super(2, hlVar);
        this.j = peVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((oe) h((hl) obj2, (tu) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        oe oeVar = new oe(this.j, hlVar);
        oeVar.i = obj;
        return oeVar;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            tu tuVar = (tu) this.i;
            this.h = 1;
            if (this.j.d(tuVar, this) == coroutineSingletons) {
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
