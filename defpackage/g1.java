package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g1 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g1(int i, int i2, Object obj) {
        super(1);
        this.e = i2;
        this.g = obj;
        this.f = i;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                us0.d((us0) obj, (vs0) this.g, -this.f, 0);
                return ie1.a;
            case 1:
                y90 y90Var = (y90) obj;
                bn bnVar = ((za0) this.g).a;
                r51 r51VarM = en0.m();
                en0.A(r51VarM, en0.s(r51VarM), r51VarM != null ? r51VarM.f() : null);
                for (int i = 0; i < bnVar.a; i++) {
                    int i2 = this.f + i;
                    y90Var.getClass();
                    long j = ba0.a;
                    aa0 aa0Var = y90Var.b;
                    p7 p7Var = aa0Var.c;
                    if (p7Var != null) {
                        y90Var.a.add(new bu0(p7Var, i2, j, aa0Var.b));
                    }
                }
                return ie1.a;
            default:
                return Boolean.valueOf(((List) obj).addAll(this.f, (Collection) this.g));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(int i, Collection collection) {
        super(1);
        this.e = 2;
        this.f = i;
        this.g = collection;
    }
}
