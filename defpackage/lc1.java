package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lc1 extends s70 implements cx {
    public final /* synthetic */ ex e;
    public final /* synthetic */ boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc1(ex exVar, boolean z) {
        super(0);
        this.e = exVar;
        this.f = z;
    }

    @Override // defpackage.cx
    public final Object a() {
        this.e.g(Boolean.valueOf(!this.f));
        return ie1.a;
    }
}
