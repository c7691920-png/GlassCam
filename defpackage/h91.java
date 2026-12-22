package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h91 {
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
    public final long k;
    public final long l;
    public final long m;
    public final long n;
    public final long o;
    public final long p;

    public h91(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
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
        this.k = j11;
        this.l = j12;
        this.m = j13;
        this.n = j14;
        this.o = j15;
        this.p = j16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof h91)) {
            return false;
        }
        h91 h91Var = (h91) obj;
        return sg.c(this.a, h91Var.a) && sg.c(this.b, h91Var.b) && sg.c(this.c, h91Var.c) && sg.c(this.d, h91Var.d) && sg.c(this.e, h91Var.e) && sg.c(this.f, h91Var.f) && sg.c(this.g, h91Var.g) && sg.c(this.h, h91Var.h) && sg.c(this.i, h91Var.i) && sg.c(this.j, h91Var.j) && sg.c(this.k, h91Var.k) && sg.c(this.l, h91Var.l) && sg.c(this.m, h91Var.m) && sg.c(this.n, h91Var.n) && sg.c(this.o, h91Var.o) && sg.c(this.p, h91Var.p);
    }

    public final int hashCode() {
        int i = sg.h;
        return Long.hashCode(this.p) + z1.h(this.o, z1.h(this.n, z1.h(this.m, z1.h(this.l, z1.h(this.k, z1.h(this.j, z1.h(this.i, z1.h(this.h, z1.h(this.g, z1.h(this.f, z1.h(this.e, z1.h(this.d, z1.h(this.c, z1.h(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
