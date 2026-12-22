package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mq0 extends oq0 {
    public final vv0 a;

    public mq0(vv0 vv0Var) {
        this.a = vv0Var;
    }

    @Override // defpackage.oq0
    public final vv0 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mq0) {
            return g60.p(this.a, ((mq0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
