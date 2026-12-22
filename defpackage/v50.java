package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class v50 extends t50 {
    public static final v50 g = new v50(1, 0, 1);

    @Override // defpackage.t50
    public final boolean equals(Object obj) {
        if (obj instanceof v50) {
            if (!isEmpty() || !((v50) obj).isEmpty()) {
                v50 v50Var = (v50) obj;
                if (this.d == v50Var.d) {
                    if (this.e == v50Var.e) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.t50
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.d * 31) + this.e;
    }

    @Override // defpackage.t50
    public final boolean isEmpty() {
        return this.d > this.e;
    }

    @Override // defpackage.t50
    public final String toString() {
        return this.d + ".." + this.e;
    }
}
