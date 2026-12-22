package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zb0 implements qw {
    public final float a;

    public zb0(float f) {
        this.a = f;
    }

    @Override // defpackage.qw
    public final float a(float f) {
        return f / this.a;
    }

    @Override // defpackage.qw
    public final float b(float f) {
        return f * this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zb0) && Float.compare(this.a, ((zb0) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "LinearFontScaleConverter(fontScale=" + this.a + ')';
    }
}
