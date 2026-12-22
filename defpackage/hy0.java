package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hy0 {
    public static final boolean a(int i) {
        return 2 == i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hy0)) {
            return false;
        }
        ((hy0) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(2);
    }

    public final String toString() {
        return a(2) ? "Switch" : "Unknown";
    }
}
