package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class or implements pl, Serializable {
    public static final or d = new or();
    private static final long serialVersionUID = 0;

    @Override // defpackage.pl
    public final nl c(ol olVar) {
        g60.v(olVar, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // defpackage.pl
    public final pl q(ol olVar) {
        g60.v(olVar, "key");
        return this;
    }

    @Override // defpackage.pl
    public final Object s(Object obj, gx gxVar) {
        return obj;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // defpackage.pl
    public final pl u(pl plVar) {
        g60.v(plVar, "context");
        return plVar;
    }
}
