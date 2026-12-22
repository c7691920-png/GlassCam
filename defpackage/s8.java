package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class s8 implements nk0 {
    public boolean a;
    public xy0 b;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(il ilVar) {
        r8 r8Var;
        xy0 xy0Var;
        if (ilVar instanceof r8) {
            r8Var = (r8) ilVar;
            int i = r8Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                r8Var.j = i - Integer.MIN_VALUE;
            } else {
                r8Var = new r8(this, ilVar);
            }
        } else {
            r8Var = new r8(this, ilVar);
        }
        Object obj = r8Var.h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = r8Var.j;
        ie1 ie1Var = ie1.a;
        if (i2 == 0) {
            k2.B(obj);
            if (!this.a) {
                xy0 xy0Var2 = this.b;
                r8Var.g = xy0Var2;
                r8Var.j = 1;
                xy0 xy0Var3 = new xy0(f60.t(r8Var), CoroutineSingletons.e);
                this.b = xy0Var3;
                if (xy0Var3.a() == coroutineSingletons) {
                    return coroutineSingletons;
                }
                xy0Var = xy0Var2;
            }
            return ie1Var;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        xy0Var = r8Var.g;
        k2.B(obj);
        if (xy0Var != null) {
            xy0Var.o(ie1Var);
        }
        return ie1Var;
    }
}
