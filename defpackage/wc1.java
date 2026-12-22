package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wc1 implements m71 {
    public final q7 d;
    public final qr0 e;
    public final qr0 f;
    public final qr0 g;
    public final qr0 h;
    public final nr0 i;
    public boolean j;
    public final qr0 k;
    public h7 l;
    public final pr0 m;
    public boolean n;
    public final c71 o;
    public final /* synthetic */ ad1 p;

    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.util.Map] */
    public wc1(ad1 ad1Var, Object obj, h7 h7Var, q7 q7Var) {
        this.p = ad1Var;
        this.d = q7Var;
        d2 d2Var = d2.M;
        qr0 qr0VarE = wk0.E(obj, d2Var);
        this.e = qr0VarE;
        Object objG = null;
        this.f = wk0.E(vi1.O(0.0f, 0.0f, null, 7), d2Var);
        this.g = wk0.E(new oa1(b(), q7Var, obj, qr0VarE.getValue(), h7Var), d2Var);
        this.h = wk0.E(Boolean.TRUE, d2Var);
        this.i = en0.t(-1.0f);
        this.k = wk0.E(obj, d2Var);
        this.l = h7Var;
        long jC = a().c();
        int i = u1.b;
        this.m = new pr0(jC);
        Float f = (Float) ng1.a.get(q7Var);
        if (f != null) {
            float fFloatValue = f.floatValue();
            h7 h7Var2 = (h7) ((ex) q7Var.e).g(obj);
            int iB = h7Var2.b();
            for (int i2 = 0; i2 < iB; i2++) {
                h7Var2.e(fFloatValue, i2);
            }
            objG = ((ex) this.d.f).g(h7Var2);
        }
        this.o = vi1.O(0.0f, 0.0f, objG, 3);
    }

    public final oa1 a() {
        return (oa1) this.g.getValue();
    }

    public final gu b() {
        return (gu) this.f.getValue();
    }

    public final void c() {
        if (this.i.g() == -1.0f) {
            this.n = true;
            boolean zP = g60.p(a().c, a().d);
            qr0 qr0Var = this.k;
            if (zP) {
                qr0Var.setValue(a().c);
            } else {
                qr0Var.setValue(a().b(0L));
                this.l = a().g(0L);
            }
        }
    }

    public final void e(Object obj, boolean z) {
        qr0 qr0Var = this.e;
        boolean zP = g60.p(null, qr0Var.getValue());
        pr0 pr0Var = this.m;
        qr0 qr0Var2 = this.g;
        q7 q7Var = this.d;
        if (zP) {
            qr0Var2.setValue(new oa1(this.o, q7Var, obj, obj, this.l.c()));
            this.j = true;
            pr0Var.g(a().c());
            return;
        }
        gu guVarB = (!z || this.n || (b() instanceof c71)) ? b() : this.o;
        ad1 ad1Var = this.p;
        long jMax = 0;
        qr0Var2.setValue(new oa1(ad1Var.e() <= 0 ? guVarB : new h71(guVarB, ad1Var.e()), q7Var, obj, qr0Var.getValue(), this.l));
        pr0Var.g(a().c());
        this.j = false;
        Boolean bool = Boolean.TRUE;
        qr0 qr0Var3 = ad1Var.h;
        qr0Var3.setValue(bool);
        if (ad1Var.g()) {
            n61 n61Var = ad1Var.i;
            int size = n61Var.size();
            for (int i = 0; i < size; i++) {
                wc1 wc1Var = (wc1) n61Var.get(i);
                pr0 pr0Var2 = wc1Var.m;
                jMax = Math.max(jMax, ((a61) x51.t(pr0Var2.e, pr0Var2)).c);
                wc1Var.c();
            }
            qr0Var3.setValue(Boolean.FALSE);
        }
    }

    public final void f(Object obj, Object obj2, gu guVar) {
        this.e.setValue(obj2);
        this.f.setValue(guVar);
        if (g60.p(a().d, obj) && g60.p(a().c, obj2)) {
            return;
        }
        e(obj, false);
    }

    @Override // defpackage.m71
    public final Object getValue() {
        return this.k.getValue();
    }

    public final String toString() {
        return "current value: " + this.k.getValue() + ", target: " + this.e.getValue() + ", spec: " + b();
    }
}
