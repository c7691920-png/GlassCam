package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class v61 extends ta {
    public final long a;

    public v61(long j) {
        this.a = j;
    }

    @Override // defpackage.ta
    public final void a(float f, long j, a5 a5Var) {
        a5Var.c(1.0f);
        long jB = this.a;
        if (f != 1.0f) {
            jB = sg.b(sg.d(jB) * f, jB);
        }
        a5Var.e(jB);
        if (a5Var.c != null) {
            a5Var.g(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v61) {
            return sg.c(this.a, ((v61) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        int i = sg.h;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) sg.i(this.a)) + ')';
    }
}
