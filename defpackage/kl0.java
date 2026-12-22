package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class kl0 {
    public long[] a = a01.a;
    public int[] b;
    public int[] c;
    public int d;
    public int e;
    public int f;

    public kl0() {
        int[] iArr = y50.a;
        this.b = iArr;
        this.c = iArr;
        f(a01.f(6));
    }

    public final void a() {
        this.e = 0;
        long[] jArr = this.a;
        if (jArr != a01.a) {
            j8.d0(jArr);
            long[] jArr2 = this.a;
            int i = this.d;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        this.f = a01.c(this.d) - this.e;
    }

    public final int b(int i) {
        int i2 = this.d;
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

    public final int c(int i) {
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (this.b[iNumberOfTrailingZeros] == i) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
    }

    public final int d(int i) {
        int iC = c(i);
        if (iC >= 0) {
            return this.c[iC];
        }
        throw new NoSuchElementException(z1.l("Cannot find value for key ", i));
    }

    public final int e(int i) {
        int iC = c(i);
        if (iC >= 0) {
            return this.c[iC];
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005e A[LOOP:0: B:14:0x0023->B:26:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0061 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kl0)) {
            return false;
        }
        kl0 kl0Var = (kl0) obj;
        if (kl0Var.e != this.e) {
            return false;
        }
        int[] iArr = this.b;
        int[] iArr2 = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            if (iArr2[i4] != kl0Var.d(iArr[i4])) {
                                return false;
                            }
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
        long[] jArr;
        int iMax = i > 0 ? Math.max(7, a01.e(i)) : 0;
        this.d = iMax;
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
        this.f = a01.c(this.d) - this.e;
        this.b = new int[iMax];
        this.c = new int[iMax];
    }

    public final void g(int i, int i2) {
        long j;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        kl0 kl0Var = this;
        int i6 = -862048943;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i7 = iHashCode ^ (iHashCode << 16);
        int i8 = i7 >>> 7;
        int i9 = i7 & 127;
        int i10 = kl0Var.d;
        int i11 = i8 & i10;
        int i12 = 0;
        loop0: while (true) {
            long[] jArr = kl0Var.a;
            int i13 = i11 >> 3;
            int i14 = (i11 & 7) << 3;
            int i15 = i12;
            long j2 = (((-i14) >> 63) & (jArr[i13 + 1] << (64 - i14))) | (jArr[i13] >>> i14);
            long j3 = i9;
            long j4 = j2 ^ (j3 * 72340172838076673L);
            for (long j5 = (j4 - 72340172838076673L) & (~j4) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                int iNumberOfTrailingZeros = (i11 + (Long.numberOfTrailingZeros(j5) >> 3)) & i10;
                if (kl0Var.b[iNumberOfTrailingZeros] == i) {
                    kl0Var = kl0Var;
                    i4 = iNumberOfTrailingZeros;
                    break loop0;
                }
            }
            if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                int iB = kl0Var.b(i8);
                long j6 = 128;
                long j7 = 255;
                if (kl0Var.f != 0 || ((kl0Var.a[iB >> 3] >> ((iB & 7) << 3)) & 255) == 254) {
                    kl0Var = kl0Var;
                    j = j3;
                    i3 = 0;
                } else {
                    int i16 = kl0Var.d;
                    if (i16 > 8) {
                        j = j3;
                        if (Long.compareUnsigned(((long) kl0Var.e) * 32, ((long) i16) * 25) <= 0) {
                            long[] jArr2 = kl0Var.a;
                            int i17 = kl0Var.d;
                            int[] iArr2 = kl0Var.b;
                            int[] iArr3 = kl0Var.c;
                            a01.a(jArr2, i17);
                            int i18 = -1;
                            int i19 = 0;
                            while (i19 != i17) {
                                int i20 = i19 >> 3;
                                int i21 = (i19 & 7) << 3;
                                long j8 = (jArr2[i20] >> i21) & 255;
                                if (j8 == j6) {
                                    int i22 = i19;
                                    i19++;
                                    i18 = i22;
                                } else if (j8 != 254) {
                                    i19++;
                                } else {
                                    int iHashCode2 = Integer.hashCode(iArr2[i19]) * i6;
                                    int i23 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i24 = i23 >>> 7;
                                    int iB2 = kl0Var.b(i24);
                                    int i25 = i24 & i17;
                                    if (((iB2 - i25) & i17) / 8 == ((i19 - i25) & i17) / 8) {
                                        jArr2[i20] = (jArr2[i20] & (~(255 << i21))) | (((long) (i23 & 127)) << i21);
                                        jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i19++;
                                        i18 = i18;
                                        i6 = -862048943;
                                    } else {
                                        int i26 = i18;
                                        int i27 = i19;
                                        int i28 = iB2 >> 3;
                                        long j9 = jArr2[i28];
                                        int i29 = (iB2 & 7) << 3;
                                        if (((j9 >> i29) & 255) == 128) {
                                            jArr2[i28] = (j9 & (~(255 << i29))) | (((long) (i23 & 127)) << i29);
                                            jArr2[i20] = (jArr2[i20] & (~(255 << i21))) | (128 << i21);
                                            iArr2[iB2] = iArr2[i27];
                                            iArr2[i27] = 0;
                                            iArr3[iB2] = iArr3[i27];
                                            iArr3[i27] = 0;
                                            i5 = i27;
                                            iArr = iArr3;
                                        } else {
                                            iArr = iArr3;
                                            jArr2[i28] = (((long) (i23 & 127)) << i29) | (j9 & (~(255 << i29)));
                                            int iB3 = i26 == -1 ? a01.b(jArr2, i27 + 1, i17) : i26;
                                            iArr2[iB3] = iArr2[iB2];
                                            iArr2[iB2] = iArr2[i27];
                                            iArr2[i27] = iArr2[iB3];
                                            iArr[iB3] = iArr[iB2];
                                            iArr[iB2] = iArr[i27];
                                            iArr[i27] = iArr[iB3];
                                            i5 = i27 - 1;
                                            i27 = iB3;
                                        }
                                        jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i19 = i5 + 1;
                                        i6 = -862048943;
                                        kl0Var = this;
                                        i18 = i27;
                                        iArr3 = iArr;
                                    }
                                    j6 = 128;
                                }
                            }
                            kl0Var = kl0Var;
                            i3 = 0;
                            kl0Var.f = a01.c(kl0Var.d) - kl0Var.e;
                        }
                        iB = kl0Var.b(i8);
                    } else {
                        j = j3;
                    }
                    i3 = 0;
                    int iD = a01.d(kl0Var.d);
                    long[] jArr3 = kl0Var.a;
                    int[] iArr4 = kl0Var.b;
                    int[] iArr5 = kl0Var.c;
                    int i30 = kl0Var.d;
                    kl0Var.f(iD);
                    long[] jArr4 = kl0Var.a;
                    int[] iArr6 = kl0Var.b;
                    int[] iArr7 = kl0Var.c;
                    int i31 = kl0Var.d;
                    int i32 = 0;
                    while (i32 < i30) {
                        if (((jArr3[i32 >> 3] >> ((i32 & 7) << 3)) & j7) < 128) {
                            int i33 = iArr4[i32];
                            int iHashCode3 = Integer.hashCode(i33) * (-862048943);
                            int i34 = iHashCode3 ^ (iHashCode3 << 16);
                            int iB4 = kl0Var.b(i34 >>> 7);
                            long j10 = i34 & 127;
                            int i35 = iB4 >> 3;
                            int i36 = (iB4 & 7) << 3;
                            long j11 = (jArr4[i35] & (~(255 << i36))) | (j10 << i36);
                            jArr4[i35] = j11;
                            jArr4[(((iB4 - 7) & i31) + (i31 & 7)) >> 3] = j11;
                            iArr6[iB4] = i33;
                            iArr7[iB4] = iArr5[i32];
                        }
                        i32++;
                        jArr3 = jArr3;
                        iArr4 = iArr4;
                        j7 = 255;
                    }
                    iB = kl0Var.b(i8);
                }
                kl0Var.e++;
                int i37 = kl0Var.f;
                long[] jArr5 = kl0Var.a;
                int i38 = iB >> 3;
                long j12 = jArr5[i38];
                int i39 = (iB & 7) << 3;
                kl0Var.f = i37 - (((j12 >> i39) & 255) != 128 ? i3 : 1);
                int i40 = kl0Var.d;
                long j13 = (j12 & (~(255 << i39))) | (j << i39);
                jArr5[i38] = j13;
                jArr5[(((iB - 7) & i40) + (i40 & 7)) >> 3] = j13;
                i4 = ~iB;
                break;
            }
            i12 = i15 + 8;
            i11 = (i11 + i12) & i10;
            kl0Var = kl0Var;
        }
        if (i4 < 0) {
            i4 = ~i4;
        }
        kl0Var.b[i4] = i;
        kl0Var.c[i4] = i2;
    }

    public final int hashCode() {
        int[] iArr = this.b;
        int[] iArr2 = this.c;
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
                            int i5 = (i2 << 3) + i4;
                            int i6 = iArr[i5];
                            iHashCode += Integer.hashCode(iArr2[i5]) ^ Integer.hashCode(i6);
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

    /* JADX WARN: Code duplicated, block: B:20:0x0066 A[DONT_INVERT, PHI: r8
  0x0066: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:19:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0068 A[LOOP:0: B:9:0x001e->B:21:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x006b A[EDGE_INSN: B:25:0x006b->B:22:0x006b BREAK  A[LOOP:0: B:9:0x001e->B:21:0x0068], SYNTHETIC] */
    public final String toString() {
        if (this.e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.b;
        int[] iArr2 = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            int i6 = iArr[i5];
                            int i7 = iArr2[i5];
                            sb.append(i6);
                            sb.append("=");
                            sb.append(i7);
                            i2++;
                            if (i2 < this.e) {
                                sb.append(", ");
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        sb.append('}');
        String string = sb.toString();
        g60.u(string, "s.append('}').toString()");
        return string;
    }
}
