package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class e7 extends h7 {
    public float a;
    public float b;

    public e7(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    @Override // defpackage.h7
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i != 1) {
            return 0.0f;
        }
        return this.b;
    }

    @Override // defpackage.h7
    public final int b() {
        return 2;
    }

    @Override // defpackage.h7
    public final h7 c() {
        return new e7(0.0f, 0.0f);
    }

    @Override // defpackage.h7
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
    }

    @Override // defpackage.h7
    public final void e(float f, int i) {
        if (i == 0) {
            this.a = f;
        } else {
            if (i != 1) {
                return;
            }
            this.b = f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e7) {
            e7 e7Var = (e7) obj;
            if (e7Var.a == this.a && e7Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.a + ", v2 = " + this.b;
    }
}
