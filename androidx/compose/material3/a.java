package androidx.compose.material3;

import defpackage.c51;
import defpackage.cj0;
import defpackage.d80;
import defpackage.dj0;
import defpackage.ej0;
import defpackage.hm;
import defpackage.rk;
import defpackage.rr;
import defpackage.vs0;
import defpackage.w41;
import defpackage.yi0;
import defpackage.zi0;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements cj0 {
    public final /* synthetic */ c51 a;

    public a(c51 c51Var) {
        this.a = c51Var;
    }

    @Override // defpackage.cj0
    public final dj0 b(ej0 ej0Var, List list, long j) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            zi0 zi0Var = (zi0) list.get(i);
            Object objM = zi0Var.m();
            d80 d80Var = objM instanceof d80 ? (d80) objM : null;
            if ((d80Var != null ? d80Var.q : null) == SliderComponents.d) {
                vs0 vs0VarB = zi0Var.b(j);
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    zi0 zi0Var2 = (zi0) list.get(i2);
                    Object objM2 = zi0Var2.m();
                    d80 d80Var2 = objM2 instanceof d80 ? (d80) objM2 : null;
                    if ((d80Var2 != null ? d80Var2.q : null) == SliderComponents.e) {
                        vs0 vs0VarB2 = zi0Var2.b(rk.a(0, 0, 11, hm.W(j, -vs0VarB.d, 0)));
                        int i3 = vs0VarB.d + vs0VarB2.d;
                        int iMax = Math.max(vs0VarB2.e, vs0VarB.e);
                        float f = vs0VarB2.e;
                        c51 c51Var = this.a;
                        c51Var.i.h(f);
                        c51Var.g.h(i3);
                        return ej0Var.D(i3, iMax, rr.d, new w41(vs0VarB2, vs0VarB.d / 2, (iMax - vs0VarB2.e) / 2, vs0VarB, yi0.C(c51Var.b() * vs0VarB2.d), (iMax - vs0VarB.e) / 2));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
