package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tn implements rn {
    public final float d;
    public final float e;
    public final qw f;

    public tn(float f, float f2, qw qwVar) {
        this.d = f;
        this.e = f2;
        this.f = qwVar;
    }

    @Override // defpackage.rn
    public final long F(float f) {
        return en0.v(this.f.a(f), 4294967296L);
    }

    @Override // defpackage.rn
    public final float d0(long j) {
        if (yb1.a(xb1.b(j), 4294967296L)) {
            return this.f.b(xb1.c(j));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tn)) {
            return false;
        }
        tn tnVar = (tn) obj;
        return Float.compare(this.d, tnVar.d) == 0 && Float.compare(this.e, tnVar.e) == 0 && g60.p(this.f, tnVar.f);
    }

    @Override // defpackage.rn
    public final float getDensity() {
        return this.d;
    }

    public final int hashCode() {
        return this.f.hashCode() + z1.g(this.e, Float.hashCode(this.d) * 31, 31);
    }

    @Override // defpackage.rn
    public final float p() {
        return this.e;
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.d + ", fontScale=" + this.e + ", converter=" + this.f + ')';
    }
}
