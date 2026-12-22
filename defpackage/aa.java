package defpackage;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class aa {
    public static final HashMap a;
    public static final z9 b;

    static {
        c(true);
        a = c(false);
        b = z9.b;
    }

    public static final void a(pk0 pk0Var, sj sjVar, int i) {
        int i2;
        sjVar.V(-211209833);
        if ((i & 6) == 0) {
            i2 = (sjVar.f(pk0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && sjVar.B()) {
            sjVar.P();
        } else {
            int i3 = sjVar.P;
            pk0 pk0VarZ = f60.z(sjVar, pk0Var);
            zr0 zr0VarM = sjVar.m();
            lj.b.getClass();
            ck ckVar = kj.b;
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, kj.e, b);
            wk0.H(sjVar, kj.d, zr0VarM);
            wk0.H(sjVar, kj.c, pk0VarZ);
            u3 u3Var = kj.f;
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i3))) {
                z1.s(i3, sjVar, i3, u3Var);
            }
            sjVar.p(true);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new y9(i, 0, pk0Var);
        }
    }

    public static final void b(us0 us0Var, vs0 vs0Var, zi0 zi0Var, LayoutDirection layoutDirection, int i, int i2, j9 j9Var) {
        j9 j9Var2;
        Object objM = zi0Var.m();
        x9 x9Var = objM instanceof x9 ? (x9) objM : null;
        us0.e(us0Var, vs0Var, ((x9Var == null || (j9Var2 = x9Var.q) == null) ? j9Var : j9Var2).a(wi0.l(vs0Var.d, vs0Var.e), wi0.l(i, i2), layoutDirection));
    }

    public static final HashMap c(boolean z) {
        HashMap map = new HashMap(9);
        d(map, z, d2.e);
        d(map, z, d2.f);
        d(map, z, d2.g);
        d(map, z, d2.h);
        d(map, z, d2.i);
        d(map, z, d2.j);
        d(map, z, d2.k);
        d(map, z, d2.l);
        d(map, z, d2.m);
        return map;
    }

    public static final void d(HashMap map, boolean z, j9 j9Var) {
        map.put(j9Var, new da(j9Var, z));
    }

    public static final cj0 e(j9 j9Var) {
        cj0 cj0Var = (cj0) a.get(j9Var);
        return cj0Var == null ? new da(j9Var, false) : cj0Var;
    }
}
