package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tt0 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof tt0) {
            return this.a == ((tt0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return "PointerKeyboardModifiers(packedValue=" + this.a + ')';
    }
}
