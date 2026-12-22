package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qv {
    public static final qv b = new qv();
    public static final qv c = new qv();
    public final lm0 a = new lm0(new rv[16]);

    public final boolean a(ex exVar) {
        if (this == b) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this == c) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        lm0 lm0Var = this.a;
        if (!lm0Var.l()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
        }
        int i = lm0Var.f;
        if (i <= 0) {
            return false;
        }
        Object[] objArr = lm0Var.d;
        int i2 = 0;
        boolean z = false;
        do {
            ok0 ok0Var = ((ok0) ((rv) objArr[i2])).d;
            if (!ok0Var.p) {
                throw new IllegalStateException("visitChildren called on an unattached node");
            }
            lm0 lm0Var2 = new lm0(new ok0[16]);
            ok0 ok0Var2 = ok0Var.i;
            if (ok0Var2 == null) {
                g60.i(lm0Var2, ok0Var);
            } else {
                lm0Var2.b(ok0Var2);
            }
            while (lm0Var2.l()) {
                ok0 ok0VarN = (ok0) lm0Var2.n(lm0Var2.f - 1);
                if ((ok0VarN.g & 1024) == 0) {
                    g60.i(lm0Var2, ok0VarN);
                } else {
                    while (ok0VarN != null) {
                        if ((ok0VarN.f & 1024) != 0) {
                            lm0 lm0Var3 = null;
                            while (ok0VarN != null) {
                                if (ok0VarN instanceof sv) {
                                    sv svVar = (sv) ok0VarN;
                                    if (svVar.y0().a ? ((Boolean) exVar.g(svVar)).booleanValue() : k2.p(svVar, 7, exVar)) {
                                        z = true;
                                        break;
                                    }
                                } else if (((ok0VarN.f & 1024) != 0) && (ok0VarN instanceof nn)) {
                                    int i3 = 0;
                                    for (ok0 ok0Var3 = ((nn) ok0VarN).r; ok0Var3 != null; ok0Var3 = ok0Var3.i) {
                                        if ((ok0Var3.f & 1024) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                ok0VarN = ok0Var3;
                                            } else {
                                                if (lm0Var3 == null) {
                                                    lm0Var3 = new lm0(new ok0[16]);
                                                }
                                                if (ok0VarN != null) {
                                                    lm0Var3.b(ok0VarN);
                                                    ok0VarN = null;
                                                }
                                                lm0Var3.b(ok0Var3);
                                            }
                                        }
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                ok0VarN = g60.n(lm0Var3);
                            }
                            break;
                        }
                        ok0VarN = ok0VarN.i;
                    }
                }
            }
            i2++;
        } while (i2 < i);
        return z;
    }
}
