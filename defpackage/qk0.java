package defpackage;

import androidx.compose.ui.platform.AndroidComposeView;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class qk0 {
    public final AndroidComposeView a;
    public final lm0 b = new lm0(new y8[16]);
    public final lm0 c = new lm0(new cv0[16]);
    public final lm0 d = new lm0(new l80[16]);
    public final lm0 e = new lm0(new cv0[16]);
    public boolean f;

    public qk0(AndroidComposeView androidComposeView) {
        this.a = androidComposeView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [ok0] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [ok0] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [lm0] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static void b(ok0 ok0Var, cv0 cv0Var, HashSet hashSet) {
        ok0 ok0Var2 = ok0Var.d;
        if (!ok0Var2.p) {
            g60.Z("visitSubtreeIf called on an unattached node");
            throw null;
        }
        lm0 lm0Var = new lm0(new ok0[16]);
        ok0 ok0Var3 = ok0Var2.i;
        if (ok0Var3 == null) {
            g60.i(lm0Var, ok0Var2);
        } else {
            lm0Var.b(ok0Var3);
        }
        while (lm0Var.l()) {
            ok0 ok0Var4 = (ok0) lm0Var.n(lm0Var.f - 1);
            if ((ok0Var4.g & 32) != 0) {
                ok0 ok0Var5 = ok0Var4;
                while (true) {
                    if (ok0Var5 != null) {
                        if ((ok0Var5.f & 32) != 0) {
                            ?? lm0Var2 = 0;
                            ?? N = ok0Var5;
                            while (N != 0) {
                                if (N instanceof rk0) {
                                    rk0 rk0Var = (rk0) N;
                                    if (rk0Var instanceof y8) {
                                        y8 y8Var = (y8) rk0Var;
                                        if ((y8Var.q instanceof n50) && y8Var.s.contains(cv0Var)) {
                                            hashSet.add(rk0Var);
                                        }
                                    }
                                    if (rk0Var.i().n(cv0Var)) {
                                        break;
                                    }
                                } else if ((N.f & 32) != 0 && (N instanceof nn)) {
                                    ok0 ok0Var6 = ((nn) N).r;
                                    int i = 0;
                                    N = N;
                                    lm0Var2 = lm0Var2;
                                    while (ok0Var6 != null) {
                                        if ((ok0Var6.f & 32) != 0) {
                                            i++;
                                            lm0Var2 = lm0Var2;
                                            if (i == 1) {
                                                N = ok0Var6;
                                            } else {
                                                if (lm0Var2 == 0) {
                                                    lm0Var2 = new lm0(new ok0[16]);
                                                }
                                                if (N != 0) {
                                                    lm0Var2.b(N);
                                                    N = 0;
                                                }
                                                lm0Var2.b(ok0Var6);
                                            }
                                        }
                                        ok0Var6 = ok0Var6.i;
                                        N = N;
                                        lm0Var2 = lm0Var2;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                N = g60.n(lm0Var2);
                            }
                        }
                        ok0Var5 = ok0Var5.i;
                    }
                }
            }
            g60.i(lm0Var, ok0Var4);
        }
    }

    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        b bVar = new b(9, this);
        lm0 lm0Var = this.a.s0;
        if (lm0Var.h(bVar)) {
            return;
        }
        lm0Var.b(bVar);
    }
}
