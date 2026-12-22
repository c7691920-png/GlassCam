package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x50 {
    public int a;

    public x50(int i) {
        this.a = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRef(element = ");
        sb.append(this.a);
        sb.append(")@");
        int iHashCode = hashCode();
        wi0.t(16);
        String string = Integer.toString(iHashCode, 16);
        g60.u(string, "toString(this, checkRadix(radix))");
        sb.append(string);
        return sb.toString();
    }
}
