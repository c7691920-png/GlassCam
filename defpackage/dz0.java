package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dz0 implements fw0 {
    public uz0 d;
    public iz0 e;
    public String f;
    public Object g;
    public Object[] h;
    public p7 i;
    public final b j = new b(16, this);

    public dz0(uz0 uz0Var, iz0 iz0Var, String str, Object obj, Object[] objArr) {
        this.d = uz0Var;
        this.e = iz0Var;
        this.f = str;
        this.g = obj;
        this.h = objArr;
    }

    @Override // defpackage.fw0
    public final void a() {
        p7 p7Var = this.i;
        if (p7Var != null) {
            p7Var.y();
        }
    }

    public final void b() {
        String strF;
        iz0 iz0Var = this.e;
        if (this.i != null) {
            throw new IllegalArgumentException(("entry(" + this.i + ") is not null").toString());
        }
        if (iz0Var != null) {
            b bVar = this.j;
            Object objA = bVar.a();
            if (objA == null || iz0Var.d(objA)) {
                this.i = iz0Var.a(this.f, bVar);
                return;
            }
            if (objA instanceof b61) {
                b61 b61Var = (b61) objA;
                if (b61Var.d() == d2.G || b61Var.d() == d2.M || b61Var.d() == d2.K) {
                    strF = "MutableState containing " + b61Var.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strF = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strF = hl0.f(objA);
            }
            throw new IllegalArgumentException(strF);
        }
    }

    @Override // defpackage.fw0
    public final void c() {
        b();
    }

    @Override // defpackage.fw0
    public final void d() {
        p7 p7Var = this.i;
        if (p7Var != null) {
            p7Var.y();
        }
    }
}
