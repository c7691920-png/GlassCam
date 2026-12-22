package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sa1 {
    public final int a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static String b(int i) {
        if (a(i, 1)) {
            return "Left";
        }
        if (a(i, 2)) {
            return "Right";
        }
        if (a(i, 3)) {
            return "Center";
        }
        if (a(i, 4)) {
            return "Justify";
        }
        if (a(i, 5)) {
            return "Start";
        }
        if (a(i, 6)) {
            return "End";
        }
        return a(i, Integer.MIN_VALUE) ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sa1) {
            return this.a == ((sa1) obj).a;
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
