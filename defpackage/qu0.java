package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qu0 implements gm0, wl {
    public final pl d;
    public final /* synthetic */ gm0 e;

    public qu0(gm0 gm0Var, pl plVar) {
        this.d = plVar;
        this.e = gm0Var;
    }

    @Override // defpackage.wl
    public final pl getCoroutineContext() {
        return this.d;
    }

    @Override // defpackage.m71
    public final Object getValue() {
        return this.e.getValue();
    }

    @Override // defpackage.gm0
    public final void setValue(Object obj) {
        this.e.setValue(obj);
    }
}
