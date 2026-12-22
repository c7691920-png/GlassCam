package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class x11 implements Iterable, e70 {
    public final LinkedHashMap d = new LinkedHashMap();
    public boolean e;
    public boolean f;

    public final boolean a(i21 i21Var) {
        return this.d.containsKey(i21Var);
    }

    public final Object b(i21 i21Var) {
        Object obj = this.d.get(i21Var);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + i21Var + " - consider getOrElse or getOrNull");
    }

    public final void c(i21 i21Var, Object obj) {
        boolean z = obj instanceof k0;
        LinkedHashMap linkedHashMap = this.d;
        if (!z || !linkedHashMap.containsKey(i21Var)) {
            linkedHashMap.put(i21Var, obj);
            return;
        }
        Object obj2 = linkedHashMap.get(i21Var);
        g60.t(obj2, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        k0 k0Var = (k0) obj2;
        k0 k0Var2 = (k0) obj;
        String str = k0Var2.a;
        if (str == null) {
            str = k0Var.a;
        }
        kx kxVar = k0Var2.b;
        if (kxVar == null) {
            kxVar = k0Var.b;
        }
        linkedHashMap.put(i21Var, new k0(str, kxVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x11)) {
            return false;
        }
        x11 x11Var = (x11) obj;
        return g60.p(this.d, x11Var.d) && this.e == x11Var.e && this.f == x11Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + r71.b(this.d.hashCode() * 31, 31, this.e);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.d.entrySet().iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.e) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.f) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : this.d.entrySet()) {
            i21 i21Var = (i21) entry.getKey();
            Object value = entry.getValue();
            sb.append(str);
            sb.append(i21Var.a);
            sb.append(" : ");
            sb.append(value);
            str = ", ";
        }
        return od1.U(this) + "{ " + ((Object) sb) + " }";
    }
}
