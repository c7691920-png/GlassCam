package defpackage;

import androidx.compose.foundation.gestures.Orientation;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class sa0 implements dj0 {
    public final ta0 a;
    public int b;
    public boolean c;
    public float d;
    public final float e;
    public final boolean f;
    public final gl g;
    public final rn h;
    public final long i;
    public final Object j;
    public final int k;
    public final int l;
    public final int m;
    public final Orientation n;
    public final int o;
    public final int p;
    public final /* synthetic */ dj0 q;

    public sa0(ta0 ta0Var, int i, boolean z, float f, dj0 dj0Var, float f2, boolean z2, gl glVar, rn rnVar, long j, List list, int i2, int i3, int i4, Orientation orientation, int i5, int i6) {
        this.a = ta0Var;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = f2;
        this.f = z2;
        this.g = glVar;
        this.h = rnVar;
        this.i = j;
        this.j = list;
        this.k = i2;
        this.l = i3;
        this.m = i4;
        this.n = orientation;
        this.o = i5;
        this.p = i6;
        this.q = dj0Var;
    }

    @Override // defpackage.dj0
    public final Map a() {
        return this.q.a();
    }

    @Override // defpackage.dj0
    public final void b() {
        this.q.b();
    }

    @Override // defpackage.dj0
    public final ex c() {
        return this.q.c();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    public final boolean d(int i, boolean z) {
        ta0 ta0Var;
        int i2;
        if (this.f) {
            return false;
        }
        ?? r0 = this.j;
        if (r0.isEmpty() || (ta0Var = this.a) == null || (i2 = this.b - i) < 0 || i2 >= ta0Var.m) {
            return false;
        }
        ta0 ta0Var2 = (ta0) lg.i0(r0);
        ta0 ta0Var3 = (ta0) lg.m0(r0);
        ta0Var2.getClass();
        ta0Var3.getClass();
        int i3 = this.l;
        int i4 = this.k;
        if (i < 0) {
            if (Math.min((ta0Var2.k + ta0Var2.m) - i4, (ta0Var3.k + ta0Var3.m) - i3) <= (-i)) {
                return false;
            }
        } else if (Math.min(i4 - ta0Var2.k, i3 - ta0Var3.k) <= i) {
            return false;
        }
        this.b -= i;
        int size = r0.size();
        for (int i5 = 0; i5 < size; i5++) {
            ta0 ta0Var4 = (ta0) r0.get(i5);
            ta0Var4.getClass();
            ta0Var4.k += i;
            int[] iArr = ta0Var4.p;
            int length = iArr.length;
            for (int i6 = 0; i6 < length; i6++) {
                if (i6 % 2 == 1) {
                    iArr[i6] = iArr[i6] + i;
                }
            }
            if (z) {
                int size2 = ta0Var4.b.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    ta0Var4.j.a(i7, ta0Var4.h);
                }
            }
        }
        this.d = i;
        if (!this.c && i > 0) {
            this.c = true;
        }
        return true;
    }

    @Override // defpackage.dj0
    public final int f() {
        return this.q.f();
    }

    @Override // defpackage.dj0
    public final int g() {
        return this.q.g();
    }
}
