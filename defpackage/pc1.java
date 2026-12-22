package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pc1 {
    public final boolean a = false;
    public final boolean b = false;
    public final float c = 0.5f;
    public final float d = 0.48f;
    public final float e = 0.24f;
    public final float f = 0.24f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pc1)) {
            return false;
        }
        pc1 pc1Var = (pc1) obj;
        return this.a == pc1Var.a && this.b == pc1Var.b && Float.compare(this.c, pc1Var.c) == 0 && Float.compare(this.d, pc1Var.d) == 0 && Float.compare(this.e, pc1Var.e) == 0 && Float.compare(this.f, pc1Var.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + z1.g(this.e, z1.g(this.d, z1.g(this.c, r71.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31), 31), 31);
    }

    public final String toString() {
        return "TrackingBoxUi(active=" + this.a + ", locked=" + this.b + ", cx=" + this.c + ", cy=" + this.d + ", bw=" + this.e + ", bh=" + this.f + ")";
    }
}
