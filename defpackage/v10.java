package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class v10 {
    public float a = 0.0f;
    public float b = 0.0f;
    public float c = 0.0f;
    public float d = 0.0f;
    public float e = 0.0f;
    public int f = 0;
    public float g = 1.0f;
    public int h = 0;
    public boolean i = false;
    public float j = 0.0f;
    public float k = 0.0f;
    public float l = 0.0f;
    public float m = 0.0f;
    public float n = 0.0f;
    public float o = 1.0f;
    public float p = 1.0f;
    public boolean q = false;
    public boolean r = false;
    public long s = 0;
    public long t = 0;
    public boolean u = true;
    public long v = 0;
    public boolean w = false;
    public int x = 3;
    public boolean y = false;
    public String z = "";
    public String A = "Indonesia";
    public int B = 100;
    public int C = 91;
    public int D = 100;

    public final v10 a() {
        v10 v10Var = new v10();
        v10Var.a = this.a;
        v10Var.b = this.b;
        v10Var.c = this.c;
        v10Var.d = this.d;
        v10Var.e = this.e;
        v10Var.f = this.f;
        v10Var.g = this.g;
        v10Var.h = this.h;
        v10Var.i = this.i;
        v10Var.j = this.j;
        v10Var.k = this.k;
        v10Var.l = this.l;
        v10Var.m = this.m;
        v10Var.n = this.n;
        v10Var.o = this.o;
        v10Var.p = this.p;
        v10Var.q = this.q;
        v10Var.r = this.r;
        v10Var.s = this.s;
        v10Var.t = this.t;
        v10Var.u = this.u;
        v10Var.v = this.v;
        v10Var.w = this.w;
        v10Var.x = this.x;
        v10Var.y = this.y;
        v10Var.z = this.z;
        v10Var.A = this.A;
        v10Var.B = this.B;
        v10Var.C = this.C;
        v10Var.D = this.D;
        return v10Var;
    }

    public final boolean b() {
        return Math.abs(this.a) > 0.01f || Math.abs(this.b) > 0.01f || Math.abs(this.c) > 0.01f || Math.abs(this.d) > 0.01f || Math.abs(this.e) > 0.01f || this.f != 0 || this.h != 0 || this.i || Math.abs(this.j) > 0.1f || Math.abs(this.k) > 0.1f || Math.abs(this.l) > 0.1f || this.m > 0.005f || this.n > 0.005f || this.o < 0.995f || this.p < 0.995f || this.w;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    public final boolean c(long j) {
        boolean z;
        if (j <= 0) {
            z = false;
        } else {
            if (this.s <= 120) {
                long j2 = this.t;
                if (j2 <= 0 || j2 >= j - 120) {
                    z = false;
                }
            }
            z = true;
        }
        return b() || this.r || z;
    }
}
