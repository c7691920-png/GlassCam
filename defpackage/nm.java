package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class nm extends z81 implements gx {
    public int h;
    public final /* synthetic */ om i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm(om omVar, hl hlVar) {
        super(2, hlVar);
        this.i = omVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((nm) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new nm(this.i, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
            return ie1.a;
        }
        k2.B(obj);
        yv0 yv0Var = new yv0();
        yv0 yv0Var2 = new yv0();
        yv0 yv0Var3 = new yv0();
        om omVar = this.i;
        a41 a41Var = omVar.q.a;
        te teVar = new te(yv0Var, yv0Var2, yv0Var3, omVar, 1);
        this.h = 1;
        a41Var.getClass();
        a41.k(a41Var, teVar, this);
        return coroutineSingletons;
    }
}
