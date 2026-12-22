package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class l71 {
    public final long a;
    public final long b;

    public l71(long j, long j2) {
        this.a = j;
        this.b = j2;
        if (j < 0) {
            throw new IllegalArgumentException(("stopTimeout(" + j + " ms) cannot be negative").toString());
        }
        if (j2 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j2 + " ms) cannot be negative").toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l71) {
            l71 l71Var = (l71) obj;
            if (this.a == l71Var.a && this.b == l71Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        pd0 pd0Var = new pd0(2);
        long j = this.a;
        if (j > 0) {
            pd0Var.add("stopTimeout=" + j + "ms");
        }
        long j2 = this.b;
        if (j2 < Long.MAX_VALUE) {
            pd0Var.add("replayExpiration=" + j2 + "ms");
        }
        pd0Var.f();
        pd0Var.f = true;
        if (pd0Var.e <= 0) {
            pd0Var = pd0.g;
        }
        return "SharingStarted.WhileSubscribed(" + lg.l0(pd0Var, null, null, null, null, 63) + ')';
    }
}
