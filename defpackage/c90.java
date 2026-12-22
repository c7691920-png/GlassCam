package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c90 extends ok0 implements rr0 {
    public float q;
    public boolean r;

    @Override // defpackage.rr0
    public final Object Z(Object obj) {
        qy0 qy0Var = obj instanceof qy0 ? (qy0) obj : null;
        if (qy0Var == null) {
            qy0Var = new qy0();
            qy0Var.a = 0.0f;
            qy0Var.b = true;
        }
        qy0Var.a = this.q;
        qy0Var.b = this.r;
        return qy0Var;
    }
}
