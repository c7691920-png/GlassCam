package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class ft0 implements w40 {
    public final boolean a;
    public final float b;
    public final gm0 c;

    public ft0(boolean z, float f, gm0 gm0Var) {
        this.a = z;
        this.b = f;
        this.c = gm0Var;
    }

    @Override // defpackage.w40
    public final x40 a(ol0 ol0Var, sj sjVar) {
        long jA;
        sjVar.U(988743187);
        ey0 ey0Var = (ey0) sjVar.k(fy0.a);
        gm0 gm0Var = this.c;
        if (((sg) gm0Var.getValue()).a != 16) {
            sjVar.U(-303571590);
            sjVar.p(false);
            jA = ((sg) gm0Var.getValue()).a;
        } else {
            sjVar.U(-303521246);
            jA = ey0Var.a(sjVar);
            sjVar.p(false);
        }
        gm0 gm0VarF = wk0.F(new sg(jA), sjVar);
        gm0 gm0VarF2 = wk0.F(ey0Var.b(sjVar), sjVar);
        sjVar.U(331259447);
        ViewGroup viewGroupB = gy0.b((View) sjVar.k(i4.f));
        boolean zF = sjVar.f(ol0Var) | sjVar.f(this) | sjVar.f(viewGroupB);
        Object objK = sjVar.K();
        Object obj = nj.a;
        if (zF || objK == obj) {
            objK = new l5(this.a, this.b, gm0VarF, gm0VarF2, viewGroupB);
            sjVar.d0(objK);
        }
        l5 l5Var = (l5) objK;
        sjVar.p(false);
        boolean zF2 = sjVar.f(ol0Var) | sjVar.h(l5Var);
        Object objK2 = sjVar.K();
        if (zF2 || objK2 == obj) {
            objK2 = new mx0(ol0Var, l5Var, null);
            sjVar.d0(objK2);
        }
        g60.e(l5Var, ol0Var, (gx) objK2, sjVar);
        sjVar.p(false);
        return l5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ft0)) {
            return false;
        }
        ft0 ft0Var = (ft0) obj;
        return this.a == ft0Var.a && cp.a(this.b, ft0Var.b) && this.c.equals(ft0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + z1.g(this.b, Boolean.hashCode(this.a) * 31, 31);
    }
}
