package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tc1 implements m71 {
    public final wc1 d;
    public s70 e;
    public s70 f;
    public final /* synthetic */ uc1 g;

    /* JADX WARN: Multi-variable type inference failed */
    public tc1(uc1 uc1Var, wc1 wc1Var, ex exVar, ex exVar2) {
        this.g = uc1Var;
        this.d = wc1Var;
        this.e = (s70) exVar;
        this.f = (s70) exVar2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ex, s70] */
    /* JADX WARN: Type inference failed for: r1v13, types: [ex, s70] */
    /* JADX WARN: Type inference failed for: r1v4, types: [ex, s70] */
    /* JADX WARN: Type inference failed for: r3v6, types: [ex, s70] */
    public final void a(vc1 vc1Var) {
        Object objG = this.f.g(vc1Var.b);
        boolean zG = this.g.c.g();
        wc1 wc1Var = this.d;
        if (zG) {
            wc1Var.f(this.f.g(vc1Var.a), objG, (gu) this.e.g(vc1Var));
            return;
        }
        gu guVar = (gu) this.e.g(vc1Var);
        if (wc1Var.j && g60.p(objG, null)) {
            return;
        }
        qr0 qr0Var = wc1Var.e;
        boolean zP = g60.p(qr0Var.getValue(), objG);
        nr0 nr0Var = wc1Var.i;
        if (zP && nr0Var.g() == -1.0f) {
            return;
        }
        qr0Var.setValue(objG);
        wc1Var.f.setValue(guVar);
        float fG = nr0Var.g();
        qr0 qr0Var2 = wc1Var.k;
        Object value = fG == -3.0f ? objG : qr0Var2.getValue();
        qr0 qr0Var3 = wc1Var.h;
        wc1Var.e(value, !((Boolean) qr0Var3.getValue()).booleanValue());
        qr0Var3.setValue(Boolean.valueOf(nr0Var.g() == -3.0f));
        if (nr0Var.g() >= 0.0f) {
            qr0Var2.setValue(wc1Var.a().b((long) (nr0Var.g() * wc1Var.a().c())));
        } else if (nr0Var.g() == -3.0f) {
            qr0Var2.setValue(objG);
        }
        wc1Var.j = false;
        nr0Var.h(-1.0f);
    }

    @Override // defpackage.m71
    public final Object getValue() {
        a(this.g.c.f());
        return this.d.k.getValue();
    }
}
