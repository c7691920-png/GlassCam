package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dv0 {
    public final bv0 a;
    public final boolean b;
    public final d61 c;
    public final boolean d;
    public final Object e;
    public boolean f = true;

    public dv0(bv0 bv0Var, Object obj, boolean z, d61 d61Var, boolean z2) {
        this.a = bv0Var;
        this.b = z;
        this.c = d61Var;
        this.d = z2;
        this.e = obj;
    }

    public final Object a() {
        if (this.b) {
            return null;
        }
        Object obj = this.e;
        if (obj != null) {
            return obj;
        }
        hm.w("Unexpected form of a provided value");
        throw null;
    }
}
