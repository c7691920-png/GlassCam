package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tw {
    public final int a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tw) {
            return this.a == ((tw) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i = this.a;
        if (a(i, 0)) {
            return "Normal";
        }
        return a(i, 1) ? "Italic" : "Invalid";
    }
}
