package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class wn extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wn(xn xnVar, x50 x50Var, ul0 ul0Var, int i) {
        super(1);
        this.e = 0;
        this.g = xnVar;
        this.h = x50Var;
        this.i = ul0Var;
        this.f = i;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                if (obj == ((xn) this.g)) {
                    throw new IllegalStateException("A derived state calculation cannot read itself");
                }
                if (obj instanceof u71) {
                    int i = ((x50) this.h).a - this.f;
                    ul0 ul0Var = (ul0) this.i;
                    int iC = ul0Var.c(obj);
                    ul0Var.f(Math.min(i, iC >= 0 ? ul0Var.c[iC] : Integer.MAX_VALUE), obj);
                }
                return ie1.a;
            case 1:
                f9 f9Var = (f9) obj;
                boolean zB = en0.B((sv) this.g, (sv) this.h, this.f, (a6) this.i);
                Boolean boolValueOf = Boolean.valueOf(zB);
                if (zB || !f9Var.a()) {
                    return boolValueOf;
                }
                return null;
            case 2:
                us0 us0Var = (us0) obj;
                vs0[] vs0VarArr = (vs0[]) this.g;
                int length = vs0VarArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    vs0 vs0Var = vs0VarArr[i2];
                    g60.s(vs0Var);
                    boolean z = vs0Var.m() instanceof qy0;
                    sy0 sy0Var = (sy0) this.h;
                    sy0Var.getClass();
                    us0.d(us0Var, vs0Var, ((int[]) this.i)[i3], Math.round((1 + sy0Var.b.a) * (((this.f - vs0Var.e) - 0) / 2.0f)));
                    i2++;
                    i3++;
                }
                return ie1.a;
            default:
                f9 f9Var2 = (f9) obj;
                boolean zY = k2.y(this.f, (a6) this.i, (sv) this.g, (vv0) this.h);
                Boolean boolValueOf2 = Boolean.valueOf(zY);
                if (zY || !f9Var2.a()) {
                    return boolValueOf2;
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wn(Object obj, Object obj2, int i, Serializable serializable, int i2) {
        super(1);
        this.e = i2;
        this.g = obj;
        this.h = obj2;
        this.f = i;
        this.i = serializable;
    }
}
