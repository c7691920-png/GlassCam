package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ab1 {
    public final int a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static String b(int i) {
        if (a(i, 1)) {
            return "Ltr";
        }
        if (a(i, 2)) {
            return "Rtl";
        }
        if (a(i, 3)) {
            return "Content";
        }
        if (a(i, 4)) {
            return "ContentOrLtr";
        }
        if (a(i, 5)) {
            return "ContentOrRtl";
        }
        return a(i, Integer.MIN_VALUE) ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ab1) {
            return this.a == ((ab1) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return b(this.a);
    }
}
