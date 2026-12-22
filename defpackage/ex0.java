package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class ex0 implements Serializable {
    public final Throwable d;

    public ex0(Throwable th) {
        g60.v(th, "exception");
        this.d = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ex0) {
            if (g60.p(this.d, ((ex0) obj).d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.d + ')';
    }
}
