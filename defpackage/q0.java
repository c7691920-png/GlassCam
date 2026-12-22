package defpackage;

import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class q0 extends o0 {
    public static q0 e;
    public kb1 c;
    public b21 d;

    @Override // defpackage.o0
    public final int[] a(int i) {
        int iB;
        if (c().length() <= 0 || i >= c().length()) {
            return null;
        }
        try {
            b21 b21Var = this.d;
            if (b21Var == null) {
                g60.b0("node");
                throw null;
            }
            int iRound = Math.round(b21Var.e().b());
            if (i <= 0) {
                i = 0;
            }
            kb1 kb1Var = this.c;
            if (kb1Var == null) {
                g60.b0("layoutResult");
                throw null;
            }
            int iA = kb1Var.a(i);
            kb1 kb1Var2 = this.c;
            if (kb1Var2 == null) {
                g60.b0("layoutResult");
                throw null;
            }
            float fD = kb1Var2.d(iA) + iRound;
            kb1 kb1Var3 = this.c;
            if (kb1Var3 == null) {
                g60.b0("layoutResult");
                throw null;
            }
            if (kb1Var3 == null) {
                g60.b0("layoutResult");
                throw null;
            }
            if (fD < kb1Var3.d(kb1Var3.b.f - 1)) {
                kb1 kb1Var4 = this.c;
                if (kb1Var4 == null) {
                    g60.b0("layoutResult");
                    throw null;
                }
                iB = kb1Var4.b(fD);
            } else {
                kb1 kb1Var5 = this.c;
                if (kb1Var5 == null) {
                    g60.b0("layoutResult");
                    throw null;
                }
                iB = kb1Var5.b.f;
            }
            return b(i, e(iB - 1, ResolvedTextDirection.d) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // defpackage.o0
    public final int[] d(int i) {
        int iB;
        if (c().length() <= 0 || i <= 0) {
            return null;
        }
        try {
            b21 b21Var = this.d;
            if (b21Var == null) {
                g60.b0("node");
                throw null;
            }
            int iRound = Math.round(b21Var.e().b());
            int length = c().length();
            if (length <= i) {
                i = length;
            }
            kb1 kb1Var = this.c;
            if (kb1Var == null) {
                g60.b0("layoutResult");
                throw null;
            }
            int iA = kb1Var.a(i);
            kb1 kb1Var2 = this.c;
            if (kb1Var2 == null) {
                g60.b0("layoutResult");
                throw null;
            }
            float fD = kb1Var2.d(iA) - iRound;
            if (fD > 0.0f) {
                kb1 kb1Var3 = this.c;
                if (kb1Var3 == null) {
                    g60.b0("layoutResult");
                    throw null;
                }
                iB = kb1Var3.b(fD);
            } else {
                iB = 0;
            }
            if (i == c().length() && iB < iA) {
                iB++;
            }
            return b(e(iB, ResolvedTextDirection.e), i);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final int e(int i, ResolvedTextDirection resolvedTextDirection) {
        kb1 kb1Var = this.c;
        if (kb1Var == null) {
            g60.b0("layoutResult");
            throw null;
        }
        int iC = kb1Var.c(i);
        kb1 kb1Var2 = this.c;
        if (kb1Var2 == null) {
            g60.b0("layoutResult");
            throw null;
        }
        if (resolvedTextDirection != kb1Var2.e(iC)) {
            kb1 kb1Var3 = this.c;
            if (kb1Var3 != null) {
                return kb1Var3.c(i);
            }
            g60.b0("layoutResult");
            throw null;
        }
        kb1 kb1Var4 = this.c;
        if (kb1Var4 == null) {
            g60.b0("layoutResult");
            throw null;
        }
        fl0 fl0Var = kb1Var4.b;
        fl0Var.b(i);
        ArrayList arrayList = fl0Var.h;
        hr0 hr0Var = (hr0) arrayList.get(hl0.e(i, arrayList));
        return (hr0Var.a.d.e(i - hr0Var.d) + hr0Var.b) - 1;
    }
}
