package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class gx0 implements rn {
    public int d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public long k;
    public long l;
    public float m;
    public float n;
    public float o;
    public float p;
    public long q;
    public t31 r;
    public boolean s;
    public int t;
    public long u;
    public rn v;
    public LayoutDirection w;
    public jw0 x;
    public oq0 y;

    public final void a(float f) {
        if (this.g == f) {
            return;
        }
        this.d |= 4;
        this.g = f;
    }

    public final void b(jw0 jw0Var) {
        if (g60.p(this.x, jw0Var)) {
            return;
        }
        this.d |= 131072;
        this.x = jw0Var;
    }

    public final void c(float f) {
        if (this.e == f) {
            return;
        }
        this.d |= 1;
        this.e = f;
    }

    public final void d(float f) {
        if (this.f == f) {
            return;
        }
        this.d |= 2;
        this.f = f;
    }

    public final void e(long j) {
        long j2 = this.q;
        int i = rc1.b;
        if (j2 == j) {
            return;
        }
        this.d |= 4096;
        this.q = j;
    }

    @Override // defpackage.rn
    public final float getDensity() {
        return this.v.getDensity();
    }

    @Override // defpackage.rn
    public final float p() {
        return this.v.p();
    }
}
