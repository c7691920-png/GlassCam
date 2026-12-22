package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gj0 implements ck0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ Object f;

    public /* synthetic */ gj0(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) {
        this.a = i4;
        this.b = i;
        this.e = iArr;
        this.c = i2;
        this.f = iArr2;
        this.d = i3;
    }

    @Override // defpackage.ck0
    public final void c(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = i2;
        switch (this.a) {
            case 0:
                for (int i9 = i; i9 < i8; i9++) {
                    int i10 = this.b;
                    int i11 = i9 * i10;
                    int[] iArr = this.e;
                    int i12 = iArr[i11];
                    int i13 = this.c;
                    int i14 = (i13 + 1) * i12;
                    for (int i15 = 1; i15 <= i13; i15++) {
                        i14 += iArr[i11 + i15];
                    }
                    for (int i16 = 0; i16 < i10; i16++) {
                        ((int[]) this.f)[i11 + i16] = i14 / this.d;
                        i14 += iArr[Math.min(i10 - 1, (i16 + i13) + 1) + i11] - iArr[Math.max(0, i16 - i13) + i11];
                    }
                }
                break;
            case 1:
                for (int i17 = i; i17 < i2; i17++) {
                    int i18 = i17 << 1;
                    int iMin = Math.min(this.b - 1, i18 + 1);
                    int i19 = this.c;
                    int i20 = i18 * i19;
                    int i21 = iMin * i19;
                    int i22 = this.d;
                    int i23 = i17 * i22;
                    for (int i24 = 0; i24 < i22; i24++) {
                        int i25 = i24 << 1;
                        int iMin2 = Math.min(i19 - 1, i25 + 1);
                        int[] iArr2 = (int[]) this.f;
                        this.e[i23 + i24] = ((((iArr2[i20 + i25] + iArr2[i20 + iMin2]) + iArr2[i25 + i21]) + iArr2[iMin2 + i21]) + 2) >> 2;
                    }
                }
                break;
            case 2:
                int i26 = 1;
                int i27 = i + 1;
                while (i27 < i8 + 1) {
                    int i28 = this.b;
                    int i29 = i27 * i28;
                    int i30 = i29 - i28;
                    int i31 = i29 + i28;
                    int i32 = i26;
                    while (i32 < i28 - 1) {
                        int i33 = i29 + i32;
                        int[] iArr3 = this.e;
                        int i34 = iArr3[i33];
                        if (i34 > 228) {
                            i3 = i28;
                            i4 = i29;
                            i5 = i30;
                        } else {
                            int i35 = i30 + i32;
                            int i36 = iArr3[i35];
                            int i37 = i31 + i32;
                            int i38 = iArr3[i37];
                            int i39 = i33 - 1;
                            int i40 = iArr3[i39];
                            int i41 = i33 + 1;
                            i3 = i28;
                            int i42 = iArr3[i41];
                            i4 = i29;
                            i5 = i30;
                            int iMax = Math.max(Math.max(i36, i38), Math.max(i40, i42));
                            if (iMax - Math.min(Math.min(i36, i38), Math.min(i40, i42)) <= this.c) {
                                int[] iArr4 = (int[]) this.f;
                                int i43 = iArr4[i33];
                                int i44 = (i43 >> 16) & 255;
                                int i45 = (i43 >> 8) & 255;
                                int i46 = i43 & 255;
                                int i47 = iArr4[i35];
                                int i48 = iArr4[i37];
                                i6 = i31;
                                int i49 = iArr4[i39];
                                int i50 = iArr4[i41];
                                i27 = i27;
                                int i51 = (i47 >> 16) & 255;
                                i7 = i32;
                                int i52 = (i48 >> 16) & 255;
                                int i53 = (i49 >> 16) & 255;
                                int i54 = (i50 >> 16) & 255;
                                int iMax2 = Math.max(Math.max(i51, i52), Math.max(i53, i54));
                                int i55 = (i47 >> 8) & 255;
                                int i56 = (i48 >> 8) & 255;
                                int iMax3 = Math.max(i55, i56);
                                int i57 = (i49 >> 8) & 255;
                                int i58 = (i50 >> 8) & 255;
                                int iMax4 = Math.max(iMax3, Math.max(i57, i58));
                                int i59 = i47 & 255;
                                int i60 = i48 & 255;
                                int i61 = i49 & 255;
                                int i62 = i50 & 255;
                                int iMax5 = Math.max(Math.max(i59, i60), Math.max(i61, i62));
                                int i63 = this.d;
                                if (i34 > iMax + i63 || i44 > iMax2 + i63 + 8 || i45 > iMax4 + i63 + 8 || i46 > iMax5 + i63 + 8) {
                                    int i64 = ((((i51 + i52) + i53) + i54) + 2) >> 2;
                                    int i65 = ((((i55 + i56) + i57) + i58) + 2) >> 2;
                                    int i66 = ((((i59 + i60) + i61) + i62) + 2) >> 2;
                                    iArr4[i33] = (i43 & (-16777216)) | (i64 << 16) | (i65 << 8) | i66;
                                    iArr3[i33] = ((i66 * 29) + ((i65 * 150) + (i64 * 77))) >> 8;
                                }
                            }
                            i32 = i7 + 1;
                            i28 = i3;
                            i27 = i27;
                            i29 = i4;
                            i30 = i5;
                            i31 = i6;
                        }
                        i6 = i31;
                        i7 = i32;
                        i32 = i7 + 1;
                        i28 = i3;
                        i27 = i27;
                        i29 = i4;
                        i30 = i5;
                        i31 = i6;
                    }
                    i27++;
                    i8 = i2;
                    i26 = 1;
                }
                break;
            default:
                for (int i67 = i; i67 < i8; i67++) {
                    int i68 = i67 << 2;
                    int iMin3 = Math.min(this.b - 1, i68 + 2);
                    int i69 = this.c;
                    int i70 = i68 * i69;
                    int i71 = iMin3 * i69;
                    int i72 = this.d;
                    int i73 = i67 * i72;
                    int i74 = 0;
                    while (i74 < i72) {
                        int i75 = i74 << 2;
                        int iMin4 = Math.min(i69 - 1, i75 + 2);
                        int[] iArr5 = this.e;
                        float f = iArr5[i70 + i75] * 0.003921569f;
                        float f2 = iArr5[i70 + iMin4] * 0.003921569f;
                        float f3 = iArr5[i75 + i71] * 0.003921569f;
                        float f4 = iArr5[iMin4 + i71] * 0.003921569f;
                        bk0 bk0Var = (bk0) this.f;
                        int i76 = i73 + i74;
                        bk0Var.b[i76] = (f + f2 + f3 + f4) * 0.25f;
                        bk0Var.c[i76] = z1.x(f4, f4, (f3 * f3) + (f2 * f2) + (f * f), 0.25f);
                        i74++;
                        i70 = i70;
                    }
                }
                break;
        }
    }

    public /* synthetic */ gj0(int i, int i2, int i3, int[] iArr, Object obj, int i4) {
        this.a = i4;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = iArr;
        this.f = obj;
    }
}
