package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class kh implements pl, Serializable {
    public final pl d;
    public final nl e;

    public kh(nl nlVar, pl plVar) {
        g60.v(plVar, "left");
        g60.v(nlVar, "element");
        this.d = plVar;
        this.e = nlVar;
    }

    @Override // defpackage.pl
    public final nl c(ol olVar) {
        g60.v(olVar, "key");
        kh khVar = this;
        while (true) {
            nl nlVarC = khVar.e.c(olVar);
            if (nlVarC != null) {
                return nlVarC;
            }
            pl plVar = khVar.d;
            if (!(plVar instanceof kh)) {
                return plVar.c(olVar);
            }
            khVar = (kh) plVar;
        }
    }

    public final boolean equals(Object obj) {
        boolean zP;
        if (this != obj) {
            if (!(obj instanceof kh)) {
                return false;
            }
            kh khVar = (kh) obj;
            khVar.getClass();
            int i = 2;
            kh khVar2 = khVar;
            int i2 = 2;
            while (true) {
                pl plVar = khVar2.d;
                khVar2 = plVar instanceof kh ? (kh) plVar : null;
                if (khVar2 == null) {
                    break;
                }
                i2++;
            }
            kh khVar3 = this;
            while (true) {
                pl plVar2 = khVar3.d;
                khVar3 = plVar2 instanceof kh ? (kh) plVar2 : null;
                if (khVar3 == null) {
                    break;
                }
                i++;
            }
            if (i2 != i) {
                return false;
            }
            kh khVar4 = this;
            while (true) {
                nl nlVar = khVar4.e;
                if (!g60.p(khVar.c(nlVar.getKey()), nlVar)) {
                    zP = false;
                    break;
                }
                pl plVar3 = khVar4.d;
                if (!(plVar3 instanceof kh)) {
                    g60.t(plVar3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                    nl nlVar2 = (nl) plVar3;
                    zP = g60.p(khVar.c(nlVar2.getKey()), nlVar2);
                    break;
                }
                khVar4 = (kh) plVar3;
            }
            if (!zP) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.e.hashCode() + this.d.hashCode();
    }

    @Override // defpackage.pl
    public final pl q(ol olVar) {
        g60.v(olVar, "key");
        nl nlVar = this.e;
        nl nlVarC = nlVar.c(olVar);
        pl plVar = this.d;
        if (nlVarC != null) {
            return plVar;
        }
        pl plVarQ = plVar.q(olVar);
        if (plVarQ == plVar) {
            return this;
        }
        return plVarQ == or.d ? nlVar : new kh(nlVar, plVarQ);
    }

    @Override // defpackage.pl
    public final Object s(Object obj, gx gxVar) {
        return gxVar.f(this.d.s(obj, gxVar), this.e);
    }

    public final String toString() {
        return "[" + ((String) s("", new dd(1))) + ']';
    }

    @Override // defpackage.pl
    public final pl u(pl plVar) {
        g60.v(plVar, "context");
        return plVar == or.d ? this : (pl) plVar.s(this, new dd(2));
    }
}
