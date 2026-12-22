package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class hn0 extends ok0 implements fd1, an0 {
    public an0 q;
    public dn0 r;
    public final String s;

    public hn0(an0 an0Var, dn0 dn0Var) {
        this.q = an0Var;
        this.r = dn0Var == null ? new dn0() : dn0Var;
        this.s = "hn0";
    }

    @Override // defpackage.an0
    public final long G(long j, long j2, int i) {
        long jG = this.q.G(j, j2, i);
        boolean z = this.p;
        hn0 hn0Var = null;
        if (z && z) {
            hn0Var = (hn0) go0.d(this);
        }
        hn0 hn0Var2 = hn0Var;
        return io0.h(jG, hn0Var2 != null ? hn0Var2.G(io0.h(j, jG), io0.g(j2, jG), i) : 0L);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.an0
    public final Object K(long j, hl hlVar) {
        gn0 gn0Var;
        long j2;
        hn0 hn0Var;
        long j3;
        if (hlVar instanceof gn0) {
            gn0Var = (gn0) hlVar;
            int i = gn0Var.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                gn0Var.k = i - Integer.MIN_VALUE;
            } else {
                gn0Var = new gn0(this, (il) hlVar);
            }
        } else {
            gn0Var = new gn0(this, (il) hlVar);
        }
        Object objK = gn0Var.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = gn0Var.k;
        if (i2 != 0) {
            if (i2 == 1) {
                j = gn0Var.h;
                hn0Var = gn0Var.g;
                k2.B(objK);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j3 = gn0Var.h;
                k2.B(objK);
            }
            return new cf1(cf1.e(j3, ((cf1) objK).a));
        }
        k2.B(objK);
        boolean z = this.p;
        hn0 hn0Var2 = (z && z) ? (hn0) go0.d(this) : null;
        if (hn0Var2 != null) {
            gn0Var.g = this;
            gn0Var.h = j;
            gn0Var.k = 1;
            objK = hn0Var2.K(j, gn0Var);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
            hn0Var = this;
        } else {
            j2 = 0;
            hn0Var = this;
        }
        long j4 = j;
        j3 = j2;
        an0 an0Var = hn0Var.q;
        long jD = cf1.d(j4, j3);
        gn0Var.g = null;
        gn0Var.h = j3;
        gn0Var.k = 2;
        objK = an0Var.K(jD, gn0Var);
        if (objK == coroutineSingletons) {
            return coroutineSingletons;
        }
        return new cf1(cf1.e(j3, ((cf1) objK).a));
        j2 = ((cf1) objK).a;
        long j5 = j;
        j3 = j2;
        an0 an0Var2 = hn0Var.q;
        long jD2 = cf1.d(j5, j3);
        gn0Var.g = null;
        gn0Var.h = j3;
        gn0Var.k = 2;
        objK = an0Var2.K(jD2, gn0Var);
        if (objK == coroutineSingletons) {
            return coroutineSingletons;
        }
        return new cf1(cf1.e(j3, ((cf1) objK).a));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // defpackage.an0
    public final Object P(long j, long j2, hl hlVar) {
        fn0 fn0Var;
        long j3;
        long j4;
        hn0 hn0Var;
        long j5;
        long j6;
        long j7;
        if (hlVar instanceof fn0) {
            fn0Var = (fn0) hlVar;
            int i = fn0Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                fn0Var.l = i - Integer.MIN_VALUE;
            } else {
                fn0Var = new fn0(this, (il) hlVar);
            }
        } else {
            fn0Var = new fn0(this, (il) hlVar);
        }
        Object objP = fn0Var.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = fn0Var.l;
        if (i2 != 0) {
            if (i2 == 1) {
                long j8 = fn0Var.i;
                long j9 = fn0Var.h;
                hn0Var = fn0Var.g;
                k2.B(objP);
                j4 = j8;
                j3 = j9;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j7 = fn0Var.h;
                k2.B(objP);
            }
            j6 = ((cf1) objP).a;
            j5 = j7;
            return new cf1(cf1.e(j5, j6));
        }
        k2.B(objP);
        an0 an0Var = this.q;
        fn0Var.g = this;
        j3 = j;
        fn0Var.h = j3;
        j4 = j2;
        fn0Var.i = j4;
        fn0Var.l = 1;
        objP = an0Var.P(j, j2, fn0Var);
        if (objP == coroutineSingletons) {
            return coroutineSingletons;
        }
        hn0Var = this;
        long j10 = ((cf1) objP).a;
        boolean z = hn0Var.p;
        hn0 hn0Var2 = (z && z) ? (hn0) go0.d(hn0Var) : null;
        if (hn0Var2 != null) {
            long jE = cf1.e(j3, j10);
            long jD = cf1.d(j4, j10);
            fn0Var.g = null;
            fn0Var.h = j10;
            fn0Var.l = 2;
            objP = hn0Var2.P(jE, jD, fn0Var);
            if (objP == coroutineSingletons) {
                return coroutineSingletons;
            }
            j7 = j10;
            j6 = ((cf1) objP).a;
            j5 = j7;
        } else {
            j5 = j10;
            j6 = 0;
        }
        return new cf1(cf1.e(j5, j6));
    }

    @Override // defpackage.an0
    public final long o(long j, int i) {
        boolean z = this.p;
        hn0 hn0Var = null;
        if (z && z) {
            hn0Var = (hn0) go0.d(this);
        }
        long jO = hn0Var != null ? hn0Var.o(j, i) : 0L;
        return io0.h(jO, this.q.o(io0.g(j, jO), i));
    }

    @Override // defpackage.ok0
    public final void q0() {
        dn0 dn0Var = this.r;
        dn0Var.a = this;
        dn0Var.b = new b(11, this);
        dn0Var.c = m0();
    }

    @Override // defpackage.ok0
    public final void r0() {
        dn0 dn0Var = this.r;
        if (dn0Var.a == this) {
            dn0Var.a = null;
        }
    }

    @Override // defpackage.fd1
    public final Object s() {
        return this.s;
    }

    public final wl y0() {
        hn0 hn0Var = this.p ? (hn0) go0.d(this) : null;
        if (hn0Var != null) {
            return hn0Var.y0();
        }
        wl wlVar = this.r.c;
        if (wlVar != null) {
            return wlVar;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }
}
