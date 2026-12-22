package defpackage;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class tb1 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ ub1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tb1(ub1 ub1Var, int i) {
        super(1);
        this.e = i;
        this.f = ub1Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00da  */
    @Override // defpackage.ex
    public final Object g(Object obj) {
        rn rnVar;
        kb1 kb1Var;
        kb1 kb1Var2;
        switch (this.e) {
            case 0:
                List list = (List) obj;
                ub1 ub1Var = this.f;
                kr0 kr0VarY0 = ub1Var.y0();
                vb1 vb1Var = ub1Var.r;
                d1 d1Var = ub1Var.x;
                vb1 vb1VarC = vb1.c(vb1Var, d1Var != null ? d1Var.w() : sg.g, 0L, null, null, null, 0L, null, 0, 0L, 16777214);
                LayoutDirection layoutDirection = kr0VarY0.o;
                if (layoutDirection == null || (rnVar = kr0VarY0.i) == null) {
                    kb1Var = null;
                } else {
                    k7 k7Var = new k7(kr0VarY0.a, null, null, null);
                    if (kr0VarY0.j == null || kr0VarY0.n == null) {
                        kb1Var = null;
                    } else {
                        long jA = rk.a(0, 0, 10, kr0VarY0.p);
                        qr qrVar = qr.d;
                        int i = kr0VarY0.f;
                        boolean z = kr0VarY0.e;
                        int i2 = kr0VarY0.d;
                        fw fwVar = kr0VarY0.c;
                        kb1Var = new kb1(new jb1(k7Var, vb1VarC, qrVar, i, z, i2, rnVar, layoutDirection, fwVar, jA), new fl0(new c80(k7Var, vb1VarC, qrVar, rnVar, fwVar), jA, kr0VarY0.f, wk0.w(kr0VarY0.d, 2)), kr0VarY0.l);
                    }
                }
                if (kb1Var != null) {
                    list.add(kb1Var);
                    kb1Var2 = kb1Var;
                } else {
                    kb1Var2 = null;
                }
                return Boolean.valueOf(kb1Var2 != null);
            case 1:
                String str = ((k7) obj).a;
                ub1 ub1Var2 = this.f;
                sb1 sb1Var = ub1Var2.B;
                if (sb1Var == null) {
                    sb1 sb1Var2 = new sb1(ub1Var2.q, str);
                    kr0 kr0Var = new kr0(str, ub1Var2.r, ub1Var2.s, ub1Var2.t, ub1Var2.u, ub1Var2.v, ub1Var2.w);
                    kr0Var.c(ub1Var2.y0().i);
                    sb1Var2.d = kr0Var;
                    ub1Var2.B = sb1Var2;
                } else if (!g60.p(str, sb1Var.b)) {
                    sb1Var.b = str;
                    kr0 kr0Var2 = sb1Var.d;
                    if (kr0Var2 != null) {
                        vb1 vb1Var2 = ub1Var2.r;
                        fw fwVar2 = ub1Var2.s;
                        int i3 = ub1Var2.t;
                        boolean z2 = ub1Var2.u;
                        int i4 = ub1Var2.v;
                        int i5 = ub1Var2.w;
                        kr0Var2.a = str;
                        kr0Var2.b = vb1Var2;
                        kr0Var2.c = fwVar2;
                        kr0Var2.d = i3;
                        kr0Var2.e = z2;
                        kr0Var2.f = i4;
                        kr0Var2.g = i5;
                        kr0Var2.j = null;
                        kr0Var2.n = null;
                        kr0Var2.o = null;
                        kr0Var2.q = -1;
                        kr0Var2.r = -1;
                        kr0Var2.p = hm.C(0, 0, 0, 0);
                        kr0Var2.l = wi0.l(0, 0);
                        kr0Var2.k = false;
                        ie1 ie1Var = ie1.a;
                    }
                }
                hl0.h(ub1Var2);
                f60.v(ub1Var2);
                f60.u(ub1Var2);
                return Boolean.TRUE;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ub1 ub1Var3 = this.f;
                sb1 sb1Var3 = ub1Var3.B;
                if (sb1Var3 == null) {
                    return Boolean.FALSE;
                }
                sb1Var3.c = zBooleanValue;
                hl0.h(ub1Var3);
                f60.v(ub1Var3);
                f60.u(ub1Var3);
                return Boolean.TRUE;
        }
    }
}
