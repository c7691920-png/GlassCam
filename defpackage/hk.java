package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hk implements ue1 {
    @Override // defpackage.ue1
    public final Object a(zr0 zr0Var) {
        return i1.v.g(zr0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hk)) {
            return false;
        }
        Object obj2 = i1.v;
        ((hk) obj).getClass();
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return i1.v.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + i1.v + ')';
    }
}
