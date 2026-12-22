package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vo extends s70 implements cx {
    public final /* synthetic */ boolean e;
    public final /* synthetic */ rz0 f;
    public final /* synthetic */ String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo(boolean z, rz0 rz0Var, String str) {
        super(0);
        this.e = z;
        this.f = rz0Var;
        this.g = str;
    }

    @Override // defpackage.cx
    public final Object a() {
        if (this.e) {
            rz0 rz0Var = this.f;
            rz0Var.getClass();
            String str = this.g;
            g60.v(str, "key");
            rz0Var.a.b(str);
        }
        return ie1.a;
    }
}
