package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class dn0 {
    public hn0 a;
    public s70 b = new b(10, this);
    public wl c;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(long j, long j2, il ilVar) {
        bn0 bn0Var;
        long j3;
        if (ilVar instanceof bn0) {
            bn0Var = (bn0) ilVar;
            int i = bn0Var.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                bn0Var.i = i - Integer.MIN_VALUE;
            } else {
                bn0Var = new bn0(this, ilVar);
            }
        } else {
            bn0Var = new bn0(this, ilVar);
        }
        bn0 bn0Var2 = bn0Var;
        Object objP = bn0Var2.g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = bn0Var2.i;
        if (i2 == 0) {
            k2.B(objP);
            hn0 hn0Var = this.a;
            hn0 hn0Var2 = null;
            if (hn0Var != null && hn0Var.p) {
                hn0Var2 = (hn0) go0.d(hn0Var);
            }
            if (hn0Var2 != null) {
                bn0Var2.i = 1;
                objP = hn0Var2.P(j, j2, bn0Var2);
                if (objP == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                j3 = 0;
            }
            return new cf1(j3);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        k2.B(objP);
        j3 = ((cf1) objP).a;
        return new cf1(j3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, il ilVar) {
        cn0 cn0Var;
        long j2;
        if (ilVar instanceof cn0) {
            cn0Var = (cn0) ilVar;
            int i = cn0Var.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                cn0Var.i = i - Integer.MIN_VALUE;
            } else {
                cn0Var = new cn0(this, ilVar);
            }
        } else {
            cn0Var = new cn0(this, ilVar);
        }
        Object objK = cn0Var.g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = cn0Var.i;
        if (i2 == 0) {
            k2.B(objK);
            hn0 hn0Var = this.a;
            hn0 hn0Var2 = null;
            if (hn0Var != null && hn0Var.p) {
                hn0Var2 = (hn0) go0.d(hn0Var);
            }
            if (hn0Var2 != null) {
                cn0Var.i = 1;
                objK = hn0Var2.K(j, cn0Var);
                if (objK == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                j2 = 0;
            }
            return new cf1(j2);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        k2.B(objK);
        j2 = ((cf1) objK).a;
        return new cf1(j2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [cx, s70] */
    public final wl c() {
        wl wlVar = (wl) this.b.a();
        if (wlVar != null) {
            return wlVar;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }
}
