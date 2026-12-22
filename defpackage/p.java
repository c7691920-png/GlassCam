package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class p implements nl {
    public final ol d;

    public p(ol olVar) {
        this.d = olVar;
    }

    @Override // defpackage.pl
    public nl c(ol olVar) {
        return g60.J(this, olVar);
    }

    @Override // defpackage.nl
    public final ol getKey() {
        return this.d;
    }

    @Override // defpackage.pl
    public pl q(ol olVar) {
        return g60.Q(this, olVar);
    }

    @Override // defpackage.pl
    public final Object s(Object obj, gx gxVar) {
        return gxVar.f(obj, this);
    }

    @Override // defpackage.pl
    public final pl u(pl plVar) {
        return g60.R(this, plVar);
    }
}
