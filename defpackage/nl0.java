package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nl0 {
    public long[] a;
    public int[] b;
    public int c;
    public int d;
    public int e;

    public nl0(int i) {
        this.a = a01.a;
        this.b = y50.a;
        if (i >= 0) {
            e(a01.f(i));
        } else {
            wk0.K("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean a(int i) {
        long j;
        int iD;
        boolean z;
        int i2;
        int i3 = this.d;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 >>> 7;
        int i6 = i4 & 127;
        int i7 = this.c;
        int i8 = i5 & i7;
        int i9 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            int i12 = 1;
            int i13 = i9;
            long j2 = (((-i11) >> 63) & (jArr[i10 + 1] << (64 - i11))) | (jArr[i10] >>> i11);
            long j3 = i6;
            int i14 = i5;
            long j4 = j2 ^ (j3 * 72340172838076673L);
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iD = (i8 + (Long.numberOfTrailingZeros(j5) >> 3)) & i7;
                if (this.b[iD] == i) {
                    i3 = i3;
                    z = true;
                    break loop0;
                }
            }
            if ((((~j2) << 6) & j2 & (-9187201950435737472L)) != 0) {
                int iD2 = d(i14);
                long j6 = 128;
                if (this.e != 0 || ((this.a[iD2 >> 3] >> ((iD2 & 7) << 3)) & 255) == 254) {
                    i3 = i3;
                    j = j3;
                    iD = iD2;
                } else {
                    int i15 = this.c;
                    if (i15 > 8) {
                        j = j3;
                        if (Long.compareUnsigned(((long) this.d) * 32, ((long) i15) * 25) <= 0) {
                            long[] jArr2 = this.a;
                            int i16 = this.c;
                            int[] iArr = this.b;
                            a01.a(jArr2, i16);
                            int i17 = 0;
                            int iB = -1;
                            while (i17 != i16) {
                                int i18 = i17 >> 3;
                                int i19 = (i17 & 7) << 3;
                                long j7 = (jArr2[i18] >> i19) & 255;
                                if (j7 == j6) {
                                    iB = i17;
                                    i17++;
                                } else if (j7 != 254) {
                                    i17++;
                                } else {
                                    int iHashCode2 = Integer.hashCode(iArr[i17]) * (-862048943);
                                    int i20 = iB;
                                    int i21 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i22 = i21 >>> 7;
                                    int iD3 = d(i22);
                                    int i23 = i22 & i16;
                                    int i24 = i17;
                                    if (((iD3 - i23) & i16) / 8 == ((i17 - i23) & i16) / 8) {
                                        jArr2[i18] = (jArr2[i18] & (~(255 << i19))) | (((long) (i21 & 127)) << i19);
                                        jArr2[jArr2.length - i12] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i17 = i24 + 1;
                                        iB = i20;
                                    } else {
                                        int i25 = iD3 >> 3;
                                        long j8 = jArr2[i25];
                                        int i26 = (iD3 & 7) << 3;
                                        if (((j8 >> i26) & 255) == 128) {
                                            jArr2[i25] = ((~(255 << i26)) & j8) | (((long) (i21 & 127)) << i26);
                                            jArr2[i18] = (jArr2[i18] & (~(255 << i19))) | (128 << i19);
                                            iArr[iD3] = iArr[i24];
                                            iArr[i24] = 0;
                                            i2 = i24;
                                            iB = i2;
                                        } else {
                                            jArr2[i25] = (((long) (i21 & 127)) << i26) | (j8 & (~(255 << i26)));
                                            iB = i20 == -1 ? a01.b(jArr2, i24 + 1, i16) : i20;
                                            iArr[iB] = iArr[iD3];
                                            iArr[iD3] = iArr[i24];
                                            iArr[i24] = iArr[iB];
                                            i2 = i24 - 1;
                                        }
                                        jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i17 = i2 + 1;
                                        i12 = 1;
                                        i3 = i3;
                                    }
                                    j6 = 128;
                                }
                            }
                            i3 = i3;
                            this.e = a01.c(this.c) - this.d;
                        }
                        iD = d(i14);
                    } else {
                        j = j3;
                    }
                    int iD4 = a01.d(this.c);
                    long[] jArr3 = this.a;
                    int[] iArr2 = this.b;
                    int i27 = this.c;
                    e(iD4);
                    long[] jArr4 = this.a;
                    int[] iArr3 = this.b;
                    int i28 = this.c;
                    for (int i29 = 0; i29 < i27; i29++) {
                        if (((jArr3[i29 >> 3] >> ((i29 & 7) << 3)) & 255) < 128) {
                            int i30 = iArr2[i29];
                            int iHashCode3 = Integer.hashCode(i30) * (-862048943);
                            int i31 = iHashCode3 ^ (iHashCode3 << 16);
                            int iD5 = d(i31 >>> 7);
                            long j9 = i31 & 127;
                            int i32 = iD5 >> 3;
                            int i33 = (iD5 & 7) << 3;
                            long j10 = (j9 << i33) | (jArr4[i32] & (~(255 << i33)));
                            jArr4[i32] = j10;
                            jArr4[(((iD5 - 7) & i28) + (i28 & 7)) >> 3] = j10;
                            iArr3[iD5] = i30;
                        }
                    }
                    iD = d(i14);
                }
                z = true;
                this.d++;
                int i34 = this.e;
                long[] jArr5 = this.a;
                int i35 = iD >> 3;
                long j11 = jArr5[i35];
                int i36 = (iD & 7) << 3;
                this.e = i34 - (((j11 >> i36) & 255) == 128 ? 1 : 0);
                int i37 = this.c;
                long j12 = (j11 & (~(255 << i36))) | (j << i36);
                jArr5[i35] = j12;
                jArr5[(((iD - 7) & i37) + (i37 & 7)) >> 3] = j12;
                break;
            }
            i9 = i13 + 8;
            i8 = (i8 + i9) & i7;
            i5 = i14;
        }
        this.b[iD] = i;
        if (this.d != i3) {
            return z;
        }
        return false;
    }

    public final void b() {
        this.d = 0;
        long[] jArr = this.a;
        if (jArr != a01.a) {
            j8.d0(jArr);
            long[] jArr2 = this.a;
            int i = this.c;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        this.e = a01.c(this.c) - this.d;
    }

    public final boolean c(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.c;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (this.b[iNumberOfTrailingZeros] == i) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int d(int i) {
        int i2 = this.c;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.a;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = ((jArr[i5 + 1] << (64 - i6)) & ((-i6) >> 63)) | (jArr[i5] >>> i6);
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    public final void e(int i) {
        long[] jArr;
        int iMax = i > 0 ? Math.max(7, a01.e(i)) : 0;
        this.c = iMax;
        if (iMax == 0) {
            jArr = a01.a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            j8.d0(jArr);
        }
        this.a = jArr;
        int i2 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i2] = (jArr[i2] & (~j)) | j;
        this.e = a01.c(this.c) - this.d;
        this.b = new int[iMax];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[LOOP:0: B:14:0x0021->B:26:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nl0)) {
            return false;
        }
        nl0 nl0Var = (nl0) obj;
        if (nl0Var.d != this.d) {
            return false;
        }
        int[] iArr = this.b;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && !nl0Var.c(iArr[(i << 3) + i3])) {
                            return false;
                        }
                        j >>= 8;
                    }
                    if (i2 == 8) {
                        if (i != length) {
                            i++;
                        }
                    }
                } else if (i != length) {
                    i++;
                }
            }
        }
        return true;
    }

    public final void f(int i) {
        this.d--;
        long[] jArr = this.a;
        int i2 = this.c;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
    }

    public final int hashCode() {
        int[] iArr = this.b;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        int i = 0;
        if (length >= 0) {
            int i2 = 0;
            int iHashCode = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            iHashCode = Integer.hashCode(iArr[(i2 << 3) + i4]) + iHashCode;
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        return iHashCode;
                    }
                }
                if (i2 != length) {
                    i2++;
                } else {
                    i = iHashCode;
                }
            }
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d A[DONT_INVERT, PHI: r7
  0x005d: PHI (r7v2 int) = (r7v1 int), (r7v3 int) binds: [B:6:0x0026, B:18:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x005f A[LOOP:0: B:5:0x0018->B:20:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0062 A[SYNTHETIC] */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int[] iArr = this.b;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length < 0) {
            sb.append((CharSequence) "]");
            break;
        }
        int i = 0;
        int i2 = 0;
        loop0: while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j) < 128) {
                        int i5 = iArr[(i << 3) + i4];
                        if (i2 == -1) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i2 != 0) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append(i5);
                        i2++;
                    }
                    j >>= 8;
                }
                if (i3 == 8) {
                    if (i == length) {
                        i++;
                    }
                }
                sb.append((CharSequence) "]");
                break;
            }
            if (i == length) {
                sb.append((CharSequence) "]");
                break;
            }
            i++;
        }
        String string = sb.toString();
        g60.u(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public /* synthetic */ nl0() {
        this(6);
    }
}
