package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class j2 {
    public int a;

    public j2(int i) {
        this.a = i;
    }

    public final boolean a() {
        return this.a != Integer.MIN_VALUE;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{ location = ");
        return z1.o(sb, this.a, " }");
    }
}
