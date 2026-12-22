package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class bd1 {
    public final wt a;
    public final boolean b;
    public final Map c;

    public bd1(wt wtVar, yi0 yi0Var, boolean z, Map map) {
        this.a = wtVar;
        this.b = z;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd1)) {
            return false;
        }
        bd1 bd1Var = (bd1) obj;
        return g60.p(this.a, bd1Var.a) && g60.p(null, null) && g60.p(null, null) && g60.p(null, null) && this.b == bd1Var.b && g60.p(this.c, bd1Var.c);
    }

    public final int hashCode() {
        wt wtVar = this.a;
        return this.c.hashCode() + r71.b((((wtVar == null ? 0 : wtVar.hashCode()) * 961) + 0) * 961, 31, this.b);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.a + ", slide=null, changeSize=" + ((Object) null) + ", scale=null, hold=" + this.b + ", effectsMap=" + this.c + ')';
    }

    public /* synthetic */ bd1(wt wtVar, yi0 yi0Var, boolean z, LinkedHashMap linkedHashMap, int i) {
        this((i & 1) != 0 ? null : wtVar, (i & 4) != 0 ? null : yi0Var, (i & 16) != 0 ? false : z, (i & 32) != 0 ? rr.d : linkedHashMap);
    }
}
