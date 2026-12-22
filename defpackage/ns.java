package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ns {
    public static final ns b;
    public static final ns c;
    public final bd1 a;

    static {
        LinkedHashMap linkedHashMap = null;
        wt wtVar = null;
        yi0 yi0Var = null;
        b = new ns(new bd1(wtVar, yi0Var, false, linkedHashMap, 63));
        c = new ns(new bd1(wtVar, yi0Var, true, linkedHashMap, 47));
    }

    public ns(bd1 bd1Var) {
        this.a = bd1Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ns) && g60.p(((ns) obj).a, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "ExitTransition.None";
        }
        if (equals(c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        StringBuilder sb = new StringBuilder("ExitTransition: \nFade - ");
        bd1 bd1Var = this.a;
        wt wtVar = bd1Var.a;
        sb.append(wtVar != null ? wtVar.toString() : null);
        sb.append(",\nSlide - ");
        sb.append((String) null);
        sb.append(",\nShrink - ");
        sb.append((String) null);
        sb.append(",\nScale - ");
        sb.append((String) null);
        sb.append(",\nKeepUntilTransitionsFinished - ");
        sb.append(bd1Var.b);
        return sb.toString();
    }
}
