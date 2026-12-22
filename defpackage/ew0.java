package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class ew0 {
    public final int a;
    public final hj b;
    public float c;

    public ew0(int i, hj hjVar) {
        this.a = i;
        this.b = hjVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(float f, il ilVar) {
        dw0 dw0Var;
        ew0 ew0Var;
        if (ilVar instanceof dw0) {
            dw0Var = (dw0) ilVar;
            int i = dw0Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                dw0Var.j = i - Integer.MIN_VALUE;
            } else {
                dw0Var = new dw0(this, ilVar);
            }
        } else {
            dw0Var = new dw0(this, ilVar);
        }
        Object objF = dw0Var.h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = dw0Var.j;
        if (i2 == 0) {
            k2.B(objF);
            Float f2 = new Float(f);
            dw0Var.g = this;
            dw0Var.j = 1;
            objF = this.b.f(f2, dw0Var);
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
            ew0Var = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ew0Var = dw0Var.g;
            k2.B(objF);
        }
        ew0Var.c += ((Number) objF).floatValue();
        return ie1.a;
    }
}
