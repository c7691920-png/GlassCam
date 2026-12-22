package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hw implements fw {
    public final d2 a;
    public final et0 b;
    public final q7 c;
    public final lw d;
    public final d1 e;

    public hw(d2 d2Var, v4 v4Var) {
        q7 q7Var = iw.a;
        q7 q7Var2 = iw.a;
        or orVar = or.d;
        lw lwVar = new lw();
        ti0 ti0Var = lo.a;
        kw kwVar = lw.a;
        kwVar.getClass();
        wi0.g(g60.R(kwVar, ti0Var).u(orVar).u(new u81(null)));
        d1 d1Var = new d1(16);
        this.a = d2Var;
        this.b = v4Var;
        this.c = q7Var;
        this.d = lwVar;
        this.e = d1Var;
        new h2(10, this);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final xd1 a(wd1 wd1Var) {
        xd1 xd1Var;
        q7 q7Var = this.c;
        f4 f4Var = new f4(14, this, wd1Var);
        synchronized (((it0) q7Var.e)) {
            xd1Var = (xd1) ((kr) q7Var.f).a(wd1Var);
            if (xd1Var == null) {
                try {
                    xd1Var = (xd1) f4Var.g(new f4(24, q7Var, wd1Var));
                    synchronized (((it0) q7Var.e)) {
                        if (((kr) q7Var.f).a(wd1Var) == null && xd1Var.e) {
                            ((kr) q7Var.f).b(wd1Var, xd1Var);
                        }
                    }
                } catch (Exception e) {
                    throw new IllegalStateException("Could not load font", e);
                }
            } else if (!xd1Var.e) {
                xd1Var = (xd1) f4Var.g(new f4(24, q7Var, wd1Var));
                synchronized (((it0) q7Var.e)) {
                    if (((kr) q7Var.f).a(wd1Var) == null) {
                        ((kr) q7Var.f).b(wd1Var, xd1Var);
                    }
                }
            }
        }
        return xd1Var;
    }

    public final xd1 b(gw gwVar, vw vwVar, int i, int i2) {
        et0 et0Var = this.b;
        et0Var.getClass();
        vw vwVarA = et0Var.a(vwVar);
        this.a.getClass();
        return a(new wd1(gwVar, vwVarA, i, i2, null));
    }
}
