package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ad1 {
    public final q7 a;
    public final ad1 b;
    public final String c;
    public final qr0 d;
    public final qr0 e;
    public final pr0 f;
    public final pr0 g;
    public final qr0 h;
    public final n61 i;
    public final n61 j;
    public final qr0 k;

    public ad1(q7 q7Var, ad1 ad1Var, String str) {
        this.a = q7Var;
        this.b = ad1Var;
        this.c = str;
        Object objC = c();
        d2 d2Var = d2.M;
        this.d = wk0.E(objC, d2Var);
        this.e = wk0.E(new vc1(c(), c()), d2Var);
        int i = u1.b;
        this.f = new pr0(0L);
        this.g = new pr0(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.h = wk0.E(bool, d2Var);
        this.i = new n61();
        this.j = new n61();
        this.k = wk0.E(bool, d2Var);
        wk0.u(new q6(this, 1));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008d  */
    /* JADX WARN: Code duplicated, block: B:41:0x009b  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dd  */
    public final void a(Boolean bool, sj sjVar, int i) {
        int i2;
        Object objK;
        w4 w4Var;
        gl glVar;
        boolean zH;
        Object objK2;
        ex exVar;
        boolean zF;
        Object objK3;
        sjVar.V(-1493585151);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? sjVar.f(bool) : sjVar.h(bool) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= sjVar.f(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && sjVar.B()) {
            sjVar.P();
        } else if (g()) {
            sjVar.U(1823992347);
            sjVar.p(false);
        } else {
            sjVar.U(1822507602);
            l(bool);
            if (bool.equals(c())) {
                pr0 pr0Var = this.g;
                if ((((a61) x51.t(pr0Var.e, pr0Var)).c != Long.MIN_VALUE) || ((Boolean) this.h.getValue()).booleanValue()) {
                    sjVar.U(1822738893);
                    objK = sjVar.K();
                    w4Var = nj.a;
                    if (objK == w4Var) {
                        fk fkVar = new fk(g60.B(sjVar));
                        sjVar.d0(fkVar);
                        objK = fkVar;
                    }
                    glVar = ((fk) objK).d;
                    zH = sjVar.h(glVar) | ((i2 & 112) == 32);
                    objK2 = sjVar.K();
                    if (zH || objK2 == w4Var) {
                        objK2 = new f4(21, glVar, this);
                        sjVar.d0(objK2);
                    }
                    exVar = (ex) objK2;
                    zF = sjVar.f(glVar) | sjVar.f(this);
                    objK3 = sjVar.K();
                    if (zF || objK3 == w4Var) {
                        objK3 = new qo(exVar);
                        sjVar.d0(objK3);
                    }
                    sjVar.p(false);
                } else {
                    sjVar.U(1823982427);
                    sjVar.p(false);
                }
            } else {
                sjVar.U(1822738893);
                objK = sjVar.K();
                w4Var = nj.a;
                if (objK == w4Var) {
                    fk fkVar2 = new fk(g60.B(sjVar));
                    sjVar.d0(fkVar2);
                    objK = fkVar2;
                }
                glVar = ((fk) objK).d;
                zH = sjVar.h(glVar) | ((i2 & 112) == 32);
                objK2 = sjVar.K();
                if (zH) {
                    objK2 = new f4(21, glVar, this);
                    sjVar.d0(objK2);
                } else {
                    objK2 = new f4(21, glVar, this);
                    sjVar.d0(objK2);
                }
                exVar = (ex) objK2;
                zF = sjVar.f(glVar) | sjVar.f(this);
                objK3 = sjVar.K();
                if (zF) {
                    objK3 = new qo(exVar);
                    sjVar.d0(objK3);
                } else {
                    objK3 = new qo(exVar);
                    sjVar.d0(objK3);
                }
                sjVar.p(false);
            }
            sjVar.p(false);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new d4(this, bool, i, 7);
        }
    }

    public final long b() {
        n61 n61Var = this.i;
        int size = n61Var.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            pr0 pr0Var = ((wc1) n61Var.get(i)).m;
            jMax = Math.max(jMax, ((a61) x51.t(pr0Var.e, pr0Var)).c);
        }
        n61 n61Var2 = this.j;
        int size2 = n61Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            jMax = Math.max(jMax, ((ad1) n61Var2.get(i2)).b());
        }
        return jMax;
    }

    public final Object c() {
        return ((qr0) this.a.f).getValue();
    }

    public final boolean d() {
        n61 n61Var = this.i;
        int size = n61Var.size();
        for (int i = 0; i < size; i++) {
            ((wc1) n61Var.get(i)).getClass();
        }
        n61 n61Var2 = this.j;
        int size2 = n61Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((ad1) n61Var2.get(i2)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        ad1 ad1Var = this.b;
        if (ad1Var != null) {
            return ad1Var.e();
        }
        pr0 pr0Var = this.f;
        return ((a61) x51.t(pr0Var.e, pr0Var)).c;
    }

    public final vc1 f() {
        return (vc1) this.e.getValue();
    }

    public final boolean g() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    public final void h(long j, boolean z) {
        pr0 pr0Var = this.g;
        long j2 = ((a61) x51.t(pr0Var.e, pr0Var)).c;
        q7 q7Var = this.a;
        if (j2 == Long.MIN_VALUE) {
            pr0Var.g(j);
            ((qr0) q7Var.e).setValue(Boolean.TRUE);
        } else {
            qr0 qr0Var = (qr0) q7Var.e;
            if (!((Boolean) qr0Var.getValue()).booleanValue()) {
                qr0Var.setValue(Boolean.TRUE);
            }
        }
        this.h.setValue(Boolean.FALSE);
        n61 n61Var = this.i;
        int size = n61Var.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            wc1 wc1Var = (wc1) n61Var.get(i);
            boolean zBooleanValue = ((Boolean) wc1Var.h.getValue()).booleanValue();
            qr0 qr0Var2 = wc1Var.h;
            if (!zBooleanValue) {
                long jC = z ? wc1Var.a().c() : j;
                wc1Var.k.setValue(wc1Var.a().b(jC));
                wc1Var.l = wc1Var.a().g(jC);
                if (wc1Var.a().f(jC)) {
                    qr0Var2.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) qr0Var2.getValue()).booleanValue()) {
                z2 = false;
            }
        }
        n61 n61Var2 = this.j;
        int size2 = n61Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ad1 ad1Var = (ad1) n61Var2.get(i2);
            if (!g60.p(ad1Var.d.getValue(), ad1Var.c())) {
                ad1Var.h(j, z);
            }
            if (!g60.p(ad1Var.d.getValue(), ad1Var.c())) {
                z2 = false;
            }
        }
        if (z2) {
            i();
        }
    }

    public final void i() {
        this.g.g(Long.MIN_VALUE);
        q7 q7Var = this.a;
        ((qr0) q7Var.f).setValue(this.d.getValue());
        if (this.b == null) {
            this.f.g(0L);
        }
        ((qr0) q7Var.e).setValue(Boolean.FALSE);
        n61 n61Var = this.j;
        int size = n61Var.size();
        for (int i = 0; i < size; i++) {
            ((ad1) n61Var.get(i)).i();
        }
    }

    public final void j() {
        n61 n61Var = this.i;
        int size = n61Var.size();
        for (int i = 0; i < size; i++) {
            ((wc1) n61Var.get(i)).i.h(-2.0f);
        }
        n61 n61Var2 = this.j;
        int size2 = n61Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((ad1) n61Var2.get(i2)).j();
        }
    }

    public final void k(Object obj, Object obj2) {
        this.g.g(Long.MIN_VALUE);
        q7 q7Var = this.a;
        ((qr0) q7Var.e).setValue(Boolean.FALSE);
        boolean zG = g();
        qr0 qr0Var = this.d;
        if (!zG || !g60.p(c(), obj) || !g60.p(qr0Var.getValue(), obj2)) {
            if (!g60.p(c(), obj)) {
                ((qr0) q7Var.f).setValue(obj);
            }
            qr0Var.setValue(obj2);
            this.k.setValue(Boolean.TRUE);
            this.e.setValue(new vc1(obj, obj2));
        }
        n61 n61Var = this.j;
        int size = n61Var.size();
        for (int i = 0; i < size; i++) {
            ad1 ad1Var = (ad1) n61Var.get(i);
            g60.t(ad1Var, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (ad1Var.g()) {
                ad1Var.k(ad1Var.c(), ad1Var.d.getValue());
            }
        }
        n61 n61Var2 = this.i;
        int size2 = n61Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((wc1) n61Var2.get(i2)).c();
        }
    }

    public final void l(Object obj) {
        qr0 qr0Var = this.d;
        if (g60.p(qr0Var.getValue(), obj)) {
            return;
        }
        this.e.setValue(new vc1(qr0Var.getValue(), obj));
        if (!g60.p(c(), qr0Var.getValue())) {
            ((qr0) this.a.f).setValue(qr0Var.getValue());
        }
        qr0Var.setValue(obj);
        pr0 pr0Var = this.g;
        if (((a61) x51.t(pr0Var.e, pr0Var)).c == Long.MIN_VALUE) {
            this.h.setValue(Boolean.TRUE);
        }
        j();
    }

    public final String toString() {
        n61 n61Var = this.i;
        int size = n61Var.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((wc1) n61Var.get(i)) + ", ";
        }
        return str;
    }
}
