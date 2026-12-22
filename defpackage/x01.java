package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class x01 implements an0 {
    public final p11 d;
    public boolean e;

    public x01(p11 p11Var, boolean z) {
        this.d = p11Var;
        this.e = z;
    }

    @Override // defpackage.an0
    public final long G(long j, long j2, int i) {
        if (!this.e) {
            return 0L;
        }
        p11 p11Var = this.d;
        if (p11Var.a.e()) {
            return 0L;
        }
        return p11Var.g(p11Var.c(p11Var.a.c(p11Var.c(p11Var.f(j2)))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.an0
    public final Object P(long j, long j2, hl hlVar) {
        w01 w01Var;
        long jD;
        if (hlVar instanceof w01) {
            w01Var = (w01) hlVar;
            int i = w01Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                w01Var.j = i - Integer.MIN_VALUE;
            } else {
                w01Var = new w01(this, (il) hlVar);
            }
        } else {
            w01Var = new w01(this, (il) hlVar);
        }
        Object objB = w01Var.h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = w01Var.j;
        if (i2 == 0) {
            k2.B(objB);
            if (this.e) {
                w01Var.g = j2;
                w01Var.j = 1;
                objB = this.d.b(j2, w01Var);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                jD = 0;
            }
            return new cf1(jD);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j2 = w01Var.g;
        k2.B(objB);
        jD = cf1.d(j2, ((cf1) objB).a);
        return new cf1(jD);
    }
}
