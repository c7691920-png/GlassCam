package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class k91 implements d90, Serializable {
    public cx d;
    public volatile Object e;
    public final Object f;

    public k91(cx cxVar) {
        g60.v(cxVar, "initializer");
        this.d = cxVar;
        this.e = d2.O;
        this.f = this;
    }

    @Override // defpackage.d90
    public final Object getValue() {
        Object objA;
        Object obj = this.e;
        d2 d2Var = d2.O;
        if (obj != d2Var) {
            return obj;
        }
        synchronized (this.f) {
            objA = this.e;
            if (objA == d2Var) {
                cx cxVar = this.d;
                g60.s(cxVar);
                objA = cxVar.a();
                this.e = objA;
                this.d = null;
            }
        }
        return objA;
    }

    public final String toString() {
        return this.e != d2.O ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
