package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class md0 {
    public final float a;
    public final float b;
    public final double c;
    public final double d;
    public final double e;
    public final double f;

    public md0(float f, float f2) {
        this.a = f;
        this.b = f2;
        double dL = vn0.l(f, 0.22d, 0.998d);
        double dMax = Math.max(4.0d, f2);
        double d = dL * dMax;
        this.c = d;
        double dSqrt = Math.sqrt(Math.max(4.0E-4d, 1.0d - (dL * dL)));
        double d2 = dMax * dSqrt;
        this.d = d2;
        double d3 = dL / dSqrt;
        this.e = d3;
        this.f = 1.0d - (1.0d - (((Math.sin(d2) * d3) + Math.cos(d2)) * Math.exp(-d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof md0)) {
            return false;
        }
        md0 md0Var = (md0) obj;
        return Float.compare(this.a, md0Var.a) == 0 && Float.compare(this.b, md0Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SpringSpec(dampingRatio=" + this.a + ", frequency=" + this.b + ")";
    }
}
