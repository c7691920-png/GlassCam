package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class e81 implements ue1 {
    public final Object a;

    public e81(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.ue1
    public final Object a(zr0 zr0Var) {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e81) && g60.p(this.a, ((e81) obj).a);
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.a + ')';
    }
}
