package defpackage;

import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class kb1 {
    public final jb1 a;
    public final fl0 b;
    public final long c;
    public final float d;
    public final float e;
    public final ArrayList f;

    public kb1(jb1 jb1Var, fl0 fl0Var, long j) {
        this.a = jb1Var;
        this.b = fl0Var;
        this.c = j;
        ArrayList arrayList = fl0Var.h;
        float fC = 0.0f;
        this.d = arrayList.isEmpty() ? 0.0f : ((hr0) arrayList.get(0)).a.d.c(0);
        if (!arrayList.isEmpty()) {
            hr0 hr0Var = (hr0) lg.m0(arrayList);
            ib1 ib1Var = hr0Var.a.d;
            fC = ib1Var.c(ib1Var.f - 1) + hr0Var.f;
        }
        this.e = fC;
        this.f = fl0Var.g;
    }

    public final int a(int i) {
        int iD;
        fl0 fl0Var = this.b;
        int length = ((k7) fl0Var.a.b).a.length();
        ArrayList arrayList = fl0Var.h;
        if (i >= length) {
            iD = mg.Z(arrayList);
        } else {
            iD = i < 0 ? 0 : hl0.d(i, arrayList);
        }
        hr0 hr0Var = (hr0) arrayList.get(iD);
        return hr0Var.a.d.e.getLineForOffset(hr0Var.a(i)) + hr0Var.d;
    }

    public final int b(float f) {
        byte b;
        ArrayList arrayList = this.b.h;
        int iZ = 0;
        if (f > 0.0f) {
            if (f < ((hr0) lg.m0(arrayList)).g) {
                int size = arrayList.size() - 1;
                int i = 0;
                while (true) {
                    if (i > size) {
                        iZ = -(i + 1);
                        break;
                    }
                    int i2 = (i + size) >>> 1;
                    hr0 hr0Var = (hr0) arrayList.get(i2);
                    if (hr0Var.f > f) {
                        b = 1;
                    } else {
                        b = hr0Var.g <= f ? (byte) -1 : (byte) 0;
                    }
                    if (b >= 0) {
                        if (b <= 0) {
                            iZ = i2;
                            break;
                        }
                        size = i2 - 1;
                    } else {
                        i = i2 + 1;
                    }
                }
            } else {
                iZ = mg.Z(arrayList);
            }
        }
        hr0 hr0Var2 = (hr0) arrayList.get(iZ);
        int i3 = hr0Var2.c - hr0Var2.b;
        int i4 = hr0Var2.d;
        if (i3 == 0) {
            return i4;
        }
        float f2 = f - hr0Var2.f;
        ib1 ib1Var = hr0Var2.a.d;
        return i4 + ib1Var.e.getLineForVertical(((int) f2) - ib1Var.g);
    }

    public final int c(int i) {
        fl0 fl0Var = this.b;
        fl0Var.b(i);
        ArrayList arrayList = fl0Var.h;
        hr0 hr0Var = (hr0) arrayList.get(hl0.e(i, arrayList));
        c5 c5Var = hr0Var.a;
        return c5Var.d.e.getLineStart(i - hr0Var.d) + hr0Var.b;
    }

    public final float d(int i) {
        fl0 fl0Var = this.b;
        fl0Var.b(i);
        ArrayList arrayList = fl0Var.h;
        hr0 hr0Var = (hr0) arrayList.get(hl0.e(i, arrayList));
        c5 c5Var = hr0Var.a;
        return c5Var.d.f(i - hr0Var.d) + hr0Var.f;
    }

    public final ResolvedTextDirection e(int i) {
        fl0 fl0Var = this.b;
        c80 c80Var = fl0Var.a;
        if (i < 0 || i > ((k7) c80Var.b).a.length()) {
            throw new IllegalArgumentException(("offset(" + i + ") is out of bounds [0, " + ((k7) c80Var.b).a.length() + ']').toString());
        }
        int length = ((k7) fl0Var.a.b).a.length();
        ArrayList arrayList = fl0Var.h;
        hr0 hr0Var = (hr0) arrayList.get(i == length ? mg.Z(arrayList) : hl0.d(i, arrayList));
        c5 c5Var = hr0Var.a;
        int iA = hr0Var.a(i);
        ib1 ib1Var = c5Var.d;
        return ib1Var.e.getParagraphDirection(ib1Var.e.getLineForOffset(iA)) == 1 ? ResolvedTextDirection.d : ResolvedTextDirection.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kb1)) {
            return false;
        }
        kb1 kb1Var = (kb1) obj;
        return g60.p(this.a, kb1Var.a) && this.b.equals(kb1Var.b) && z50.a(this.c, kb1Var.c) && this.d == kb1Var.d && this.e == kb1Var.e && g60.p(this.f, kb1Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + z1.g(this.e, z1.g(this.d, z1.h(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.a + ", multiParagraph=" + this.b + ", size=" + ((Object) z50.d(this.c)) + ", firstBaseline=" + this.d + ", lastBaseline=" + this.e + ", placeholderRects=" + this.f + ')';
    }
}
