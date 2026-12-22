package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x20 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ ex f;
    public final /* synthetic */ ex g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x20(ex exVar, ex exVar2, int i) {
        super(1);
        this.e = i;
        this.f = exVar;
        this.g = exVar2;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        int i;
        switch (this.e) {
            case 0:
                v51 v51Var = (v51) obj;
                synchronized (x51.b) {
                    i = x51.d;
                    x51.d = i + 1;
                }
                return new fm0(i, v51Var, this.f, this.g);
            case 1:
                this.f.g(obj);
                this.g.g(obj);
                return ie1.a;
            default:
                this.f.g(obj);
                this.g.g(obj);
                return ie1.a;
        }
    }
}
