package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class lx0 extends yg {
    public static final ot r = new ot(3);
    public final yg1 d;
    public final float e;
    public final float f;
    public final qc1 g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final ap k;
    public final kx0 l;
    public final hx0 m;
    public final ap n;
    public final kx0 o;
    public final hx0 p;
    public final boolean q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:40:0x022c  */
    /* JADX WARN: Code duplicated, block: B:65:0x027e  */
    /* JADX WARN: Code duplicated, block: B:77:0x02b0 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public lx0(String str, float[] fArr, yg1 yg1Var, float[] fArr2, ap apVar, ap apVar2, float f, float f2, qc1 qc1Var, int i) {
        int i2;
        boolean z;
        lx0 lx0Var;
        double d;
        super(i, vg.a, str);
        int i3 = 0;
        int i4 = 1;
        this.d = yg1Var;
        this.e = f;
        this.f = f2;
        this.g = qc1Var;
        this.k = apVar;
        this.l = new kx0(this, i4);
        this.m = new hx0(this, i3);
        this.n = apVar2;
        this.o = new kx0(this, i3);
        this.p = new hx0(this, i4);
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f >= f2) {
            throw new IllegalArgumentException("Invalid range: min=" + f + ", max=" + f2 + "; min must be strictly < max");
        }
        float[] fArr3 = new float[6];
        if (fArr.length == 9) {
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = f3 + f4 + fArr[2];
            fArr3[0] = f3 / f5;
            fArr3[1] = f4 / f5;
            float f6 = fArr[3];
            float f7 = fArr[4];
            float f8 = f6 + f7 + fArr[5];
            fArr3[2] = f6 / f8;
            fArr3[3] = f7 / f8;
            float f9 = fArr[6];
            float f10 = fArr[7];
            float f11 = f9 + f10 + fArr[8];
            fArr3[4] = f9 / f11;
            fArr3[5] = f10 / f11;
        } else {
            System.arraycopy(fArr, 0, fArr3, 0, 6);
        }
        this.h = fArr3;
        if (fArr2 == null) {
            float f12 = fArr3[0];
            float f13 = fArr3[1];
            float f14 = fArr3[2];
            float f15 = fArr3[3];
            float f16 = fArr3[4];
            float f17 = fArr3[5];
            float f18 = 1;
            float f19 = (f18 - f12) / f13;
            float f20 = (f18 - f14) / f15;
            float f21 = (f18 - f16) / f17;
            float f22 = yg1Var.a;
            float f23 = yg1Var.b;
            float f24 = (f18 - f22) / f23;
            float f25 = f12 / f13;
            float f26 = (f14 / f15) - f25;
            float f27 = (f22 / f23) - f25;
            float f28 = f20 - f19;
            float f29 = (f16 / f17) - f25;
            float f30 = (((f24 - f19) * f26) - (f27 * f28)) / (((f21 - f19) * f26) - (f28 * f29));
            float f31 = (f27 - (f29 * f30)) / f26;
            float f32 = (1.0f - f31) - f30;
            float f33 = f32 / f13;
            float f34 = f31 / f15;
            float f35 = f30 / f17;
            this.i = new float[]{f33 * f12, f32, ((1.0f - f12) - f13) * f33, f34 * f14, f31, ((1.0f - f14) - f15) * f34, f35 * f16, f30, ((1.0f - f16) - f17) * f35};
        } else {
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.i = fArr2;
        }
        this.j = hm.R(this.i);
        float fD = en0.d(fArr3);
        float[] fArr4 = dh.a;
        if (fD / en0.d(dh.b) > 0.9f) {
            float[] fArr5 = dh.a;
            float f36 = fArr3[0];
            float f37 = fArr5[0];
            float f38 = fArr3[1];
            float f39 = fArr5[1];
            float f40 = fArr3[2] - fArr5[2];
            float f41 = fArr3[3] - fArr5[3];
            float f42 = fArr3[4];
            float f43 = fArr5[4];
            float f44 = fArr3[5];
            float f45 = fArr5[5];
            float[] fArr6 = {f36 - f37, f38 - f39, f40, f41, f42 - f43, f44 - f45};
            if (en0.h(fArr6[0], fArr6[1], f37 - f43, f39 - f45) < 0.0f) {
                i2 = 0;
            } else if (en0.h(fArr5[0] - fArr5[2], fArr5[1] - fArr5[3], fArr6[0], fArr6[1]) >= 0.0f && en0.h(fArr6[2], fArr6[3], fArr5[2] - fArr5[0], fArr5[3] - fArr5[1]) >= 0.0f && en0.h(fArr5[2] - fArr5[4], fArr5[3] - fArr5[5], fArr6[2], fArr6[3]) >= 0.0f && en0.h(fArr6[4], fArr6[5], fArr5[4] - fArr5[2], fArr5[5] - fArr5[3]) >= 0.0f) {
                i2 = 0;
                if (en0.h(fArr5[4] - fArr5[0], fArr5[5] - fArr5[1], fArr6[4], fArr6[5]) < 0.0f) {
                }
            } else {
                i2 = 0;
            }
            int i5 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        } else {
            i2 = 0;
            int i6 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        }
        if (i != 0) {
            float[] fArr7 = dh.a;
            if (fArr3 != fArr7) {
                int i7 = i2;
                while (true) {
                    if (i7 < 6) {
                        if (Float.compare(fArr3[i7], fArr7[i7]) == 0 || Math.abs(fArr3[i7] - fArr7[i7]) <= 0.001f) {
                            i7++;
                        }
                    } else {
                        if (hm.u(yg1Var, hm.l)) {
                            break;
                        }
                        float[] fArr8 = dh.a;
                        lx0Var = dh.c;
                        d = 0.0d;
                        while (true) {
                            if (d <= 1.0d) {
                                z = 1;
                                break;
                            } else if (Math.abs(apVar.b(d) - lx0Var.k.b(d)) <= 0.001d) {
                            }
                            d += 0.00392156862745098d;
                        }
                    }
                    z = i2;
                    break;
                }
            }
            if (hm.u(yg1Var, hm.l) || f != 0.0f || f2 != 1.0f) {
                z = i2;
                break;
            }
            float[] fArr9 = dh.a;
            lx0Var = dh.c;
            d = 0.0d;
            while (true) {
                if (d <= 1.0d) {
                    z = 1;
                    break;
                } else {
                    if (Math.abs(apVar.b(d) - lx0Var.k.b(d)) <= 0.001d || Math.abs(apVar2.b(d) - lx0Var.n.b(d)) > 0.001d) {
                        z = i2;
                        break;
                    }
                    d += 0.00392156862745098d;
                }
            }
        } else {
            z = 1;
        }
        this.q = z;
    }

    @Override // defpackage.yg
    public final float a(int i) {
        return this.f;
    }

    @Override // defpackage.yg
    public final float b(int i) {
        return this.e;
    }

    @Override // defpackage.yg
    public final boolean c() {
        return this.q;
    }

    @Override // defpackage.yg
    public final long d(float f, float f2, float f3) {
        double d = f;
        hx0 hx0Var = this.p;
        float fB = (float) hx0Var.b(d);
        float fB2 = (float) hx0Var.b(f2);
        float fB3 = (float) hx0Var.b(f3);
        float[] fArr = this.i;
        float f4 = (fArr[6] * fB3) + (fArr[3] * fB2) + (fArr[0] * fB);
        return (((long) Float.floatToRawIntBits((fArr[7] * fB3) + (fArr[4] * fB2) + (fArr[1] * fB))) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32);
    }

    @Override // defpackage.yg
    public final float e(float f, float f2, float f3) {
        double d = f;
        hx0 hx0Var = this.p;
        float fB = (float) hx0Var.b(d);
        float fB2 = (float) hx0Var.b(f2);
        float fB3 = (float) hx0Var.b(f3);
        float[] fArr = this.i;
        return (fArr[8] * fB3) + (fArr[5] * fB2) + (fArr[2] * fB);
    }

    @Override // defpackage.yg
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lx0.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        lx0 lx0Var = (lx0) obj;
        if (Float.compare(lx0Var.e, this.e) != 0 || Float.compare(lx0Var.f, this.f) != 0 || !g60.p(this.d, lx0Var.d) || !Arrays.equals(this.h, lx0Var.h)) {
            return false;
        }
        qc1 qc1Var = lx0Var.g;
        qc1 qc1Var2 = this.g;
        if (qc1Var2 != null) {
            return g60.p(qc1Var2, qc1Var);
        }
        if (qc1Var == null) {
            return true;
        }
        if (g60.p(this.k, lx0Var.k)) {
            return g60.p(this.n, lx0Var.n);
        }
        return false;
    }

    @Override // defpackage.yg
    public final long f(float f, float f2, float f3, float f4, yg ygVar) {
        float[] fArr = this.j;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        hx0 hx0Var = this.m;
        return wi0.c((float) hx0Var.b(f5), (float) hx0Var.b(f6), (float) hx0Var.b(f7), f4, ygVar);
    }

    @Override // defpackage.yg
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.h) + ((this.d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.e;
        int iFloatToIntBits = (iHashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        qc1 qc1Var = this.g;
        int iHashCode2 = iFloatToIntBits2 + (qc1Var != null ? qc1Var.hashCode() : 0);
        if (qc1Var == null) {
            return this.n.hashCode() + ((this.k.hashCode() + (iHashCode2 * 31)) * 31);
        }
        return iHashCode2;
    }

    public lx0(String str, float[] fArr, yg1 yg1Var, final qc1 qc1Var, int i) {
        ap apVar;
        ap apVar2;
        double d = qc1Var.f;
        double d2 = qc1Var.g;
        if (d == 0.0d && d2 == 0.0d) {
            final int i2 = 0;
            apVar = new ap() { // from class: jx0
                @Override // defpackage.ap
                public final double b(double d3) {
                    switch (i2) {
                        case 0:
                            qc1 qc1Var2 = qc1Var;
                            double d4 = qc1Var2.e;
                            double d5 = qc1Var2.d;
                            return d3 >= d4 * d5 ? (Math.pow(d3, 1.0d / qc1Var2.a) - qc1Var2.c) / qc1Var2.b : d3 / d5;
                        case 1:
                            qc1 qc1Var3 = qc1Var;
                            double d6 = qc1Var3.b;
                            double d7 = qc1Var3.e;
                            double d8 = qc1Var3.d;
                            return d3 >= d7 * d8 ? (Math.pow(d3 - qc1Var3.f, 1.0d / qc1Var3.a) - qc1Var3.c) / d6 : (d3 - qc1Var3.g) / d8;
                        case 2:
                            qc1 qc1Var4 = qc1Var;
                            return d3 >= qc1Var4.e ? Math.pow((qc1Var4.b * d3) + qc1Var4.c, qc1Var4.a) : d3 * qc1Var4.d;
                        default:
                            qc1 qc1Var5 = qc1Var;
                            double d9 = qc1Var5.b;
                            if (d3 >= qc1Var5.e) {
                                return Math.pow((d9 * d3) + qc1Var5.c, qc1Var5.a) + qc1Var5.f;
                            }
                            return qc1Var5.g + (qc1Var5.d * d3);
                    }
                }
            };
        } else {
            final int i3 = 1;
            apVar = new ap() { // from class: jx0
                @Override // defpackage.ap
                public final double b(double d3) {
                    switch (i3) {
                        case 0:
                            qc1 qc1Var2 = qc1Var;
                            double d4 = qc1Var2.e;
                            double d5 = qc1Var2.d;
                            return d3 >= d4 * d5 ? (Math.pow(d3, 1.0d / qc1Var2.a) - qc1Var2.c) / qc1Var2.b : d3 / d5;
                        case 1:
                            qc1 qc1Var3 = qc1Var;
                            double d6 = qc1Var3.b;
                            double d7 = qc1Var3.e;
                            double d8 = qc1Var3.d;
                            return d3 >= d7 * d8 ? (Math.pow(d3 - qc1Var3.f, 1.0d / qc1Var3.a) - qc1Var3.c) / d6 : (d3 - qc1Var3.g) / d8;
                        case 2:
                            qc1 qc1Var4 = qc1Var;
                            return d3 >= qc1Var4.e ? Math.pow((qc1Var4.b * d3) + qc1Var4.c, qc1Var4.a) : d3 * qc1Var4.d;
                        default:
                            qc1 qc1Var5 = qc1Var;
                            double d9 = qc1Var5.b;
                            if (d3 >= qc1Var5.e) {
                                return Math.pow((d9 * d3) + qc1Var5.c, qc1Var5.a) + qc1Var5.f;
                            }
                            return qc1Var5.g + (qc1Var5.d * d3);
                    }
                }
            };
        }
        ap apVar3 = apVar;
        if (d == 0.0d && d2 == 0.0d) {
            final int i4 = 2;
            apVar2 = new ap() { // from class: jx0
                @Override // defpackage.ap
                public final double b(double d3) {
                    switch (i4) {
                        case 0:
                            qc1 qc1Var2 = qc1Var;
                            double d4 = qc1Var2.e;
                            double d5 = qc1Var2.d;
                            return d3 >= d4 * d5 ? (Math.pow(d3, 1.0d / qc1Var2.a) - qc1Var2.c) / qc1Var2.b : d3 / d5;
                        case 1:
                            qc1 qc1Var3 = qc1Var;
                            double d6 = qc1Var3.b;
                            double d7 = qc1Var3.e;
                            double d8 = qc1Var3.d;
                            return d3 >= d7 * d8 ? (Math.pow(d3 - qc1Var3.f, 1.0d / qc1Var3.a) - qc1Var3.c) / d6 : (d3 - qc1Var3.g) / d8;
                        case 2:
                            qc1 qc1Var4 = qc1Var;
                            return d3 >= qc1Var4.e ? Math.pow((qc1Var4.b * d3) + qc1Var4.c, qc1Var4.a) : d3 * qc1Var4.d;
                        default:
                            qc1 qc1Var5 = qc1Var;
                            double d9 = qc1Var5.b;
                            if (d3 >= qc1Var5.e) {
                                return Math.pow((d9 * d3) + qc1Var5.c, qc1Var5.a) + qc1Var5.f;
                            }
                            return qc1Var5.g + (qc1Var5.d * d3);
                    }
                }
            };
        } else {
            final int i5 = 3;
            apVar2 = new ap() { // from class: jx0
                @Override // defpackage.ap
                public final double b(double d3) {
                    switch (i5) {
                        case 0:
                            qc1 qc1Var2 = qc1Var;
                            double d4 = qc1Var2.e;
                            double d5 = qc1Var2.d;
                            return d3 >= d4 * d5 ? (Math.pow(d3, 1.0d / qc1Var2.a) - qc1Var2.c) / qc1Var2.b : d3 / d5;
                        case 1:
                            qc1 qc1Var3 = qc1Var;
                            double d6 = qc1Var3.b;
                            double d7 = qc1Var3.e;
                            double d8 = qc1Var3.d;
                            return d3 >= d7 * d8 ? (Math.pow(d3 - qc1Var3.f, 1.0d / qc1Var3.a) - qc1Var3.c) / d6 : (d3 - qc1Var3.g) / d8;
                        case 2:
                            qc1 qc1Var4 = qc1Var;
                            return d3 >= qc1Var4.e ? Math.pow((qc1Var4.b * d3) + qc1Var4.c, qc1Var4.a) : d3 * qc1Var4.d;
                        default:
                            qc1 qc1Var5 = qc1Var;
                            double d9 = qc1Var5.b;
                            if (d3 >= qc1Var5.e) {
                                return Math.pow((d9 * d3) + qc1Var5.c, qc1Var5.a) + qc1Var5.f;
                            }
                            return qc1Var5.g + (qc1Var5.d * d3);
                    }
                }
            };
        }
        this(str, fArr, yg1Var, null, apVar3, apVar2, 0.0f, 1.0f, qc1Var, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public lx0(String str, float[] fArr, yg1 yg1Var, final double d, float f, float f2, int i) {
        ap apVar;
        ap apVar2 = r;
        if (d == 1.0d) {
            apVar = apVar2;
        } else {
            final int i2 = 0;
            apVar = new ap() { // from class: ix0
                @Override // defpackage.ap
                public final double b(double d2) {
                    switch (i2) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        if (d != 1.0d) {
            final int i3 = 1;
            apVar2 = new ap() { // from class: ix0
                @Override // defpackage.ap
                public final double b(double d2) {
                    switch (i3) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        this(str, fArr, yg1Var, null, apVar, apVar2, f, f2, new qc1(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
    }
}
