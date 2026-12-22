package defpackage;

import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class eb0 implements iz0, ez0 {
    public final jz0 a;
    public final qr0 b;
    public final LinkedHashSet c;

    public eb0(iz0 iz0Var, Map map) {
        db0 db0Var = new db0(iz0Var, 0);
        d81 d81Var = kz0.a;
        this.a = new jz0(map, db0Var);
        this.b = wk0.E(null, d2.M);
        this.c = new LinkedHashSet();
    }

    @Override // defpackage.iz0
    public final p7 a(String str, cx cxVar) {
        return this.a.a(str, cxVar);
    }

    @Override // defpackage.ez0
    public final void b(Object obj, ri riVar, sj sjVar, int i) {
        int i2;
        sjVar.V(-697180401);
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
            ez0 ez0Var = (ez0) this.b.getValue();
            if (ez0Var == null) {
                throw new IllegalArgumentException("null wrappedHolder");
            }
            ez0Var.b(obj, riVar, sjVar, i2 & 126);
            boolean zH = sjVar.h(this) | sjVar.h(obj);
            Object objK = sjVar.K();
            if (zH || objK == nj.a) {
                objK = new f4(16, this, obj);
                sjVar.d0(objK);
            }
            g60.b(obj, (ex) objK, sjVar);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new qi((ez0) this, obj, riVar, i, 2);
        }
    }

    @Override // defpackage.ez0
    public final void c(Object obj) {
        ez0 ez0Var = (ez0) this.b.getValue();
        if (ez0Var == null) {
            throw new IllegalArgumentException("null wrappedHolder");
        }
        ez0Var.c(obj);
    }

    @Override // defpackage.iz0
    public final boolean d(Object obj) {
        return this.a.d(obj);
    }

    @Override // defpackage.iz0
    public final Object e(String str) {
        return this.a.e(str);
    }
}
