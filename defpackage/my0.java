package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class my0 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    static {
        long j = ll.a;
        f60.c(ll.b(j), ll.c(j));
    }

    public my0(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
    }

    public final float a() {
        return this.d - this.b;
    }

    public final float b() {
        return this.c - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof my0)) {
            return false;
        }
        my0 my0Var = (my0) obj;
        return Float.compare(this.a, my0Var.a) == 0 && Float.compare(this.b, my0Var.b) == 0 && Float.compare(this.c, my0Var.c) == 0 && Float.compare(this.d, my0Var.d) == 0 && ll.a(this.e, my0Var.e) && ll.a(this.f, my0Var.f) && ll.a(this.g, my0Var.g) && ll.a(this.h, my0Var.h);
    }

    public final int hashCode() {
        int iG = z1.g(this.d, z1.g(this.c, z1.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
        int i = ll.b;
        return Long.hashCode(this.h) + z1.h(this.g, z1.h(this.f, z1.h(this.e, iG, 31), 31), 31);
    }

    public final String toString() {
        String str = g60.c0(this.a) + ", " + g60.c0(this.b) + ", " + g60.c0(this.c) + ", " + g60.c0(this.d);
        long j = this.e;
        long j2 = this.f;
        boolean zA = ll.a(j, j2);
        long j3 = this.g;
        long j4 = this.h;
        if (!zA || !ll.a(j2, j3) || !ll.a(j3, j4)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) ll.d(j)) + ", topRight=" + ((Object) ll.d(j2)) + ", bottomRight=" + ((Object) ll.d(j3)) + ", bottomLeft=" + ((Object) ll.d(j4)) + ')';
        }
        if (ll.b(j) == ll.c(j)) {
            return "RoundRect(rect=" + str + ", radius=" + g60.c0(ll.b(j)) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + g60.c0(ll.b(j)) + ", y=" + g60.c0(ll.c(j)) + ')';
    }
}
