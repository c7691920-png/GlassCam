package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zl0 {
    public float a;
    public float b;
    public float c;
    public float d;

    public final void a(float f, float f2, float f3, float f4) {
        this.a = Math.max(f, this.a);
        this.b = Math.max(f2, this.b);
        this.c = Math.min(f3, this.c);
        this.d = Math.min(f4, this.d);
    }

    public final boolean b() {
        return this.a >= this.c || this.b >= this.d;
    }

    public final String toString() {
        return "MutableRect(" + g60.c0(this.a) + ", " + g60.c0(this.b) + ", " + g60.c0(this.c) + ", " + g60.c0(this.d) + ')';
    }
}
