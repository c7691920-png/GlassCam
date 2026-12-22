package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class q10 {
    public final /* synthetic */ c20 a;

    public /* synthetic */ q10(c20 c20Var) {
        this.a = c20Var;
    }

    public void a(float f, long j, boolean z) {
        c20 c20Var = this.a;
        c20Var.F = j;
        boolean z2 = false;
        if (z) {
            c20Var.a0(f, false);
        } else {
            if (Math.abs(j - c20Var.p.v) > 60 && c20Var.p.u) {
                z2 = true;
            }
            c20Var.a0(f, z2);
        }
        c20Var.K(j);
    }

    public void b(long j, long j2) {
        c20 c20Var = this.a;
        v10 v10Var = c20Var.p;
        v10Var.s = j;
        v10Var.t = j2;
        long j3 = v10Var.v;
        if (j3 < j || j3 > j2) {
            v10Var.v = Math.max(j, Math.min(j2, j3));
            y10 y10Var = c20Var.f1;
            if (y10Var != null) {
                y10Var.d(c20Var.p.v);
            }
        }
        c20Var.R();
    }
}
