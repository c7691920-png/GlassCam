package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface rk0 extends tk0, mn {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [cx, s70] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [ok0] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [ok0] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [lm0] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [mn, rk0] */
    @Override // defpackage.tk0
    default Object c(cv0 cv0Var) {
        xj xjVar;
        ok0 ok0Var = ((ok0) this).d;
        boolean z = ok0Var.p;
        if (!z) {
            g60.Y("ModifierLocal accessed from an unattached node");
            throw null;
        }
        if (!z) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        ok0 ok0Var2 = ok0Var.h;
        l80 l80VarU = g60.U(this);
        while (l80VarU != null) {
            if ((((ok0) l80VarU.B.f).g & 32) != 0) {
                while (ok0Var2 != null) {
                    if ((ok0Var2.f & 32) != 0) {
                        ?? N = ok0Var2;
                        ?? lm0Var = 0;
                        while (N != 0) {
                            if (N instanceof rk0) {
                                rk0 rk0Var = (rk0) N;
                                if (rk0Var.i().n(cv0Var)) {
                                    return rk0Var.i().s(cv0Var);
                                }
                            } else if ((N.f & 32) != 0 && (N instanceof nn)) {
                                ok0 ok0Var3 = ((nn) N).r;
                                int i = 0;
                                N = N;
                                lm0Var = lm0Var;
                                while (ok0Var3 != null) {
                                    if ((ok0Var3.f & 32) != 0) {
                                        i++;
                                        lm0Var = lm0Var;
                                        if (i == 1) {
                                            N = ok0Var3;
                                        } else {
                                            if (lm0Var == 0) {
                                                lm0Var = new lm0(new ok0[16]);
                                            }
                                            if (N != 0) {
                                                lm0Var.b(N);
                                                N = 0;
                                            }
                                            lm0Var.b(ok0Var3);
                                        }
                                    }
                                    ok0Var3 = ok0Var3.i;
                                    N = N;
                                    lm0Var = lm0Var;
                                }
                                if (i == 1) {
                                }
                            }
                            N = g60.n(lm0Var);
                        }
                    }
                    ok0Var2 = ok0Var2.h;
                }
            }
            l80VarU = l80VarU.s();
            ok0Var2 = (l80VarU == null || (xjVar = l80VarU.B) == null) ? null : (o91) xjVar.e;
        }
        return cv0Var.a.a();
    }

    default vi1 i() {
        return sr.j;
    }
}
