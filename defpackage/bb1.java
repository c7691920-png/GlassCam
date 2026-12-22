package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bb1 {
    public final k7 a;
    public final long b;
    public final ob1 c;

    static {
        int i = vz0.a;
    }

    public bb1(k7 k7Var, long j, ob1 ob1Var) {
        ob1 ob1Var2;
        this.a = k7Var;
        String str = k7Var.a;
        int length = str.length();
        int i = ob1.c;
        int i2 = (int) (j >> 32);
        int iN = vn0.n(i2, 0, length);
        int i3 = (int) (j & 4294967295L);
        int iN2 = vn0.n(i3, 0, length);
        this.b = (iN == i2 && iN2 == i3) ? j : hl0.a(iN, iN2);
        if (ob1Var != null) {
            int length2 = str.length();
            long j2 = ob1Var.a;
            int i4 = (int) (j2 >> 32);
            int iN3 = vn0.n(i4, 0, length2);
            int i5 = (int) (j2 & 4294967295L);
            int iN4 = vn0.n(i5, 0, length2);
            ob1Var2 = new ob1((iN3 == i4 && iN4 == i5) ? j2 : hl0.a(iN3, iN4));
        } else {
            ob1Var2 = null;
        }
        this.c = ob1Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bb1)) {
            return false;
        }
        bb1 bb1Var = (bb1) obj;
        long j = bb1Var.b;
        int i = ob1.c;
        return this.b == j && g60.p(this.c, bb1Var.c) && g60.p(this.a, bb1Var.a);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = ob1.c;
        int iH = z1.h(this.b, iHashCode, 31);
        ob1 ob1Var = this.c;
        return iH + (ob1Var != null ? Long.hashCode(ob1Var.a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.a) + "', selection=" + ((Object) ob1.a(this.b)) + ", composition=" + this.c + ')';
    }
}
