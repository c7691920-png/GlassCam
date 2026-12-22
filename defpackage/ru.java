package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ru implements ou {
    public final int a;
    public final int b;
    public final qq c;
    public final long d;
    public final long e;

    public ru(int i, int i2, qq qqVar) {
        this.a = i;
        this.b = i2;
        this.c = qqVar;
        this.d = ((long) i) * 1000000;
        this.e = ((long) i2) * 1000000;
    }

    @Override // defpackage.ou
    public final float b(long j, float f, float f2, float f3) {
        long j2 = j - this.e;
        long j3 = this.d;
        if (0 > j3) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum 0.");
        }
        if (j2 < 0) {
            j2 = 0;
        } else if (j2 > j3) {
            j2 = j3;
        }
        float f4 = this.a == 0 ? 1.0f : j2 / j3;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        float fA = this.c.a(f4 <= 1.0f ? f4 : 1.0f);
        q7 q7Var = xe1.a;
        return (f2 * fA) + ((1 - fA) * f);
    }

    @Override // defpackage.ou
    public final float c(long j, float f, float f2, float f3) {
        long j2;
        long j3 = j - this.e;
        long j4 = this.d;
        if (0 > j4) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j4 + " is less than minimum 0.");
        }
        if (j3 < 0) {
            j2 = 0;
        } else {
            j2 = j3 > j4 ? j4 : j3;
        }
        if (j2 < 0) {
            return 0.0f;
        }
        if (j2 == 0) {
            return f3;
        }
        return (b(j2, f, f2, f3) - b(j2 - 1000000, f, f2, f3)) * 1000.0f;
    }

    @Override // defpackage.ou
    public final long d(float f, float f2, float f3) {
        return ((long) (this.b + this.a)) * 1000000;
    }
}
