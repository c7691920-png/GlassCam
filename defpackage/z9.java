package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z9 implements cj0 {
    public static final z9 b = new z9(0);
    public static final z9 c = new z9(1);
    public static final z9 d = new z9(2);
    public final /* synthetic */ int a;

    public /* synthetic */ z9(int i) {
        this.a = i;
    }

    @Override // defpackage.cj0
    public final dj0 b(ej0 ej0Var, List list, long j) {
        switch (this.a) {
            case 0:
                return ej0Var.D(rk.j(j), rk.i(j), rr.d, i1.t);
            case 1:
                return ej0Var.D(rk.h(j), rk.g(j), rr.d, i1.A);
            default:
                return ej0Var.D(rk.f(j) ? rk.h(j) : 0, rk.e(j) ? rk.g(j) : 0, rr.d, yz0.v);
        }
    }
}
