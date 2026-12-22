package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qo implements fw0 {
    public final ex d;
    public ro e;

    public qo(ex exVar) {
        this.d = exVar;
    }

    @Override // defpackage.fw0
    public final void a() {
        ro roVar = this.e;
        if (roVar != null) {
            roVar.a();
        }
        this.e = null;
    }

    @Override // defpackage.fw0
    public final void c() {
        this.e = (ro) this.d.g(g60.c);
    }

    @Override // defpackage.fw0
    public final void d() {
    }
}
