package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class p60 extends w60 {
    public final /* synthetic */ int h;
    public final Object i;

    public /* synthetic */ p60(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // defpackage.w60
    public final boolean k() {
        switch (this.h) {
        }
        return false;
    }

    @Override // defpackage.w60
    public final void l(Throwable th) {
        switch (this.h) {
            case 0:
                ((ex) this.i).g(th);
                break;
            default:
                Object obj = a70.d.get(j());
                boolean z = obj instanceof di;
                x60 x60Var = (x60) this.i;
                if (!z) {
                    x60Var.o(f60.T(obj));
                } else {
                    x60Var.o(k2.m(((di) obj).a));
                }
                break;
        }
    }
}
