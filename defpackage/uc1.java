package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class uc1 {
    public final q7 a;
    public final qr0 b = wk0.E(null, d2.M);
    public final /* synthetic */ ad1 c;

    public uc1(q7 q7Var, ad1 ad1Var, String str) {
        this.c = ad1Var;
        this.a = q7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final tc1 a(ex exVar, ex exVar2) {
        qr0 qr0Var = this.b;
        tc1 tc1Var = (tc1) qr0Var.getValue();
        ad1 ad1Var = this.c;
        if (tc1Var == null) {
            Object objG = exVar2.g(ad1Var.c());
            Object objG2 = exVar2.g(ad1Var.c());
            q7 q7Var = this.a;
            h7 h7Var = (h7) ((ex) q7Var.e).g(objG2);
            h7Var.d();
            wc1 wc1Var = new wc1(ad1Var, objG, h7Var, q7Var);
            tc1Var = new tc1(this, wc1Var, exVar, exVar2);
            qr0Var.setValue(tc1Var);
            ad1Var.i.add(wc1Var);
        }
        tc1Var.f = (s70) exVar2;
        tc1Var.e = (s70) exVar;
        tc1Var.a(ad1Var.f());
        return tc1Var;
    }
}
