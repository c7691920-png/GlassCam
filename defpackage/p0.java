package defpackage;

import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.text.BreakIterator;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends o0 {
    public static p0 e;
    public static p0 f;
    public static p0 g;
    public final /* synthetic */ int c;
    public Object d;

    @Override // defpackage.o0
    public final int[] a(int i) {
        int iA;
        switch (this.c) {
            case 0:
                int length = c().length();
                if (length <= 0 || i >= length) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        g60.b0("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.d;
                        if (breakIterator2 == null) {
                            g60.b0("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return b(i, iFollowing);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        g60.b0("impl");
                        throw null;
                    }
                    i = breakIterator3.following(i);
                } while (i != -1);
                return null;
            case 1:
                if (c().length() <= 0 || i >= c().length()) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                while (!h(i) && (!h(i) || (i != 0 && h(i - 1)))) {
                    BreakIterator breakIterator4 = (BreakIterator) this.d;
                    if (breakIterator4 == null) {
                        g60.b0("impl");
                        throw null;
                    }
                    i = breakIterator4.following(i);
                    if (i == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.d;
                if (breakIterator5 == null) {
                    g60.b0("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator5.following(i);
                if (iFollowing2 == -1 || !g(iFollowing2)) {
                    return null;
                }
                return b(i, iFollowing2);
            default:
                if (c().length() <= 0 || i >= c().length()) {
                    return null;
                }
                ResolvedTextDirection resolvedTextDirection = ResolvedTextDirection.e;
                if (i < 0) {
                    kb1 kb1Var = (kb1) this.d;
                    if (kb1Var == null) {
                        g60.b0("layoutResult");
                        throw null;
                    }
                    iA = kb1Var.a(0);
                } else {
                    kb1 kb1Var2 = (kb1) this.d;
                    if (kb1Var2 == null) {
                        g60.b0("layoutResult");
                        throw null;
                    }
                    int iA2 = kb1Var2.a(i);
                    iA = e(iA2, resolvedTextDirection) == i ? iA2 : iA2 + 1;
                }
                kb1 kb1Var3 = (kb1) this.d;
                if (kb1Var3 == null) {
                    g60.b0("layoutResult");
                    throw null;
                }
                if (iA >= kb1Var3.b.f) {
                    return null;
                }
                return b(e(iA, resolvedTextDirection), e(iA, ResolvedTextDirection.d) + 1);
        }
    }

    @Override // defpackage.o0
    public final int[] d(int i) {
        int iA;
        switch (this.c) {
            case 0:
                int length = c().length();
                if (length <= 0 || i <= 0) {
                    return null;
                }
                if (i > length) {
                    i = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        g60.b0("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.d;
                        if (breakIterator2 == null) {
                            g60.b0("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return b(iPreceding, i);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        g60.b0("impl");
                        throw null;
                    }
                    i = breakIterator3.preceding(i);
                } while (i != -1);
                return null;
            case 1:
                int length2 = c().length();
                if (length2 <= 0 || i <= 0) {
                    return null;
                }
                if (i > length2) {
                    i = length2;
                }
                while (i > 0 && !h(i - 1) && !g(i)) {
                    BreakIterator breakIterator4 = (BreakIterator) this.d;
                    if (breakIterator4 == null) {
                        g60.b0("impl");
                        throw null;
                    }
                    i = breakIterator4.preceding(i);
                    if (i == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.d;
                if (breakIterator5 == null) {
                    g60.b0("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator5.preceding(i);
                if (iPreceding2 == -1 || !h(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !h(iPreceding2 - 1)) {
                    return b(iPreceding2, i);
                }
                return null;
            default:
                if (c().length() <= 0 || i <= 0) {
                    return null;
                }
                int length3 = c().length();
                ResolvedTextDirection resolvedTextDirection = ResolvedTextDirection.d;
                if (i > length3) {
                    kb1 kb1Var = (kb1) this.d;
                    if (kb1Var == null) {
                        g60.b0("layoutResult");
                        throw null;
                    }
                    iA = kb1Var.a(c().length());
                } else {
                    kb1 kb1Var2 = (kb1) this.d;
                    if (kb1Var2 == null) {
                        g60.b0("layoutResult");
                        throw null;
                    }
                    int iA2 = kb1Var2.a(i);
                    iA = e(iA2, resolvedTextDirection) + 1 == i ? iA2 : iA2 - 1;
                }
                if (iA < 0) {
                    return null;
                }
                return b(e(iA, ResolvedTextDirection.e), e(iA, resolvedTextDirection) + 1);
        }
    }

    public int e(int i, ResolvedTextDirection resolvedTextDirection) {
        kb1 kb1Var = (kb1) this.d;
        if (kb1Var == null) {
            g60.b0("layoutResult");
            throw null;
        }
        int iC = kb1Var.c(i);
        kb1 kb1Var2 = (kb1) this.d;
        if (kb1Var2 == null) {
            g60.b0("layoutResult");
            throw null;
        }
        if (resolvedTextDirection != kb1Var2.e(iC)) {
            kb1 kb1Var3 = (kb1) this.d;
            if (kb1Var3 != null) {
                return kb1Var3.c(i);
            }
            g60.b0("layoutResult");
            throw null;
        }
        kb1 kb1Var4 = (kb1) this.d;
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

    public void f(String str) {
        switch (this.c) {
            case 0:
                this.a = str;
                BreakIterator breakIterator = (BreakIterator) this.d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    g60.b0("impl");
                    throw null;
                }
            default:
                this.a = str;
                BreakIterator breakIterator2 = (BreakIterator) this.d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    g60.b0("impl");
                    throw null;
                }
        }
    }

    public boolean g(int i) {
        return i > 0 && h(i + (-1)) && (i == c().length() || !h(i));
    }

    public boolean h(int i) {
        if (i < 0 || i >= c().length()) {
            return false;
        }
        return Character.isLetterOrDigit(c().codePointAt(i));
    }
}
