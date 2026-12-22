package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w90 {
    public final Object a;
    public final x90 b;
    public final or0 c = go0.k(-1);
    public final or0 d = go0.k(0);
    public final qr0 e;
    public final qr0 f;

    public w90(Object obj, x90 x90Var) {
        this.a = obj;
        this.b = x90Var;
        d2 d2Var = d2.M;
        this.e = wk0.E(null, d2Var);
        this.f = wk0.E(null, d2Var);
    }

    public final w90 a() {
        or0 or0Var = this.d;
        if (or0Var.g() == 0) {
            this.b.d.add(this);
            w90 w90Var = (w90) this.f.getValue();
            if (w90Var != null) {
                w90Var.a();
            } else {
                w90Var = null;
            }
            this.e.setValue(w90Var);
        }
        or0Var.h(or0Var.g() + 1);
        return this;
    }

    public final void b() {
        or0 or0Var = this.d;
        if (or0Var.g() <= 0) {
            throw new IllegalStateException("Release should only be called once");
        }
        or0Var.h(or0Var.g() - 1);
        if (or0Var.g() == 0) {
            this.b.d.remove(this);
            qr0 qr0Var = this.e;
            w90 w90Var = (w90) qr0Var.getValue();
            if (w90Var != null) {
                w90Var.b();
            }
            qr0Var.setValue(null);
        }
    }
}
