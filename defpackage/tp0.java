package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class tp0 extends jq0 {
    public static final tp0 e;
    public static final tp0 g;
    public final /* synthetic */ int c;
    public static final tp0 d = new tp0(1, 2, 0);
    public static final tp0 f = new tp0(1, 2, 2);

    static {
        int i = 1;
        e = new tp0(i, i, 1);
        int i2 = 1;
        g = new tp0(i2, i2, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tp0(int i, int i2, int i3) {
        super(i, i2);
        this.c = i3;
    }

    @Override // defpackage.jq0
    public final void a(dk0 dk0Var, p7 p7Var, h51 h51Var, xj xjVar) {
        int iC;
        int iO;
        switch (this.c) {
            case 0:
                Object objA = ((cx) dk0Var.b(0)).a();
                j2 j2Var = (j2) dk0Var.b(1);
                dk0Var.a(0);
                g60.t(p7Var, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                j2Var.getClass();
                h51Var.M(h51Var.c(j2Var), objA);
                p7Var.getClass();
                p7Var.f(objA);
                break;
            case 1:
                j2 j2Var2 = (j2) dk0Var.b(0);
                int iA = dk0Var.a(0);
                p7Var.z();
                j2Var2.getClass();
                Object objW = h51Var.w(h51Var.c(j2Var2));
                p7Var.getClass();
                ((l80) p7Var.c).x(iA, (l80) objW);
                break;
            case 2:
                Object objB = dk0Var.b(0);
                j2 j2Var3 = (j2) dk0Var.b(1);
                int iA2 = dk0Var.a(0);
                if (objB instanceof gw0) {
                    ((ArrayList) xjVar.c).add(((gw0) objB).a);
                }
                int iC2 = h51Var.c(j2Var3);
                int iG = h51Var.g(h51Var.F(iC2, iA2));
                Object[] objArr = h51Var.c;
                Object obj = objArr[iG];
                objArr[iG] = objB;
                if (obj instanceof gw0) {
                    int iO2 = h51Var.o() - h51Var.F(iC2, iA2);
                    gw0 gw0Var = (gw0) obj;
                    j2 j2Var4 = gw0Var.b;
                    if (j2Var4 == null || !j2Var4.a()) {
                        iC = -1;
                        iO = -1;
                    } else {
                        iC = h51Var.c(j2Var4);
                        iO = h51Var.o() - h51Var.f(h51Var.p(h51Var.q(iC) + iC), h51Var.b);
                    }
                    xjVar.h(gw0Var.a, iO2, iC, iO);
                } else if (obj instanceof iv0) {
                    ((iv0) obj).d();
                }
                break;
            default:
                Object objB2 = dk0Var.b(0);
                int iA3 = dk0Var.a(0);
                if (objB2 instanceof gw0) {
                    ((ArrayList) xjVar.c).add(((gw0) objB2).a);
                }
                int iG2 = h51Var.g(h51Var.F(h51Var.t, iA3));
                Object[] objArr2 = h51Var.c;
                Object obj2 = objArr2[iG2];
                objArr2[iG2] = objB2;
                if (obj2 instanceof gw0) {
                    xjVar.h(((gw0) obj2).a, h51Var.o() - h51Var.F(h51Var.t, iA3), -1, -1);
                } else if (obj2 instanceof iv0) {
                    ((iv0) obj2).d();
                }
                break;
        }
    }

    @Override // defpackage.jq0
    public final String b(int i) {
        switch (this.c) {
            case 0:
                return vn0.o(i, 0) ? "insertIndex" : super.b(i);
            case 1:
                return vn0.o(i, 0) ? "insertIndex" : super.b(i);
            case 2:
                return vn0.o(i, 0) ? "groupSlotIndex" : super.b(i);
            default:
                return vn0.o(i, 0) ? "groupSlotIndex" : super.b(i);
        }
    }

    @Override // defpackage.jq0
    public final String c(int i) {
        switch (this.c) {
            case 0:
                if (eo0.d(i, 0)) {
                    return "factory";
                }
                return eo0.d(i, 1) ? "groupAnchor" : super.c(i);
            case 1:
                return eo0.d(i, 0) ? "groupAnchor" : super.c(i);
            case 2:
                if (eo0.d(i, 0)) {
                    return "value";
                }
                return eo0.d(i, 1) ? "anchor" : super.c(i);
            default:
                return eo0.d(i, 0) ? "value" : super.c(i);
        }
    }
}
