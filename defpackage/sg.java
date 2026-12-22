package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sg {
    public static final long b = wi0.e(4278190080L);
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final /* synthetic */ int h = 0;
    public final long a;

    static {
        wi0.e(4282664004L);
        wi0.e(4287137928L);
        wi0.e(4291611852L);
        c = wi0.e(4294967295L);
        d = wi0.e(4294901760L);
        wi0.e(4278255360L);
        e = wi0.e(4278190335L);
        wi0.e(4294967040L);
        wi0.e(4278255615L);
        wi0.e(4294902015L);
        f = wi0.d(0);
        g = wi0.c(0.0f, 0.0f, 0.0f, 0.0f, dh.s);
    }

    public /* synthetic */ sg(long j) {
        this.a = j;
    }

    public static final long a(long j, yg ygVar) {
        ok okVarB;
        yg ygVarF = f(j);
        int i = ygVarF.c;
        int i2 = ygVar.c;
        if ((i | i2) < 0) {
            okVarB = hm.B(ygVarF, ygVar, 0);
        } else {
            ml0 ml0Var = pk.a;
            int i3 = i | (i2 << 6);
            Object objE = ml0Var.e(i3);
            if (objE == null) {
                objE = hm.B(ygVarF, ygVar, 0);
                ml0Var.h(i3, objE);
            }
            okVarB = (ok) objE;
        }
        return okVarB.a(j);
    }

    public static long b(float f2, long j) {
        return wi0.c(h(j), g(j), e(j), f2, f(j));
    }

    public static final boolean c(long j, long j2) {
        return j == j2;
    }

    public static final float d(long j) {
        float fP;
        float f2;
        if ((63 & j) == 0) {
            fP = (float) go0.p((j >>> 56) & 255);
            f2 = 255.0f;
        } else {
            fP = (float) go0.p((j >>> 6) & 1023);
            f2 = 1023.0f;
        }
        return fP / f2;
    }

    public static final float e(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) go0.p((j >>> 32) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 16) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - nu.a;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    public static final yg f(long j) {
        float[] fArr = dh.a;
        return dh.u[(int) (j & 63)];
    }

    public static final float g(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) go0.p((j >>> 40) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 32) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - nu.a;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    public static final float h(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) go0.p((j >>> 48) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 48) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - nu.a;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    public static String i(long j) {
        return "Color(" + h(j) + ", " + g(j) + ", " + e(j) + ", " + d(j) + ", " + f(j).a + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sg) {
            return this.a == ((sg) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return i(this.a);
    }
}
