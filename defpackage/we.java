package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class we extends xe {
    public final Throwable a;

    public we(Throwable th) {
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof we) {
            if (g60.p(this.a, ((we) obj).a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // defpackage.xe
    public final String toString() {
        return "Closed(" + this.a + ')';
    }
}
