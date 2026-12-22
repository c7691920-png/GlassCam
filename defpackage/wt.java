package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wt {
    public final float a;
    public final gu b;

    public wt(float f, gu guVar) {
        this.a = f;
        this.b = guVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wt)) {
            return false;
        }
        wt wtVar = (wt) obj;
        return Float.compare(this.a, wtVar.a) == 0 && g60.p(this.b, wtVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Fade(alpha=" + this.a + ", animationSpec=" + this.b + ')';
    }
}
