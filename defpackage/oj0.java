package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oj0 implements ck0 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int[] d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ int[] f;

    public /* synthetic */ oj0(int i, int i2, int[] iArr, int[] iArr2, int[] iArr3) {
        this.b = i;
        this.c = i2;
        this.d = iArr;
        this.e = iArr2;
        this.f = iArr3;
    }

    @Override // defpackage.ck0
    public final void c(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = i2;
        switch (this.a) {
            case 0:
                int i11 = 1;
                int i12 = i + 1;
                while (i12 < i10 + 1) {
                    int i13 = this.b;
                    int i14 = i12 * i13;
                    int i15 = i11;
                    while (i15 < i13 - 1) {
                        int i16 = i14 + i15;
                        int[] iArr = this.d;
                        int i17 = iArr[i16];
                        int i18 = this.c;
                        if (i17 >= i18) {
                            i9 = i12;
                            i7 = i13;
                            i8 = i14;
                        } else {
                            int[] iArr2 = this.e;
                            int i19 = iArr2[i16];
                            int i20 = ((i19 >> 16) & 255) - i17;
                            int i21 = ((i19 >> 8) & 255) - i17;
                            int i22 = (i19 & 255) - i17;
                            int i23 = i16 - 1;
                            int i24 = i16 + 1;
                            int i25 = i16 - i13;
                            int i26 = i16 + i13;
                            int i27 = iArr[i23];
                            if (Math.abs(i27 - i17) <= 26) {
                                int i28 = iArr2[i23];
                                i4 = (((i28 >> 16) & 255) - i27) + i20;
                                i5 = (((i28 >> 8) & 255) - i27) + i21;
                                i3 = ((i28 & 255) - i27) + i22;
                                i6 = 2;
                            } else {
                                i3 = i22;
                                i4 = i20;
                                i5 = i21;
                                i6 = 1;
                            }
                            int i29 = iArr[i24];
                            i7 = i13;
                            i8 = i14;
                            if (Math.abs(i29 - i17) <= 26) {
                                int i30 = iArr2[i24];
                                i4 += ((i30 >> 16) & 255) - i29;
                                i5 += ((i30 >> 8) & 255) - i29;
                                i3 += (i30 & 255) - i29;
                                i6++;
                            }
                            int i31 = iArr[i25];
                            i9 = i12;
                            if (Math.abs(i31 - i17) <= 26) {
                                int i32 = iArr2[i25];
                                i4 += ((i32 >> 16) & 255) - i31;
                                i5 += ((i32 >> 8) & 255) - i31;
                                i3 += (i32 & 255) - i31;
                                i6++;
                            }
                            int i33 = iArr[i26];
                            if (Math.abs(i33 - i17) <= 26) {
                                int i34 = iArr2[i26];
                                i4 += ((i34 >> 16) & 255) - i33;
                                i5 += ((i34 >> 8) & 255) - i33;
                                i3 += (i34 & 255) - i33;
                                i6++;
                            }
                            int i35 = i6;
                            if (i35 >= 2) {
                                float fMin = Math.min(0.82f, (1.0f - (i17 / i18)) * 0.85f);
                                float f = i35;
                                this.f[i16] = (fk0.i((((i5 / f) - i21) * fMin) + (i17 + i21)) << 8) | (fk0.i((((i4 / f) - i20) * fMin) + (i17 + i20)) << 16) | (-16777216) | fk0.i((((i3 / f) - i22) * fMin) + i17 + i22);
                            }
                        }
                        i15++;
                        i12 = i9;
                        i14 = i8;
                        i13 = i7;
                    }
                    i12++;
                    i10 = i2;
                    i11 = 1;
                }
                break;
            default:
                for (int i36 = i; i36 < i10; i36++) {
                    int i37 = this.b;
                    int i38 = i36 * i37;
                    int i39 = this.c + i38;
                    for (int i40 = 0; i40 < i37; i40++) {
                        int i41 = this.d[i39 + i40];
                        float f2 = (i41 >> 16) & 255;
                        float f3 = (i41 >> 8) & 255;
                        float f4 = i41 & 255;
                        float f5 = (f4 * 0.114f) + (f3 * 0.587f) + (f2 * 0.299f);
                        float fA = z1.a(f5 > 1.0f ? Math.min(3.0f, this.e[Math.min(255, (int) f5)] / f5) : 1.0f, 1.0f, f5 < 150.0f ? 1.0f : f5 > 235.0f ? 0.0f : 1.0f - ((f5 - 150.0f) / 85.0f), 1.0f);
                        float f6 = f2 * fA;
                        float f7 = f3 * fA;
                        float f8 = f4 * fA;
                        float f9 = (f8 * 0.114f) + (0.587f * f7) + (0.299f * f6);
                        this.f[i38 + i40] = fk0.i(z1.a(f8, f9, 1.02f, f9)) | (fk0.i(z1.a(f6, f9, 1.02f, f9)) << 16) | (-16777216) | (fk0.i(z1.a(f7, f9, 1.02f, f9)) << 8);
                    }
                }
                break;
        }
    }

    public /* synthetic */ oj0(int i, int[] iArr, int i2, int[] iArr2, int[] iArr3) {
        this.b = i;
        this.d = iArr;
        this.c = i2;
        this.e = iArr2;
        this.f = iArr3;
    }
}
