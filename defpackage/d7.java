package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class d7 extends h7 {
    public float a;

    public d7(float f) {
        this.a = f;
    }

    @Override // defpackage.h7
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        return 0.0f;
    }

    @Override // defpackage.h7
    public final int b() {
        return 1;
    }

    @Override // defpackage.h7
    public final h7 c() {
        return new d7(0.0f);
    }

    @Override // defpackage.h7
    public final void d() {
        this.a = 0.0f;
    }

    @Override // defpackage.h7
    public final void e(float f, int i) {
        if (i == 0) {
            this.a = f;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d7) && ((d7) obj).a == this.a;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.a;
    }
}
