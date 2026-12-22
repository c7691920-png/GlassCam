package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bm implements qq {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public bm(float f, float f2, float f3) {
        int iN0;
        this.a = f;
        this.b = f2;
        this.c = f3;
        if (Float.isNaN(f) || Float.isNaN(f2) || Float.isNaN(f3) || Float.isNaN(1.0f)) {
            throw new IllegalArgumentException("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f + ", " + f2 + ", " + f3 + ", 1.0.");
        }
        float[] fArr = new float[5];
        float f4 = (f2 - 0.0f) * 3.0f;
        float f5 = (1.0f - f2) * 3.0f;
        double d = f4;
        double d2 = f5;
        double d3 = 0.0f;
        double d4 = d2 * 2.0d;
        double d5 = (d - d4) + d3;
        if (d5 == 0.0d) {
            iN0 = d2 == d3 ? 0 : wi0.n0((float) ((d4 - d3) / (d4 - (d3 * 2.0d))), fArr, 0);
        } else {
            double d6 = -Math.sqrt((d2 * d2) - (d3 * d));
            double d7 = (-d) + d2;
            int iN1 = wi0.n0((float) ((-(d6 + d7)) / d5), fArr, 0);
            iN0 = wi0.n0((float) ((d6 - d7) / d5), fArr, iN1) + iN1;
            if (iN0 > 1) {
                float f6 = fArr[0];
                float f7 = fArr[1];
                if (f6 > f7) {
                    fArr[0] = f7;
                    fArr[1] = f6;
                } else if (f6 == f7) {
                    iN0--;
                }
            }
        }
        float f8 = (f5 - f4) * 2.0f;
        int iN2 = wi0.n0((-f8) / (((0.0f - f5) * 2.0f) - f8), fArr, iN0) + iN0;
        float fMin = Math.min(0.0f, 1.0f);
        float fMax = Math.max(0.0f, 1.0f);
        for (int i = 0; i < iN2; i++) {
            float f9 = fArr[i];
            float f10 = (((((((((f2 - 1.0f) * 3.0f) + 1.0f) - 0.0f) * f9) + (((1.0f - (f2 * 2.0f)) + 0.0f) * 3.0f)) * f9) + f4) * f9) + 0.0f;
            fMin = Math.min(fMin, f10);
            fMax = Math.max(fMax, f10);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L);
        this.d = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
        this.e = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    /* JADX WARN: Code duplicated, block: B:18:0x0075  */
    /* JADX WARN: Code duplicated, block: B:23:0x0082  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x013f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0171  */
    @Override // defpackage.qq
    public final float a(float f) {
        float fG;
        float fCos;
        if (f <= 0.0f || f >= 1.0f) {
            return f;
        }
        float f2 = 0.0f - f;
        float f3 = this.a;
        float f4 = f3 - f;
        float f5 = this.c;
        float f6 = f5 - f;
        double d = f2;
        double d2 = ((d - (((double) f4) * 2.0d)) + ((double) f6)) * 3.0d;
        double d3 = ((double) (f4 - f2)) * 3.0d;
        double d4 = (((double) (f4 - f6)) * 3.0d) + ((double) (-f2)) + ((double) (1.0f - f));
        float f7 = Float.NaN;
        if (Math.abs(d4 - 0.0d) >= 1.0E-7d) {
            double d5 = d2 / d4;
            double d6 = d3 / d4;
            double d7 = ((d6 * 3.0d) - (d5 * d5)) / 9.0d;
            double d8 = (((d / d4) * 27.0d) + ((((2.0d * d5) * d5) * d5) - ((9.0d * d5) * d6))) / 54.0d;
            double d9 = d7 * d7 * d7;
            double d10 = (d8 * d8) + d9;
            double d11 = d5 / 3.0d;
            if (d10 < 0.0d) {
                double dSqrt = Math.sqrt(-d9);
                double d12 = (-d8) / dSqrt;
                if (d12 < -1.0d) {
                    d12 = -1.0d;
                }
                if (d12 > 1.0d) {
                    d12 = 1.0d;
                }
                double dAcos = Math.acos(d12);
                double dG = hm.G((float) dSqrt) * 2.0f;
                fCos = (float) ((Math.cos(dAcos / 3.0d) * dG) - d11);
                if (fCos < 0.0f) {
                    if (fCos >= -8.34465E-7f) {
                        fCos = 0.0f;
                    } else {
                        fCos = Float.NaN;
                    }
                } else if (fCos > 1.0f) {
                    if (fCos <= 1.0000008f) {
                        fCos = 1.0f;
                    } else {
                        fCos = Float.NaN;
                    }
                }
                if (Float.isNaN(fCos)) {
                    fCos = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * dG) - d11);
                    if (fCos < 0.0f) {
                        if (fCos >= -8.34465E-7f) {
                            fCos = 0.0f;
                        } else {
                            fCos = Float.NaN;
                        }
                    } else if (fCos > 1.0f) {
                        if (fCos <= 1.0000008f) {
                            fCos = 1.0f;
                        } else {
                            fCos = Float.NaN;
                        }
                    }
                    if (Float.isNaN(fCos)) {
                        fG = (float) ((Math.cos((dAcos + 12.566370614359172d) / 3.0d) * dG) - d11);
                        if (fG < 0.0f) {
                            if (fG >= -8.34465E-7f) {
                                fG = 0.0f;
                            }
                            f7 = fG;
                        } else {
                            if (fG > 1.0f) {
                                if (fG <= 1.0000008f) {
                                    fG = 1.0f;
                                }
                            }
                            f7 = fG;
                        }
                        fG = Float.NaN;
                        f7 = fG;
                    }
                }
                f7 = fCos;
            } else if (d10 == 0.0d) {
                float f8 = -hm.G((float) d8);
                float f9 = (float) d11;
                float f10 = (f8 * 2.0f) - f9;
                if (f10 < 0.0f) {
                    if (f10 >= -8.34465E-7f) {
                        f10 = 0.0f;
                    } else {
                        f10 = Float.NaN;
                    }
                } else if (f10 > 1.0f) {
                    if (f10 <= 1.0000008f) {
                        f10 = 1.0f;
                    } else {
                        f10 = Float.NaN;
                    }
                }
                if (Float.isNaN(f10)) {
                    fG = (-f8) - f9;
                    if (fG < 0.0f) {
                        if (fG >= -8.34465E-7f) {
                            fG = 0.0f;
                        }
                        f7 = fG;
                    } else {
                        if (fG > 1.0f) {
                            if (fG <= 1.0000008f) {
                                fG = 1.0f;
                            }
                        }
                        f7 = fG;
                    }
                    fG = Float.NaN;
                    f7 = fG;
                } else {
                    f7 = f10;
                }
            } else {
                double dSqrt2 = Math.sqrt(d10);
                fG = (float) (((double) (hm.G((float) ((-d8) + dSqrt2)) - hm.G((float) (d8 + dSqrt2)))) - d11);
                if (fG < 0.0f) {
                    if (fG >= -8.34465E-7f) {
                        fG = 0.0f;
                    } else {
                        fG = Float.NaN;
                    }
                } else if (fG > 1.0f) {
                    if (fG <= 1.0000008f) {
                        fG = 1.0f;
                    } else {
                        fG = Float.NaN;
                    }
                }
                f7 = fG;
            }
        } else if (Math.abs(d2 - 0.0d) >= 1.0E-7d) {
            double dSqrt3 = Math.sqrt((d3 * d3) - ((4.0d * d2) * d));
            double d13 = d2 * 2.0d;
            fCos = (float) ((dSqrt3 - d3) / d13);
            if (fCos < 0.0f) {
                if (fCos >= -8.34465E-7f) {
                    fCos = 0.0f;
                } else {
                    fCos = Float.NaN;
                }
            } else if (fCos > 1.0f) {
                if (fCos <= 1.0000008f) {
                    fCos = 1.0f;
                } else {
                    fCos = Float.NaN;
                }
            }
            if (Float.isNaN(fCos)) {
                fG = (float) (((-d3) - dSqrt3) / d13);
                if (fG < 0.0f) {
                    if (fG >= -8.34465E-7f) {
                        fG = 0.0f;
                    }
                    f7 = fG;
                } else {
                    if (fG > 1.0f) {
                        if (fG <= 1.0000008f) {
                            fG = 1.0f;
                        }
                    }
                    f7 = fG;
                }
                fG = Float.NaN;
                f7 = fG;
            } else {
                f7 = fCos;
            }
        } else if (Math.abs(d3 - 0.0d) >= 1.0E-7d) {
            fG = (float) ((-d) / d3);
            if (fG < 0.0f) {
                if (fG >= -8.34465E-7f) {
                    fG = 0.0f;
                }
                f7 = fG;
            } else {
                if (fG > 1.0f) {
                    if (fG <= 1.0000008f) {
                        fG = 1.0f;
                    }
                }
                f7 = fG;
            }
            fG = Float.NaN;
            f7 = fG;
        }
        boolean zIsNaN = Float.isNaN(f7);
        float f11 = this.b;
        if (!zIsNaN) {
            float f12 = ((((((f11 - 1.0f) + 0.33333334f) * f7) + (1.0f - (2.0f * f11))) * f7) + f11) * 3.0f * f7;
            float f13 = this.d;
            if (f12 < f13) {
                f12 = f13;
            }
            float f14 = this.e;
            return f12 > f14 ? f14 : f12;
        }
        throw new IllegalArgumentException("The cubic curve with parameters (" + f3 + ", " + f11 + ", " + f5 + ", 1.0) has no solution at " + f);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bm) {
            bm bmVar = (bm) obj;
            if (this.a == bmVar.a && this.b == bmVar.b && this.c == bmVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + z1.g(this.c, z1.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "CubicBezierEasing(a=" + this.a + ", b=" + this.b + ", c=" + this.c + ", d=1.0)";
    }
}
