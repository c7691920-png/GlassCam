package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wa1 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ xa1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wa1(xa1 xa1Var, int i) {
        super(1);
        this.e = i;
        this.f = xa1Var;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        kb1 kb1Var;
        switch (this.e) {
            case 0:
                List list = (List) obj;
                xa1 xa1Var = this.f;
                kb1 kb1Var2 = xa1Var.y0().n;
                if (kb1Var2 != null) {
                    jb1 jb1Var = kb1Var2.a;
                    k7 k7Var = jb1Var.a;
                    vb1 vb1Var = xa1Var.r;
                    d1 d1Var = xa1Var.A;
                    kb1Var = new kb1(new jb1(k7Var, vb1.c(vb1Var, d1Var != null ? d1Var.w() : sg.g, 0L, null, null, null, 0L, null, 0, 0L, 16777214), jb1Var.c, jb1Var.d, jb1Var.e, jb1Var.f, jb1Var.g, jb1Var.h, jb1Var.i, jb1Var.j), kb1Var2.b, kb1Var2.c);
                    list.add(kb1Var);
                } else {
                    kb1Var = null;
                }
                return Boolean.valueOf(kb1Var != null);
            case 1:
                k7 k7Var2 = (k7) obj;
                xa1 xa1Var2 = this.f;
                va1 va1Var = xa1Var2.F;
                if (va1Var == null) {
                    va1 va1Var2 = new va1(xa1Var2.q, k7Var2);
                    il0 il0Var = new il0(k7Var2, xa1Var2.r, xa1Var2.s, xa1Var2.u, xa1Var2.v, xa1Var2.w, xa1Var2.x, xa1Var2.y);
                    il0Var.c(xa1Var2.y0().k);
                    va1Var2.d = il0Var;
                    xa1Var2.F = va1Var2;
                } else if (!g60.p(k7Var2, va1Var.b)) {
                    va1Var.b = k7Var2;
                    il0 il0Var2 = va1Var.d;
                    if (il0Var2 != null) {
                        vb1 vb1Var2 = xa1Var2.r;
                        fw fwVar = xa1Var2.s;
                        int i = xa1Var2.u;
                        boolean z = xa1Var2.v;
                        int i2 = xa1Var2.w;
                        int i3 = xa1Var2.x;
                        List list2 = xa1Var2.y;
                        il0Var2.a = k7Var2;
                        il0Var2.b = vb1Var2;
                        il0Var2.c = fwVar;
                        il0Var2.d = i;
                        il0Var2.e = z;
                        il0Var2.f = i2;
                        il0Var2.g = i3;
                        il0Var2.h = list2;
                        il0Var2.l = null;
                        il0Var2.n = null;
                        il0Var2.p = -1;
                        il0Var2.o = -1;
                        ie1 ie1Var = ie1.a;
                    }
                }
                hl0.h(xa1Var2);
                f60.v(xa1Var2);
                f60.u(xa1Var2);
                return Boolean.TRUE;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                xa1 xa1Var3 = this.f;
                va1 va1Var3 = xa1Var3.F;
                if (va1Var3 == null) {
                    return Boolean.FALSE;
                }
                ex exVar = xa1Var3.B;
                if (exVar != null) {
                    exVar.g(va1Var3);
                }
                va1 va1Var4 = xa1Var3.F;
                if (va1Var4 != null) {
                    va1Var4.c = zBooleanValue;
                }
                hl0.h(xa1Var3);
                f60.v(xa1Var3);
                f60.u(xa1Var3);
                return Boolean.TRUE;
        }
    }
}
