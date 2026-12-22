package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ev {
    public final int a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static String b(int i) {
        if (a(i, 1)) {
            return "Next";
        }
        if (a(i, 2)) {
            return "Previous";
        }
        if (a(i, 3)) {
            return "Left";
        }
        if (a(i, 4)) {
            return "Right";
        }
        if (a(i, 5)) {
            return "Up";
        }
        if (a(i, 6)) {
            return "Down";
        }
        if (a(i, 7)) {
            return "Enter";
        }
        return a(i, 8) ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ev) {
            return this.a == ((ev) obj).a;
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
