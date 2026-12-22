package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ml0 {
    public long[] a;
    public int[] b;
    public Object[] c;
    public int d;
    public int e;
    public int f;

    public ml0(int i) {
        this.a = a01.a;
        this.b = y50.a;
        this.c = od1.d;
        if (i >= 0) {
            f(a01.f(i));
        } else {
            wk0.K("Capacity must be a positive value.");
            throw null;
        }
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
        j8.c0(this.c, 0, this.d);
        this.f = a01.c(this.d) - this.e;
    }

    public final boolean b(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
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

    public final boolean c(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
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

    public final Object e(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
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
        if (iNumberOfTrailingZeros >= 0) {
            return this.c[iNumberOfTrailingZeros];
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[LOOP:0: B:14:0x0023->B:33:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[EDGE_INSN: B:35:0x0074->B:34:0x0074 BREAK  A[LOOP:0: B:14:0x0023->B:33:0x0071], SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ml0)) {
            return false;
        }
        ml0 ml0Var = (ml0) obj;
        if (ml0Var.e != this.e) {
            return false;
        }
        int[] iArr = this.b;
        Object[] objArr = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            int i5 = iArr[i4];
                            Object obj2 = objArr[i4];
                            if (obj2 == null) {
                                if (ml0Var.e(i5) != null || !ml0Var.c(i5)) {
                                    return false;
                                }
                            } else if (!obj2.equals(ml0Var.e(i5))) {
                                return false;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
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
        this.c = new Object[iMax];
    }

    public final Object g(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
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
        if (iNumberOfTrailingZeros < 0) {
            return null;
        }
        this.e--;
        long[] jArr2 = this.a;
        int i9 = this.d;
        int i10 = iNumberOfTrailingZeros >> 3;
        int i11 = (iNumberOfTrailingZeros & 7) << 3;
        long j4 = (jArr2[i10] & (~(255 << i11))) | (254 << i11);
        jArr2[i10] = j4;
        jArr2[(((iNumberOfTrailingZeros - 7) & i9) + (i9 & 7)) >> 3] = j4;
        Object[] objArr = this.c;
        Object obj = objArr[iNumberOfTrailingZeros];
        objArr[iNumberOfTrailingZeros] = null;
        return obj;
    }

    public final void h(int i, Object obj) {
        long j;
        int i2;
        int iD;
        Object[] objArr;
        int i3;
        ml0 ml0Var = this;
        int i4 = -862048943;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = ml0Var.d;
        int i9 = i6 & i8;
        int i10 = 0;
        loop0: while (true) {
            long[] jArr = ml0Var.a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            int i13 = i10;
            long j2 = (((-i12) >> 63) & (jArr[i11 + 1] << (64 - i12))) | (jArr[i11] >>> i12);
            long j3 = i7;
            long j4 = j2 ^ (j3 * 72340172838076673L);
            for (long j5 = (j4 - 72340172838076673L) & (~j4) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iD = (i9 + (Long.numberOfTrailingZeros(j5) >> 3)) & i8;
                if (ml0Var.b[iD] == i) {
                    ml0Var = ml0Var;
                    break loop0;
                }
            }
            if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                int iD2 = ml0Var.d(i6);
                long j6 = 128;
                long j7 = 255;
                if (ml0Var.f != 0 || ((ml0Var.a[iD2 >> 3] >> ((iD2 & 7) << 3)) & 255) == 254) {
                    ml0Var = ml0Var;
                    j = j3;
                    i2 = 0;
                    iD = iD2;
                } else {
                    int i14 = ml0Var.d;
                    if (i14 > 8) {
                        j = j3;
                        if (Long.compareUnsigned(((long) ml0Var.e) * 32, ((long) i14) * 25) <= 0) {
                            long[] jArr2 = ml0Var.a;
                            int i15 = ml0Var.d;
                            int[] iArr = ml0Var.b;
                            Object[] objArr2 = ml0Var.c;
                            a01.a(jArr2, i15);
                            int i16 = -1;
                            int i17 = 0;
                            while (i17 != i15) {
                                int i18 = i17 >> 3;
                                int i19 = (i17 & 7) << 3;
                                long j8 = (jArr2[i18] >> i19) & 255;
                                if (j8 == j6) {
                                    int i20 = i17;
                                    i17++;
                                    i16 = i20;
                                } else if (j8 != 254) {
                                    i17++;
                                } else {
                                    int iHashCode2 = Integer.hashCode(iArr[i17]) * i4;
                                    int i21 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i22 = i21 >>> 7;
                                    int iD3 = ml0Var.d(i22);
                                    int i23 = i22 & i15;
                                    if (((iD3 - i23) & i15) / 8 == ((i17 - i23) & i15) / 8) {
                                        jArr2[i18] = (jArr2[i18] & (~(255 << i19))) | (((long) (i21 & 127)) << i19);
                                        jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i17++;
                                        i16 = i16;
                                        i4 = -862048943;
                                    } else {
                                        int i24 = i16;
                                        int i25 = i17;
                                        int i26 = iD3 >> 3;
                                        long j9 = jArr2[i26];
                                        int i27 = (iD3 & 7) << 3;
                                        if (((j9 >> i27) & 255) == 128) {
                                            jArr2[i26] = (j9 & (~(255 << i27))) | (((long) (i21 & 127)) << i27);
                                            jArr2[i18] = (jArr2[i18] & (~(255 << i19))) | (128 << i19);
                                            iArr[iD3] = iArr[i25];
                                            iArr[i25] = 0;
                                            objArr2[iD3] = objArr2[i25];
                                            objArr2[i25] = null;
                                            i3 = i25;
                                            objArr = objArr2;
                                        } else {
                                            objArr = objArr2;
                                            jArr2[i26] = (((long) (i21 & 127)) << i27) | (j9 & (~(255 << i27)));
                                            int iB = i24 == -1 ? a01.b(jArr2, i25 + 1, i15) : i24;
                                            iArr[iB] = iArr[iD3];
                                            iArr[iD3] = iArr[i25];
                                            iArr[i25] = iArr[iB];
                                            objArr[iB] = objArr[iD3];
                                            objArr[iD3] = objArr[i25];
                                            objArr[i25] = objArr[iB];
                                            i3 = i25 - 1;
                                            i25 = iB;
                                        }
                                        jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i17 = i3 + 1;
                                        i4 = -862048943;
                                        ml0Var = this;
                                        i16 = i25;
                                        objArr2 = objArr;
                                    }
                                    j6 = 128;
                                }
                            }
                            ml0Var = ml0Var;
                            i2 = 0;
                            ml0Var.f = a01.c(ml0Var.d) - ml0Var.e;
                        }
                        iD = ml0Var.d(i6);
                    } else {
                        j = j3;
                    }
                    i2 = 0;
                    int iD4 = a01.d(ml0Var.d);
                    long[] jArr3 = ml0Var.a;
                    int[] iArr2 = ml0Var.b;
                    Object[] objArr3 = ml0Var.c;
                    int i28 = ml0Var.d;
                    ml0Var.f(iD4);
                    long[] jArr4 = ml0Var.a;
                    int[] iArr3 = ml0Var.b;
                    Object[] objArr4 = ml0Var.c;
                    int i29 = ml0Var.d;
                    int i30 = 0;
                    while (i30 < i28) {
                        if (((jArr3[i30 >> 3] >> ((i30 & 7) << 3)) & j7) < 128) {
                            int i31 = iArr2[i30];
                            int iHashCode3 = Integer.hashCode(i31) * (-862048943);
                            int i32 = iHashCode3 ^ (iHashCode3 << 16);
                            int iD5 = ml0Var.d(i32 >>> 7);
                            long j10 = i32 & 127;
                            int i33 = iD5 >> 3;
                            int i34 = (iD5 & 7) << 3;
                            long j11 = (jArr4[i33] & (~(255 << i34))) | (j10 << i34);
                            jArr4[i33] = j11;
                            jArr4[(((iD5 - 7) & i29) + (i29 & 7)) >> 3] = j11;
                            iArr3[iD5] = i31;
                            objArr4[iD5] = objArr3[i30];
                        }
                        i30++;
                        jArr3 = jArr3;
                        iArr2 = iArr2;
                        j7 = 255;
                    }
                    iD = ml0Var.d(i6);
                }
                ml0Var.e++;
                int i35 = ml0Var.f;
                long[] jArr5 = ml0Var.a;
                int i36 = iD >> 3;
                long j12 = jArr5[i36];
                int i37 = (iD & 7) << 3;
                ml0Var.f = i35 - (((j12 >> i37) & 255) != 128 ? i2 : 1);
                int i38 = ml0Var.d;
                long j13 = (j12 & (~(255 << i37))) | (j << i37);
                jArr5[i36] = j13;
                jArr5[(((iD - 7) & i38) + (i38 & 7)) >> 3] = j13;
                break;
            }
            i10 = i13 + 8;
            i9 = (i9 + i10) & i8;
            ml0Var = ml0Var;
        }
        ml0Var.b[iD] = i;
        ml0Var.c[iD] = obj;
    }

    public final int hashCode() {
        int[] iArr = this.b;
        Object[] objArr = this.c;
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
                            Object obj = objArr[i5];
                            iHashCode += (obj != null ? obj.hashCode() : 0) ^ Integer.hashCode(i6);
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

    /* JADX WARN: Code duplicated, block: B:23:0x006a A[DONT_INVERT, PHI: r8
  0x006a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:22:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:9:0x001e->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[EDGE_INSN: B:28:0x006f->B:25:0x006f BREAK  A[LOOP:0: B:9:0x001e->B:24:0x006c], SYNTHETIC] */
    public final String toString() {
        if (this.e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.b;
        Object[] objArr = this.c;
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
                            Object obj = objArr[i5];
                            sb.append(i6);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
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

    public /* synthetic */ ml0() {
        this(6);
    }
}
