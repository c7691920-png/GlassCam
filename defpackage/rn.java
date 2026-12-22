package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface rn {
    default long C(long j) {
        if (j != 9205357640488583168L) {
            return go0.a(J(Float.intBitsToFloat((int) (j >> 32))), J(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    default float E() {
        return 0 / getDensity();
    }

    default long F(float f) {
        float[] fArr = rw.a;
        if (!(p() >= 1.03f)) {
            return en0.v(f / p(), 4294967296L);
        }
        qw qwVarA = rw.a(p());
        return en0.v(qwVarA != null ? qwVarA.a(f) : f / p(), 4294967296L);
    }

    default float J(float f) {
        return getDensity() * f;
    }

    default float L(long j) {
        if (yb1.a(xb1.b(j), 4294967296L)) {
            return J(d0(j));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    default long X(float f) {
        return F(e0(f));
    }

    default float d0(long j) {
        if (!yb1.a(xb1.b(j), 4294967296L)) {
            throw new IllegalStateException("Only Sp can convert to Px");
        }
        float[] fArr = rw.a;
        if (p() < 1.03f) {
            return p() * xb1.c(j);
        }
        qw qwVarA = rw.a(p());
        float fC = xb1.c(j);
        return qwVarA == null ? p() * fC : qwVarA.b(fC);
    }

    default float e0(float f) {
        return f / getDensity();
    }

    float getDensity();

    default int h(float f) {
        float fJ = J(f);
        if (Float.isInfinite(fJ)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fJ);
    }

    float p();
}
