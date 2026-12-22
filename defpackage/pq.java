package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pq implements ue1 {
    public final qr0 a;

    public pq(qr0 qr0Var) {
        this.a = qr0Var;
    }

    @Override // defpackage.ue1
    public final Object a(zr0 zr0Var) {
        return this.a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pq) && this.a.equals(((pq) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.a + ')';
    }
}
