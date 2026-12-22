package defpackage;

import androidx.compose.foundation.lazy.layout.a;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ta0 {
    public final int a;
    public final List b;
    public final h9 c;
    public final LayoutDirection d;
    public final boolean e;
    public final int f;
    public final long g;
    public final Object h;
    public final Object i;
    public final a j;
    public int k;
    public final int l;
    public final int m;
    public final int n;
    public int o = Integer.MIN_VALUE;
    public final int[] p;

    public ta0(int i, List list, h9 h9Var, i9 i9Var, LayoutDirection layoutDirection, boolean z, int i2, int i3, int i4, long j, Object obj, Object obj2, a aVar, long j2) {
        this.a = i;
        this.b = list;
        this.c = h9Var;
        this.d = layoutDirection;
        this.e = z;
        this.f = i4;
        this.g = j;
        this.h = obj;
        this.i = obj2;
        this.j = aVar;
        int size = list.size();
        int i5 = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            vs0 vs0Var = (vs0) list.get(i6);
            i5 += vs0Var.e;
            iMax = Math.max(iMax, vs0Var.d);
        }
        this.l = i5;
        int i7 = i5 + this.f;
        this.m = i7 >= 0 ? i7 : 0;
        this.n = iMax;
        this.p = new int[this.b.size() * 2];
    }

    public final int a() {
        return this.a;
    }

    public final Object b() {
        return this.h;
    }

    public final long c(int i) {
        int i2 = i * 2;
        int[] iArr = this.p;
        return vi1.d(iArr[i2], iArr[i2 + 1]);
    }

    public final Object d(int i) {
        return ((vs0) this.b.get(i)).m();
    }

    public final int e() {
        return this.b.size();
    }

    public final void f(us0 us0Var) {
        if (this.o == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        List list = this.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            vs0 vs0Var = (vs0) list.get(i);
            int i2 = vs0Var.e;
            long jC = c(i);
            this.j.a(i, this.h);
            if (this.e) {
                jC = vi1.d((int) (jC >> 32), (this.o - ((int) (jC & 4294967295L))) - vs0Var.e);
            }
            long jC2 = s50.c(jC, this.g);
            int i3 = ws0.b;
            ra0 ra0Var = ra0.t;
            us0Var.getClass();
            us0.a(us0Var, vs0Var);
            vs0Var.R(s50.c(jC2, vs0Var.h), 0.0f, ra0Var);
        }
    }

    public final void g(int i, int i2, int i3) {
        this.k = i;
        this.o = i3;
        List list = this.b;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            vs0 vs0Var = (vs0) list.get(i4);
            int i5 = i4 * 2;
            h9 h9Var = this.c;
            if (h9Var == null) {
                throw new IllegalArgumentException("null horizontalAlignment when isVertical == true");
            }
            int iA = h9Var.a(vs0Var.d, i2, this.d);
            int[] iArr = this.p;
            iArr[i5] = iA;
            iArr[i5 + 1] = i;
            i += vs0Var.e;
        }
    }
}
