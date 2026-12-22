package defpackage;

import com.ellioxf.smoothcam.NativeEngine;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class sg1 {
    public byte[] e;
    public byte[] f;
    public byte[] g;
    public byte[] h;
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public boolean i = false;
    public long j = 0;
    public float k = -1.0f;
    public boolean l = false;
    public final float[] m = new float[16];
    public final float[] n = new float[16];
    public final float[] o = new float[16];
    public final float[] p = new float[16];
    public final float[] q = new float[16];
    public final float[] r = new float[16];
    public final int[] s = new int[25];
    public final float[] t = new float[6];

    public final float a(int i, float[] fArr) {
        float[] fArr2 = this.r;
        System.arraycopy(fArr, 0, fArr2, 0, i);
        for (int i2 = 1; i2 < i; i2++) {
            float f = fArr2[i2];
            int i3 = i2 - 1;
            while (i3 >= 0) {
                float f2 = fArr2[i3];
                if (f2 <= f) {
                    break;
                }
                fArr2[i3 + 1] = f2;
                i3--;
            }
            fArr2[i3 + 1] = f;
        }
        if ((i & 1) == 1) {
            return fArr2[i >> 1];
        }
        int i4 = i >> 1;
        return (fArr2[i4 - 1] + fArr2[i4]) * 0.5f;
    }

    /* JADX WARN: Code duplicated, block: B:170:0x0457  */
    /* JADX WARN: Code duplicated, block: B:171:0x045b  */
    /* JADX WARN: Code duplicated, block: B:187:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:194:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:89:0x022f  */
    public final void b(ByteBuffer byteBuffer, int i, int i2, long j, float f, float f2, float f3, boolean z, rg1 rg1Var) {
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        int i5;
        float[] fArr4;
        float[] fArr5;
        float[] fArr6;
        byte[] bArr;
        byte[] bArr2;
        int[] iArr;
        byte[] bArr3;
        byte[] bArr4;
        float fMax;
        float fMax2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        byte[] bArr5;
        byte[] bArr6;
        int i12;
        int i13;
        byte[] bArr7;
        int i14;
        byte[] bArr8;
        boolean z4;
        rg1Var.a = 0.0f;
        rg1Var.b = 0.0f;
        rg1Var.c = 0.0f;
        rg1Var.d = 0.0f;
        rg1Var.e = false;
        if (byteBuffer == null || i < 28 || i2 < 28) {
            return;
        }
        int i15 = i * i2;
        if (byteBuffer.capacity() < i15 * 4) {
            return;
        }
        if (this.a != i || this.b != i2 || this.f == null) {
            this.a = i;
            this.b = i2;
            this.c = Math.max(8, i >> 1);
            int iMax = Math.max(8, i2 >> 1);
            this.d = iMax;
            this.e = new byte[i15];
            this.f = new byte[i15];
            int i16 = this.c * iMax;
            this.g = new byte[i16];
            this.h = new byte[i16];
            this.i = false;
            this.j = 0L;
        }
        byte[] bArr9 = this.e;
        this.e = this.f;
        this.f = bArr9;
        byte[] bArr10 = this.g;
        this.g = this.h;
        this.h = bArr10;
        if (NativeEngine.AVAILABLE && byteBuffer.isDirect()) {
            long j2 = this.j;
            long j3 = j2 > 0 ? j - j2 : 0L;
            if (this.i) {
                float f4 = this.k;
                if ((f4 <= 0.0f || Math.abs(f3 - f4) / Math.max(0.1f, this.k) <= 0.025f) && z == this.l && (this.j <= 0 || (j3 > 0 && j3 <= 130000000))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
            } else {
                z4 = true;
            }
            float[] fArr7 = this.t;
            NativeEngine.trackVisualFlow(byteBuffer, i, i2, this.e, this.f, this.g, this.h, !z4, f, f2, z, fArr7);
            this.i = true;
            this.j = j;
            this.k = f3;
            this.l = z;
            if (z4) {
                return;
            }
            rg1Var.a = fArr7[0];
            rg1Var.b = fArr7[1];
            rg1Var.c = fArr7[2];
            rg1Var.d = fArr7[3];
            Math.round(fArr7[4]);
            rg1Var.e = fArr7[5] > 0.5f;
            return;
        }
        byte[] bArr11 = this.f;
        if (byteBuffer.hasArray()) {
            byte[] bArrArray = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset();
            int i17 = 0;
            while (i17 < i15) {
                bArr11[i17] = (byte) ((((bArrArray[iArrayOffset + 2] & 255) * 29) + (((bArrArray[iArrayOffset + 1] & 255) * 150) + ((bArrArray[iArrayOffset] & 255) * 77))) >> 8);
                i17++;
                iArrayOffset += 4;
            }
            i3 = 0;
        } else {
            byteBuffer.position(0);
            for (int i18 = 0; i18 < i15; i18++) {
                int i19 = byteBuffer.get() & 255;
                int i20 = byteBuffer.get() & 255;
                int i21 = byteBuffer.get() & 255;
                byteBuffer.get();
                bArr11[i18] = (byte) (((i21 * 29) + ((i20 * 150) + (i19 * 77))) >> 8);
            }
            i3 = 0;
            byteBuffer.position(0);
        }
        byte[] bArr12 = this.h;
        int i22 = i3;
        while (i22 < this.d) {
            int i23 = (i22 << 1) * i;
            int i24 = i23 + i;
            int i25 = this.c * i22;
            while (i3 < this.c) {
                int i26 = i3 << 1;
                int i27 = i23 + i26;
                int i28 = i26 + i24;
                bArr12[i25 + i3] = (byte) (((((bArr11[i27] & 255) + (bArr11[i27 + 1] & 255)) + (bArr11[i28] & 255)) + (bArr11[i28 + 1] & 255)) >> 2);
                i3++;
                i23 = i23;
            }
            i22++;
            i3 = 0;
        }
        long j4 = this.j;
        long j5 = j4 > 0 ? j - j4 : 0L;
        if (this.i) {
            float f5 = this.k;
            if ((f5 <= 0.0f || Math.abs(f3 - f5) / Math.max(0.1f, this.k) <= 0.025f) && z == this.l && (this.j <= 0 || (j5 > 0 && j5 <= 130000000))) {
                z2 = true;
                z3 = false;
            } else {
                z2 = true;
                z3 = true;
            }
        } else {
            z2 = true;
            z3 = true;
        }
        this.i = z2;
        this.j = j;
        this.k = f3;
        this.l = z;
        if (z3) {
            return;
        }
        int iMax2 = Math.max(14, i / 7);
        int iMax3 = Math.max(14, i2 / 7);
        int i29 = i - (iMax2 * 2);
        if (i29 < 8 || (i4 = i2 - (iMax3 * 2)) < 8) {
            return;
        }
        float f6 = i29 / 3.0f;
        float f7 = i4 / 3.0f;
        byte[] bArr13 = this.e;
        byte[] bArr14 = this.g;
        int i30 = 0;
        int i31 = 0;
        while (true) {
            fArr = this.q;
            fArr2 = this.n;
            fArr3 = this.m;
            i5 = i31;
            fArr4 = this.p;
            fArr5 = this.o;
            if (i30 >= 4) {
                break;
            }
            int iRound = Math.round(i30 * f7) + iMax3;
            int i32 = iMax3;
            float f8 = f7;
            int i33 = 0;
            int i34 = 4;
            while (i33 < i34) {
                int iRound2 = Math.round(i33 * f6) + iMax2;
                int i35 = iMax2;
                float f9 = f6;
                int i36 = i30;
                int i37 = -4;
                int iAbs = 0;
                while (true) {
                    if (i37 > 4) {
                        break;
                    }
                    int i38 = (iRound + i37) * i;
                    int i39 = i33;
                    int i40 = -4;
                    for (int i41 = 4; i40 <= i41; i41 = 4) {
                        int i42 = i38 + iRound2 + i40;
                        float[] fArr8 = fArr5;
                        int i43 = bArr13[i42] & 255;
                        iAbs += Math.abs((bArr13[i42 + i] & 255) - i43) + Math.abs((bArr13[i42 + 1] & 255) - i43);
                        i40 += 2;
                        fArr5 = fArr8;
                        fArr2 = fArr2;
                    }
                    i37 += 2;
                    i33 = i39;
                }
                int i44 = i33;
                float[] fArr9 = fArr2;
                float[] fArr10 = fArr5;
                if (iAbs < 130) {
                    bArr3 = bArr12;
                    bArr = bArr13;
                    bArr4 = bArr14;
                    fArr6 = fArr3;
                    bArr2 = bArr11;
                } else {
                    int i45 = iRound2 >> 1;
                    int i46 = iRound >> 1;
                    fArr6 = fArr3;
                    int i47 = -4;
                    int i48 = 0;
                    int i49 = 0;
                    int i50 = Integer.MAX_VALUE;
                    while (i47 <= 4) {
                        int i51 = i46 + i47;
                        if (i51 - 2 >= 0) {
                            i9 = iAbs;
                            if (i51 + 2 < this.d) {
                                int i52 = i50;
                                int i53 = i48;
                                int i54 = -4;
                                for (int i55 = 4; i54 <= i55; i55 = 4) {
                                    int i56 = i45 + i54;
                                    if (i56 - 2 >= 0) {
                                        i14 = i49;
                                        bArr8 = bArr11;
                                        if (i56 + 2 >= this.c) {
                                            i12 = i45;
                                            i13 = i46;
                                            bArr7 = bArr13;
                                        } else {
                                            bArr7 = bArr13;
                                            int iAbs2 = 0;
                                            int i57 = -2;
                                            for (int i58 = 2; i57 <= i58; i58 = 2) {
                                                int i59 = this.c;
                                                int i60 = ((i46 + i57) * i59) + i45;
                                                int i61 = ((i51 + i57) * i59) + i56;
                                                int i62 = i45;
                                                int i63 = i46;
                                                int i64 = -2;
                                                while (i64 <= 2) {
                                                    iAbs2 += Math.abs((bArr14[i60 + i64] & 255) - (bArr12[i61 + i64] & 255));
                                                    i64++;
                                                    i61 = i61;
                                                }
                                                i57++;
                                                i45 = i62;
                                                i46 = i63;
                                            }
                                            i12 = i45;
                                            i13 = i46;
                                            if (iAbs2 < i52) {
                                                i53 = i54;
                                                i52 = iAbs2;
                                                i49 = i47;
                                            }
                                            i54++;
                                            bArr11 = bArr8;
                                            bArr13 = bArr7;
                                            i45 = i12;
                                            i46 = i13;
                                        }
                                    } else {
                                        i12 = i45;
                                        i13 = i46;
                                        bArr7 = bArr13;
                                        i14 = i49;
                                        bArr8 = bArr11;
                                    }
                                    i49 = i14;
                                    i54++;
                                    bArr11 = bArr8;
                                    bArr13 = bArr7;
                                    i45 = i12;
                                    i46 = i13;
                                }
                                i11 = i45;
                                i10 = i46;
                                bArr5 = bArr13;
                                bArr6 = bArr11;
                                i48 = i53;
                                i50 = i52;
                            }
                            i47++;
                            iAbs = i9;
                            bArr11 = bArr6;
                            bArr13 = bArr5;
                            i45 = i11;
                            i46 = i10;
                        } else {
                            i9 = iAbs;
                        }
                        i11 = i45;
                        i10 = i46;
                        bArr5 = bArr13;
                        bArr6 = bArr11;
                        i47++;
                        iAbs = i9;
                        bArr11 = bArr6;
                        bArr13 = bArr5;
                        i45 = i11;
                        i46 = i10;
                    }
                    int i65 = iAbs;
                    bArr = bArr13;
                    bArr2 = bArr11;
                    int i66 = i48 << 1;
                    int i67 = i49 << 1;
                    int iMin = 0;
                    int i68 = Integer.MAX_VALUE;
                    int i69 = 0;
                    int i70 = 0;
                    int i71 = -2;
                    while (true) {
                        iArr = this.s;
                        if (i71 > 2) {
                            break;
                        }
                        int i72 = i67 + i71 + iRound;
                        byte[] bArr15 = bArr12;
                        int i73 = -2;
                        for (int i74 = 2; i73 <= i74; i74 = 2) {
                            int i75 = i66 + i73 + iRound2;
                            if (i75 - 4 >= 0) {
                                i6 = i69;
                                if (i75 + 4 < i && i72 - 4 >= 0 && i72 + 4 < i2) {
                                    int i76 = -4;
                                    int i77 = 4;
                                    int iAbs3 = 0;
                                    while (i76 <= i77) {
                                        int i78 = ((iRound + i76) * i) + iRound2;
                                        int i79 = ((i72 + i76) * i) + i75;
                                        int i80 = i70;
                                        int i81 = -4;
                                        while (i81 <= i77) {
                                            iAbs3 = Math.abs((bArr[i78 + i81] & 255) - (bArr2[i79 + i81] & 255)) + iAbs3;
                                            i81 += 2;
                                            i75 = i75;
                                            i77 = 4;
                                        }
                                        i76 += 2;
                                        i70 = i80;
                                        i77 = 4;
                                    }
                                    i7 = i70;
                                    i8 = iAbs3;
                                }
                                iArr[i73 + 2 + ((i71 + 2) * 5)] = i8;
                                iMin += Math.min(i8, 6000);
                                if (i8 < i68) {
                                    i70 = i73;
                                    i68 = i8;
                                    i69 = i71;
                                } else {
                                    i69 = i6;
                                    i70 = i7;
                                }
                                i73++;
                                bArr14 = bArr14;
                            } else {
                                i6 = i69;
                            }
                            i7 = i70;
                            i8 = 999999;
                            iArr[i73 + 2 + ((i71 + 2) * 5)] = i8;
                            iMin += Math.min(i8, 6000);
                            if (i8 < i68) {
                                i70 = i73;
                                i68 = i8;
                                i69 = i71;
                            } else {
                                i69 = i6;
                                i70 = i7;
                            }
                            i73++;
                            bArr14 = bArr14;
                        }
                        i71++;
                        bArr12 = bArr15;
                    }
                    bArr3 = bArr12;
                    bArr4 = bArr14;
                    float f10 = iMin / 25.0f;
                    if (i68 <= 920) {
                        float f11 = i68;
                        if (f10 >= 1.12f * f11) {
                            int i82 = i70 + 2 + ((i69 + 2) * 5);
                            if (i70 <= -2 || i70 >= 2) {
                                fMax = 0.0f;
                            } else {
                                float f12 = iArr[i82 - 1];
                                float f13 = iArr[i82];
                                float f14 = iArr[i82 + 1];
                                float f15 = (f12 - (f13 * 2.0f)) + f14;
                                if (f15 > 0.001f) {
                                    fMax = Math.max(-0.5f, Math.min(0.5f, ((f12 - f14) * 0.5f) / f15));
                                } else {
                                    fMax = 0.0f;
                                }
                            }
                            if (i69 <= -2 || i69 >= 2) {
                                fMax2 = 0.0f;
                            } else {
                                float f16 = iArr[i82 - 5];
                                float f17 = iArr[i82];
                                float f18 = iArr[i82 + 5];
                                float f19 = (f16 - (f17 * 2.0f)) + f18;
                                if (f19 > 0.001f) {
                                    fMax2 = Math.max(-0.5f, Math.min(0.5f, ((f16 - f18) * 0.5f) / f19));
                                } else {
                                    fMax2 = 0.0f;
                                }
                            }
                            float fMin = Math.min(1.0f, (f10 - f11) / Math.max(40.0f, f10));
                            float fMin2 = Math.min(1.0f, (i65 - 100.0f) / 650.0f);
                            fArr6[i5] = i66 + i70 + fMax;
                            fArr9[i5] = i67 + i69 + fMax2;
                            fArr10[i5] = iRound2 - (i * 0.5f);
                            fArr4[i5] = iRound - (i2 * 0.5f);
                            fArr[i5] = Math.max(0.1f, fMin * fMin2);
                            i5++;
                        }
                    }
                    i33 = i44 + 1;
                    f6 = f9;
                    i30 = i36;
                    fArr5 = fArr10;
                    bArr12 = bArr3;
                    fArr2 = fArr9;
                    fArr3 = fArr6;
                    bArr11 = bArr2;
                    bArr13 = bArr;
                    bArr14 = bArr4;
                    i34 = 4;
                    iMax2 = i35;
                }
                i33 = i44 + 1;
                f6 = f9;
                i30 = i36;
                fArr5 = fArr10;
                bArr12 = bArr3;
                fArr2 = fArr9;
                fArr3 = fArr6;
                bArr11 = bArr2;
                bArr13 = bArr;
                bArr14 = bArr4;
                i34 = 4;
                iMax2 = i35;
            }
            i30++;
            iMax3 = i32;
            f7 = f8;
            i31 = i5;
            bArr12 = bArr12;
        }
        if (i5 < 5) {
            return;
        }
        float fA = a(i5, fArr3);
        float fA2 = a(i5, fArr2);
        int i83 = 0;
        float f20 = 0.0f;
        float f21 = 0.0f;
        float f22 = 0.0f;
        for (int i84 = 0; i84 < i5; i84++) {
            float f23 = fArr3[i84];
            float f24 = f23 - fA;
            float f25 = fArr2[i84];
            float f26 = f25 - fA2;
            if ((f26 * f26) + (f24 * f24) <= 1.8225001f) {
                float f27 = fArr[i84];
                f22 += f27;
                i83++;
                f20 = (f23 * f27) + f20;
                f21 = (f25 * f27) + f21;
            }
        }
        if (i83 < 4 || f22 < 1.0E-4f) {
            return;
        }
        float f28 = f20 / f22;
        float f29 = f21 / f22;
        float f30 = 0.0f;
        float f31 = 0.0f;
        for (int i85 = 0; i85 < i5; i85++) {
            float f32 = fArr3[i85];
            float f33 = f32 - fA;
            float f34 = fArr2[i85];
            float f35 = f34 - fA2;
            if ((f35 * f35) + (f33 * f33) <= 1.8225001f) {
                float f36 = fArr5[i85];
                float f37 = fArr4[i85];
                float f38 = (f37 * f37) + (f36 * f36);
                if (f38 >= 64.0f) {
                    float f39 = fArr[i85];
                    f31 = (((f36 * (f34 - f29)) - (f37 * (f32 - f28))) * f39) + f31;
                    f30 = (f39 * f38) + f30;
                }
            }
        }
        float f40 = f30 > 100.0f ? f31 / f30 : 0.0f;
        if (Math.abs(f40) > 0.08f) {
            f40 = 0.0f;
        }
        float f41 = f * 2.0f * (f28 / i) * (z ? -1.0f : 1.0f);
        float f42 = i83;
        float fMax3 = Math.max(0.0f, Math.min(1.0f, (f22 / Math.max(1.0f, f42 * 0.45f)) * Math.min(1.0f, f42 / 10.0f) * (f42 / i5)));
        rg1Var.a = f41;
        rg1Var.b = f2 * 2.0f * (-(f29 / i2));
        if (z) {
            f40 = -f40;
        }
        rg1Var.c = f40;
        rg1Var.d = fMax3;
        rg1Var.e = fMax3 >= 0.22f;
    }
}
