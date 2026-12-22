package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i41 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;

    public i41(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = j9;
        this.j = j10;
    }

    public final long a(boolean z, boolean z2) {
        if (z) {
            return z2 ? this.b : this.d;
        }
        return z2 ? this.g : this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof i41)) {
            return false;
        }
        i41 i41Var = (i41) obj;
        return sg.c(this.a, i41Var.a) && sg.c(this.b, i41Var.b) && sg.c(this.c, i41Var.c) && sg.c(this.d, i41Var.d) && sg.c(this.e, i41Var.e) && sg.c(this.f, i41Var.f) && sg.c(this.g, i41Var.g) && sg.c(this.h, i41Var.h) && sg.c(this.i, i41Var.i) && sg.c(this.j, i41Var.j);
    }

    public final int hashCode() {
        int i = sg.h;
        return Long.hashCode(this.j) + z1.h(this.i, z1.h(this.h, z1.h(this.g, z1.h(this.f, z1.h(this.e, z1.h(this.d, z1.h(this.c, z1.h(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
