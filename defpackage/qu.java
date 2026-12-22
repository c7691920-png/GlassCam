package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qu implements ou {
    public final float a;
    public final b71 b;

    public qu(float f, float f2, float f3) {
        this.a = f3;
        b71 b71Var = new b71();
        b71Var.a = 1.0f;
        double dSqrt = Math.sqrt(50.0d);
        b71Var.b = dSqrt;
        b71Var.g = 1.0f;
        if (f < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        b71Var.g = f;
        b71Var.c = false;
        if (((float) (dSqrt * dSqrt)) <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        b71Var.b = Math.sqrt(f2);
        b71Var.c = false;
        this.b = b71Var;
    }

    @Override // defpackage.ou
    public final float b(long j, float f, float f2, float f3) {
        b71 b71Var = this.b;
        b71Var.a = f2;
        return Float.intBitsToFloat((int) (b71Var.a(f, f3, j / 1000000) >> 32));
    }

    @Override // defpackage.ou
    public final float c(long j, float f, float f2, float f3) {
        b71 b71Var = this.b;
        b71Var.a = f2;
        return Float.intBitsToFloat((int) (b71Var.a(f, f3, j / 1000000) & 4294967295L));
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0144  */
    @Override // defpackage.ou
    public final long d(float f, float f2, float f3) {
        double d;
        double dLog;
        long j;
        double d2;
        long j2;
        b71 b71Var = this.b;
        double d3 = b71Var.b;
        float f4 = (float) (d3 * d3);
        float f5 = b71Var.g;
        float f6 = this.a;
        float f7 = (f - f2) / f6;
        float f8 = f3 / f6;
        if (f5 == 0.0f) {
            j2 = 9223372036854L;
        } else {
            double d4 = f4;
            double d5 = f5;
            double d6 = f8;
            double d7 = f7;
            double d8 = 1.0f;
            double dSqrt = d5 * 2.0d * Math.sqrt(d4);
            double d9 = (dSqrt * dSqrt) - (d4 * 4.0d);
            double d10 = -dSqrt;
            fi fiVar = d9 < 0.0d ? new fi(0.0d, Math.sqrt(Math.abs(d9))) : new fi(Math.sqrt(d9), 0.0d);
            fiVar.a = (fiVar.a + d10) * 0.5d;
            fiVar.b *= 0.5d;
            fi fiVar2 = d9 < 0.0d ? new fi(0.0d, Math.sqrt(Math.abs(d9))) : new fi(Math.sqrt(d9), 0.0d);
            double d11 = -1;
            double d12 = fiVar2.a * d11;
            double d13 = fiVar2.b * d11;
            fiVar2.a = (d12 + d10) * 0.5d;
            fiVar2.b = d13 * 0.5d;
            if (d7 == 0.0d && d6 == 0.0d) {
                j = 0;
            } else {
                if (d7 < 0.0d) {
                    d6 = -d6;
                }
                double dAbs = Math.abs(d7);
                if (d5 > 1.0d) {
                    double d14 = fiVar.a;
                    double d15 = fiVar2.a;
                    double d16 = (d14 * dAbs) - d6;
                    double d17 = d14 - d15;
                    double d18 = d16 / d17;
                    double d19 = dAbs - d18;
                    double dLog2 = Math.log(Math.abs(d8 / d19)) / d14;
                    double dLog3 = Math.log(Math.abs(d8 / d18)) / d15;
                    if (Double.isInfinite(dLog2) || Double.isNaN(dLog2)) {
                        dLog2 = dLog3;
                    } else if (!Double.isInfinite(dLog3) && !Double.isNaN(dLog3)) {
                        dLog2 = Math.max(dLog2, dLog3);
                    }
                    double d20 = d19 * d14;
                    double d21 = dLog2;
                    double dLog4 = Math.log(d20 / ((-d18) * d15)) / (d15 - d14);
                    if (Double.isNaN(dLog4) || dLog4 <= 0.0d) {
                        d2 = -d8;
                        dLog = d21;
                    } else if (dLog4 <= 0.0d) {
                        d2 = d8;
                        dLog = Math.log((-((d18 * d15) * d15)) / (d20 * d14)) / d17;
                    } else if ((-((Math.exp(dLog4 * d15) * d18) + (Math.exp(d14 * dLog4) * d19))) < d8) {
                        dLog = (d18 <= 0.0d || d19 >= 0.0d) ? d21 : 0.0d;
                        d2 = -d8;
                    } else {
                        d2 = d8;
                        dLog = Math.log((-((d18 * d15) * d15)) / (d20 * d14)) / d17;
                    }
                    double d22 = d18 * d15;
                    if (Math.abs((Math.exp(d15 * dLog) * d22) + (Math.exp(d14 * dLog) * d20)) >= 1.0E-4d) {
                        int i = 0;
                        double dAbs2 = Double.MAX_VALUE;
                        for (double d23 = 0.001d; dAbs2 > d23 && i < 100; d23 = 0.001d) {
                            i++;
                            double d24 = d14 * dLog;
                            double d25 = d15 * dLog;
                            double dExp = dLog - ((((Math.exp(d25) * d18) + (Math.exp(d24) * d19)) + d2) / ((Math.exp(d25) * d22) + (Math.exp(d24) * d20)));
                            dAbs2 = Math.abs(dLog - dExp);
                            dLog = dExp;
                        }
                    }
                } else {
                    fi fiVar3 = fiVar;
                    double d26 = d8;
                    if (d5 < 1.0d) {
                        double d27 = fiVar3.a;
                        double d28 = (d6 - (d27 * dAbs)) / fiVar3.b;
                        dLog = Math.log(d26 / Math.sqrt((d28 * d28) + (dAbs * dAbs))) / d27;
                    } else {
                        double d29 = fiVar3.a;
                        double d30 = d29 * dAbs;
                        double d31 = d6 - d30;
                        double dLog5 = Math.log(Math.abs(d26 / dAbs)) / d29;
                        double dLog6 = Math.log(Math.abs(d26 / d31));
                        double dLog7 = dLog6;
                        for (int i2 = 0; i2 < 6; i2++) {
                            dLog7 = dLog6 - Math.log(Math.abs(dLog7 / d29));
                        }
                        double d32 = dLog7 / d29;
                        if (Double.isInfinite(dLog5) || Double.isNaN(dLog5)) {
                            dLog5 = d32;
                        } else if (!Double.isInfinite(d32) && !Double.isNaN(d32)) {
                            dLog5 = Math.max(dLog5, d32);
                        }
                        double d33 = (-(d30 + d31)) / (d29 * d31);
                        double d34 = d29 * d33;
                        double d35 = dLog5;
                        double dExp2 = (Math.exp(d34) * d31 * d33) + (Math.exp(d34) * dAbs);
                        if (Double.isNaN(d33) || d33 <= 0.0d) {
                            d26 = -d26;
                            d = d35;
                        } else if (d33 <= 0.0d || (-dExp2) >= d26) {
                            d = (-(2.0d / d29)) - (dAbs / d31);
                        } else {
                            d26 = -d26;
                            d = (d31 >= 0.0d || dAbs <= 0.0d) ? d35 : 0.0d;
                        }
                        dLog = d;
                        int i3 = 0;
                        double dAbs3 = Double.MAX_VALUE;
                        while (dAbs3 > 0.001d && i3 < 100) {
                            i3++;
                            double d36 = d29 * dLog;
                            double dExp3 = dLog - (((Math.exp(d36) * ((d31 * dLog) + dAbs)) + d26) / (Math.exp(d36) * (((d36 + ((double) 1)) * d31) + d30)));
                            dAbs3 = Math.abs(dLog - dExp3);
                            dLog = dExp3;
                        }
                    }
                }
                j = (long) (1000.0d * dLog);
            }
            j2 = j;
        }
        return j2 * 1000000;
    }

    @Override // defpackage.ou
    public final float e(float f, float f2, float f3) {
        return 0.0f;
    }
}
