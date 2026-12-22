package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pb1 {
    public final long a;
    public final long b;

    public pb1(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pb1)) {
            return false;
        }
        pb1 pb1Var = (pb1) obj;
        return sg.c(this.a, pb1Var.a) && sg.c(this.b, pb1Var.b);
    }

    public final int hashCode() {
        int i = sg.h;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionColors(selectionHandleColor=");
        z1.u(this.a, sb, ", selectionBackgroundColor=");
        sb.append((Object) sg.i(this.b));
        sb.append(')');
        return sb.toString();
    }
}
