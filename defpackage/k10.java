package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k10 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ c20 e;

    public /* synthetic */ k10(c20 c20Var, int i) {
        this.d = i;
        this.e = c20Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c20 c20Var = this.e;
        switch (this.d) {
            case 0:
                c20Var.D();
                break;
            case 1:
                c20Var.o1.setVisibility(8);
                break;
            default:
                int i = c20.u1;
                c20Var.D();
                break;
        }
    }
}
