package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class al {
    public final ga a;
    public final pd b;

    public al(ga gaVar, pd pdVar) {
        this.a = gaVar;
        this.b = pdVar;
    }

    public final String toString() {
        pd pdVar = this.b;
        if (pdVar.h.c(tl.e) != null) {
            throw new ClassCastException();
        }
        StringBuilder sb = new StringBuilder("Request@");
        int iHashCode = hashCode();
        wi0.t(16);
        String string = Integer.toString(iHashCode, 16);
        g60.u(string, "toString(this, checkRadix(radix))");
        sb.append(string);
        sb.append("(currentBounds()=");
        sb.append(this.a.a());
        sb.append(", continuation=");
        sb.append(pdVar);
        sb.append(')');
        return sb.toString();
    }
}
