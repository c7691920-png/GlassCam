package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class ya0 extends z81 implements gx {
    public int h;
    public final /* synthetic */ za0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya0(za0 za0Var, hl hlVar) {
        super(2, hlVar);
        this.i = za0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((ya0) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new ya0(this.i, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            c7 c7Var = this.i.v;
            Float f = new Float(0.0f);
            c71 c71VarO = vi1.O(0.0f, 400.0f, new Float(0.5f), 1);
            this.h = 1;
            if (k2.f(c7Var, f, c71VarO, this) == coroutineSingletons) {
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
