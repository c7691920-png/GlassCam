package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class em0 {
    public long[] a;
    public Object[] b;
    public int c;
    public int d;
    public int e;

    public em0(int i) {
        this.a = a01.a;
        this.b = od1.d;
        if (i >= 0) {
            f(a01.f(i));
        } else {
            wk0.K("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean a(Object obj) {
        int i = this.d;
        this.b[d(obj)] = obj;
        return this.d != i;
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
        j8.c0(this.b, 0, this.c);
        this.e = a01.c(this.c) - this.d;
    }

    public final boolean c(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.c;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j2 = (((long) i2) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i4) & i3;
                if (g60.p(this.b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int d(Object obj) {
        long j;
        int i;
        int i2;
        int i3;
        int i4 = -862048943;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.c;
        int i9 = i6 & i8;
        int i10 = 0;
        while (true) {
            long[] jArr = this.a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            long j2 = ((jArr[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr[i11] >>> i12);
            long j3 = i7;
            int i13 = i7;
            long j4 = j2 ^ (j3 * 72340172838076673L);
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                int iNumberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j5) >> 3)) & i8;
                if (g60.p(this.b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            int i14 = 8;
            if ((((~j2) << 6) & j2 & (-9187201950435737472L)) != 0) {
                int iE = e(i6);
                long j6 = 128;
                long j7 = 255;
                if (this.e != 0 || ((this.a[iE >> 3] >> ((iE & 7) << 3)) & 255) == 254) {
                    j = j3;
                    i = 0;
                } else {
                    int i15 = this.c;
                    if (i15 <= 8 || Long.compareUnsigned(((long) this.d) * 32, ((long) i15) * 25) > 0) {
                        j = j3;
                        i = 0;
                        int iD = a01.d(this.c);
                        long[] jArr2 = this.a;
                        Object[] objArr = this.b;
                        int i16 = this.c;
                        f(iD);
                        long[] jArr3 = this.a;
                        Object[] objArr2 = this.b;
                        int i17 = this.c;
                        int i18 = 0;
                        while (i18 < i16) {
                            if (((jArr2[i18 >> 3] >> ((i18 & 7) << 3)) & j7) < 128) {
                                Object obj2 = objArr[i18];
                                int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                int i19 = iHashCode2 ^ (iHashCode2 << 16);
                                int iE2 = e(i19 >>> 7);
                                long j8 = i19 & 127;
                                int i20 = iE2 >> 3;
                                int i21 = (iE2 & 7) << 3;
                                long j9 = (j8 << i21) | (jArr3[i20] & (~(255 << i21)));
                                jArr3[i20] = j9;
                                jArr3[(((iE2 - 7) & i17) + (i17 & 7)) >> 3] = j9;
                                objArr2[iE2] = obj2;
                            }
                            i18++;
                            j7 = 255;
                        }
                    } else {
                        long[] jArr4 = this.a;
                        int i22 = this.c;
                        Object[] objArr3 = this.b;
                        a01.a(jArr4, i22);
                        int i23 = 0;
                        int i24 = -1;
                        while (i23 != i22) {
                            int i25 = i23 >> 3;
                            int i26 = (i23 & 7) << 3;
                            long j10 = (jArr4[i25] >> i26) & 255;
                            if (j10 == j6) {
                                i24 = i23;
                                i23++;
                            } else if (j10 != 254) {
                                i23++;
                            } else {
                                Object obj3 = objArr3[i23];
                                int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i4;
                                int i27 = iHashCode3 ^ (iHashCode3 << 16);
                                int i28 = i27 >>> 7;
                                int iE3 = e(i28);
                                int i29 = i28 & i22;
                                if (((iE3 - i29) & i22) / 8 == ((i23 - i29) & i22) / i14) {
                                    jArr4[i25] = (((long) (i27 & 127)) << i26) | (jArr4[i25] & (~(255 << i26)));
                                    jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i23++;
                                } else {
                                    int iB = i24;
                                    int i30 = iE3 >> 3;
                                    long j11 = jArr4[i30];
                                    int i31 = (iE3 & 7) << 3;
                                    if (((j11 >> i31) & 255) == 128) {
                                        i3 = i23;
                                        jArr4[i30] = (j11 & (~(255 << i31))) | (((long) (i27 & 127)) << i31);
                                        jArr4[i25] = (jArr4[i25] & (~(255 << i26))) | (128 << i26);
                                        objArr3[iE3] = objArr3[i3];
                                        objArr3[i3] = null;
                                        i2 = i3;
                                    } else {
                                        int i32 = i23;
                                        jArr4[i30] = (j11 & (~(255 << i31))) | (((long) (i27 & 127)) << i31);
                                        if (iB == -1) {
                                            iB = a01.b(jArr4, i32 + 1, i22);
                                        }
                                        objArr3[iB] = objArr3[iE3];
                                        objArr3[iE3] = objArr3[i32];
                                        objArr3[i32] = objArr3[iB];
                                        i2 = i32 - 1;
                                        i3 = iB;
                                    }
                                    jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i23 = i2 + 1;
                                    i24 = i3;
                                    j3 = j3;
                                }
                                i14 = 8;
                                i4 = -862048943;
                                j6 = 128;
                            }
                        }
                        j = j3;
                        i = 0;
                        this.e = a01.c(this.c) - this.d;
                    }
                    iE = e(i6);
                }
                this.d++;
                int i33 = this.e;
                long[] jArr5 = this.a;
                int i34 = iE >> 3;
                long j12 = jArr5[i34];
                int i35 = (iE & 7) << 3;
                this.e = i33 - (((j12 >> i35) & 255) != 128 ? i : 1);
                int i36 = this.c;
                long j13 = (j12 & (~(255 << i35))) | (j << i35);
                jArr5[i34] = j13;
                jArr5[(((iE - 7) & i36) + (i36 & 7)) >> 3] = j13;
                return iE;
            }
            i10 += 8;
            i9 = (i9 + i10) & i8;
            i7 = i13;
            i4 = -862048943;
        }
    }

    public final int e(int i) {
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

    /* JADX WARN: Code duplicated, block: B:25:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[LOOP:0: B:14:0x0021->B:26:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof em0)) {
            return false;
        }
        em0 em0Var = (em0) obj;
        if (em0Var.d != this.d) {
            return false;
        }
        Object[] objArr = this.b;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && !em0Var.c(objArr[(i << 3) + i3])) {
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
        this.b = new Object[iMax];
    }

    public final boolean g() {
        return this.d == 0;
    }

    public final boolean h() {
        return this.d != 0;
    }

    public final int hashCode() {
        Object[] objArr = this.b;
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
                            Object obj = objArr[(i2 << 3) + i4];
                            iHashCode += obj != null ? obj.hashCode() : 0;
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

    public final void i(em0 em0Var) {
        g60.v(em0Var, "elements");
        Object[] objArr = em0Var.b;
        long[] jArr = em0Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        Object obj = objArr[(i << 3) + i3];
                        this.b[d(obj)] = obj;
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final boolean j(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.c;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j2 = (((long) i2) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i4) & i3;
                if (g60.p(this.b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
        boolean z = iNumberOfTrailingZeros >= 0;
        if (z) {
            k(iNumberOfTrailingZeros);
        }
        return z;
    }

    public final void k(int i) {
        this.d--;
        long[] jArr = this.a;
        int i2 = this.c;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.b[i] = null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066 A[DONT_INVERT, PHI: r7
  0x0066: PHI (r7v2 int) = (r7v1 int), (r7v3 int) binds: [B:6:0x0026, B:21:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[LOOP:0: B:5:0x0018->B:23:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006b A[SYNTHETIC] */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.b;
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
                        Object obj = objArr[(i << 3) + i4];
                        if (i2 == -1) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i2 != 0) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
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

    public /* synthetic */ em0() {
        this(6);
    }
}
