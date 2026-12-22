package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h6 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h6(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(1);
        this.e = i;
        this.f = obj;
        this.g = obj2;
        this.h = obj3;
        this.i = obj4;
    }

    /* JADX WARN: Type inference failed for: r13v10, types: [cx, s70] */
    /* JADX WARN: Type inference failed for: r13v3, types: [cx, s70] */
    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                a7 a7Var = (a7) obj;
                j6 j6Var = (j6) this.f;
                k2.E(a7Var, j6Var.c);
                qr0 qr0Var = a7Var.e;
                Object value = qr0Var.getValue();
                h7 h7Var = j6Var.g;
                h7 h7Var2 = j6Var.i;
                boolean zP = g60.p(h7Var2, h7Var);
                h7 h7Var3 = j6Var.j;
                if (!zP || !g60.p(h7Var3, j6Var.h)) {
                    q7 q7Var = j6Var.a;
                    h7 h7Var4 = (h7) ((ex) q7Var.e).g(value);
                    int iB = h7Var4.b();
                    boolean z = false;
                    for (int i = 0; i < iB; i++) {
                        if (h7Var4.a(i) < h7Var2.a(i) || h7Var4.a(i) > h7Var3.a(i)) {
                            h7Var4.e(vn0.m(h7Var4.a(i), h7Var2.a(i), h7Var3.a(i)), i);
                            z = true;
                        }
                    }
                    if (z) {
                        value = ((ex) q7Var.f).g(h7Var4);
                    }
                }
                boolean zP2 = g60.p(value, qr0Var.getValue());
                ex exVar = (ex) this.h;
                if (!zP2) {
                    j6Var.c.e.setValue(value);
                    ((c7) this.g).e.setValue(value);
                    if (exVar != null) {
                        exVar.g(j6Var);
                    }
                    a7Var.i.setValue(Boolean.FALSE);
                    a7Var.d.a();
                    ((wv0) this.i).d = true;
                } else if (exVar != null) {
                    exVar.g(j6Var);
                }
                return ie1.a;
            case 1:
                a7 a7Var2 = (a7) obj;
                float fFloatValue = ((Number) a7Var2.e.getValue()).floatValue();
                xv0 xv0Var = (xv0) this.f;
                float f = fFloatValue - xv0Var.d;
                float fA = ((k11) this.g).a(f);
                xv0Var.d = ((Number) a7Var2.e.getValue()).floatValue();
                ((xv0) this.h).d = ((Number) ((ex) a7Var2.a.f).g(a7Var2.f)).floatValue();
                if (Math.abs(f - fA) > 0.5f) {
                    a7Var2.i.setValue(Boolean.FALSE);
                    a7Var2.d.a();
                }
                ((um) this.i).getClass();
                return ie1.a;
            default:
                p7 p7Var = new p7((p90) this.g, (q81) this.h, (du0) this.i);
                aa0 aa0Var = (aa0) this.f;
                aa0Var.c = p7Var;
                return new b4(2, aa0Var);
        }
    }
}
