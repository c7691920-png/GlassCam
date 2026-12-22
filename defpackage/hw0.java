package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hw0 extends s70 implements cx {
    public final /* synthetic */ dz0 e;
    public final /* synthetic */ uz0 f;
    public final /* synthetic */ iz0 g;
    public final /* synthetic */ String h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object[] j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw0(dz0 dz0Var, uz0 uz0Var, iz0 iz0Var, String str, Object obj, Object[] objArr) {
        super(0);
        this.e = dz0Var;
        this.f = uz0Var;
        this.g = iz0Var;
        this.h = str;
        this.i = obj;
        this.j = objArr;
    }

    @Override // defpackage.cx
    public final Object a() {
        boolean z;
        dz0 dz0Var = this.e;
        iz0 iz0Var = dz0Var.e;
        iz0 iz0Var2 = this.g;
        boolean z2 = true;
        if (iz0Var != iz0Var2) {
            dz0Var.e = iz0Var2;
            z = true;
        } else {
            z = false;
        }
        String str = dz0Var.f;
        String str2 = this.h;
        if (g60.p(str, str2)) {
            z2 = z;
        } else {
            dz0Var.f = str2;
        }
        dz0Var.d = this.f;
        dz0Var.g = this.i;
        dz0Var.h = this.j;
        p7 p7Var = dz0Var.i;
        if (p7Var != null && z2) {
            p7Var.y();
            dz0Var.i = null;
            dz0Var.b();
        }
        return ie1.a;
    }
}
