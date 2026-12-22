package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class rl extends p implements jl {
    public static final ql e = new ql(d2.s, new kb(3));

    public rl() {
        super(d2.s);
    }

    @Override // defpackage.p, defpackage.pl
    public final nl c(ol olVar) {
        nl nlVar;
        g60.v(olVar, "key");
        if (!(olVar instanceof ql)) {
            if (d2.s == olVar) {
                return this;
            }
            return null;
        }
        ql qlVar = (ql) olVar;
        ol olVar2 = this.d;
        if ((olVar2 == qlVar || qlVar.e == olVar2) && (nlVar = (nl) qlVar.d.g(this)) != null) {
            return nlVar;
        }
        return null;
    }

    public abstract void f(pl plVar, Runnable runnable);

    public boolean i(pl plVar) {
        return !(this instanceof de1);
    }

    public rl j(String str, int i) {
        g60.w(i);
        return new vb0(this, i, str);
    }

    @Override // defpackage.p, defpackage.pl
    public final pl q(ol olVar) {
        g60.v(olVar, "key");
        boolean z = olVar instanceof ql;
        or orVar = or.d;
        if (z) {
            ql qlVar = (ql) olVar;
            ol olVar2 = this.d;
            if ((olVar2 == qlVar || qlVar.e == olVar2) && ((nl) qlVar.d.g(this)) != null) {
                return orVar;
            }
        } else if (d2.s == olVar) {
            return orVar;
        }
        return this;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + hm.M(this);
    }
}
