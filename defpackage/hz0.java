package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class hz0 implements ez0 {
    public static final q7 d;
    public final Map a;
    public final LinkedHashMap b = new LinkedHashMap();
    public iz0 c;

    static {
        u3 u3Var = u3.E;
        ra0 ra0Var = ra0.v;
        int i = vz0.a;
        d = new q7(16, u3Var, ra0Var);
    }

    public hz0(Map map) {
        this.a = map;
    }

    @Override // defpackage.ez0
    public final void b(Object obj, ri riVar, sj sjVar, int i) {
        int i2;
        sjVar.V(-1198538093);
        if ((i & 6) == 0) {
            i2 = (sjVar.h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= sjVar.h(riVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= sjVar.h(this) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && sjVar.B()) {
            sjVar.P();
        } else {
            sjVar.W(obj);
            Object objK = sjVar.K();
            Object obj2 = nj.a;
            if (objK == obj2) {
                iz0 iz0Var = this.c;
                if (!(iz0Var != null ? iz0Var.d(obj) : true)) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                objK = new fz0(this, obj);
                sjVar.d0(objK);
            }
            fz0 fz0Var = (fz0) objK;
            vi1.b(kz0.a.a(fz0Var.c), riVar, sjVar, (i2 & 112) | 8);
            ie1 ie1Var = ie1.a;
            boolean zH = sjVar.h(this) | sjVar.h(obj) | sjVar.h(fz0Var);
            Object objK2 = sjVar.K();
            if (zH || objK2 == obj2) {
                objK2 = new a6(this, obj, fz0Var, 7);
                sjVar.d0(objK2);
            }
            g60.b(ie1Var, (ex) objK2, sjVar);
            if (sjVar.x && sjVar.F.i == sjVar.y) {
                sjVar.y = -1;
                sjVar.x = false;
            }
            sjVar.p(false);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new qi((ez0) this, obj, riVar, i, 3);
        }
    }

    @Override // defpackage.ez0
    public final void c(Object obj) {
        fz0 fz0Var = (fz0) this.b.get(obj);
        if (fz0Var != null) {
            fz0Var.b = false;
        } else {
            this.a.remove(obj);
        }
    }
}
