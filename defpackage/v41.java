package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class v41 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ c51 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v41(c51 c51Var, int i) {
        super(1);
        this.e = i;
        this.f = c51Var;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        int i;
        switch (this.e) {
            case 0:
                this.f.j.h((int) (((z50) obj).a >> 32));
                return ie1.a;
            case 1:
                float fFloatValue = ((Number) obj).floatValue();
                c51 c51Var = this.f;
                hg hgVar = c51Var.c;
                float fM = vn0.m(fFloatValue, hgVar.a, hgVar.b);
                boolean z = true;
                int i2 = c51Var.a;
                if (i2 > 0 && (i = i2 + 1) >= 0) {
                    float fAbs = fM;
                    float f = fAbs;
                    int i3 = 0;
                    while (true) {
                        float fS = hm.S(hgVar.a, hgVar.b, i3 / i);
                        float f2 = fS - fM;
                        if (Math.abs(f2) <= fAbs) {
                            fAbs = Math.abs(f2);
                            f = fS;
                        }
                        if (i3 != i) {
                            i3++;
                        } else {
                            fM = f;
                        }
                    }
                }
                nr0 nr0Var = c51Var.d;
                if (fM == nr0Var.g()) {
                    z = false;
                } else {
                    if (fM != nr0Var.g()) {
                        ex exVar = c51Var.e;
                        if (exVar != null) {
                            exVar.g(Float.valueOf(fM));
                        } else {
                            c51Var.c(fM);
                        }
                    }
                    cx cxVar = c51Var.b;
                    if (cxVar != null) {
                        cxVar.a();
                    }
                }
                return Boolean.valueOf(z);
            default:
                long j = ((io0) obj).a;
                c51 c51Var2 = this.f;
                c51Var2.a(0.0f);
                c51Var2.l.a();
                return ie1.a;
        }
    }
}
