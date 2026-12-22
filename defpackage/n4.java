package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class n4 extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ o4 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(o4 o4Var, hl hlVar) {
        super(2, hlVar);
        this.j = o4Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((n4) h((hl) obj2, (g91) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        n4 n4Var = new n4(this.j, hlVar);
        n4Var.i = obj;
        return n4Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            g91 g91Var = (g91) this.i;
            m4 m4Var = new m4(this.j, null);
            this.h = 1;
            if (vi1.k(g91Var, m4Var, this) == coroutineSingletons) {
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
