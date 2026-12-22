package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class ne extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ pe j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne(pe peVar, hl hlVar) {
        super(2, hlVar);
        this.j = peVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((ne) h((hl) obj2, (su0) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        ne neVar = new ne(this.j, hlVar);
        neVar.i = obj;
        return neVar;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        ie1 ie1Var = ie1.a;
        if (i == 0) {
            k2.B(obj);
            su0 su0Var = (su0) this.i;
            this.h = 1;
            pe peVar = this.j;
            peVar.getClass();
            Object objD = peVar.d(new p21(su0Var), this);
            if (objD != coroutineSingletons) {
                objD = ie1Var;
            }
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        return ie1Var;
    }
}
