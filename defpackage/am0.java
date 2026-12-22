package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class am0 {
    public long[] a;
    public Object[] b;
    public Object[] c;
    public int d;
    public int e;
    public int f;

    public am0(int i) {
        this.a = a01.a;
        Object[] objArr = od1.d;
        this.b = objArr;
        this.c = objArr;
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
        j8.c0(this.b, 0, this.d);
        this.f = a01.c(this.d) - this.e;
    }

    public final boolean b(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.d;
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

    public final int c(int i) {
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

    public final int d(Object obj) {
        long j;
        int i;
        int i2;
        int i3 = -862048943;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 >>> 7;
        int i6 = i4 & 127;
        int i7 = this.d;
        int i8 = i5 & i7;
        int i9 = 0;
        while (true) {
            long[] jArr = this.a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j2 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j3 = i6;
            int i12 = i6;
            long j4 = j2 ^ (j3 * 72340172838076673L);
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                int iNumberOfTrailingZeros = (i8 + (Long.numberOfTrailingZeros(j5) >> 3)) & i7;
                if (g60.p(this.b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            int i13 = 8;
            if ((((~j2) << 6) & j2 & (-9187201950435737472L)) != 0) {
                int iC = c(i5);
                long j6 = 128;
                long j7 = 255;
                if (this.f != 0 || ((this.a[iC >> 3] >> ((iC & 7) << 3)) & 255) == 254) {
                    j = j3;
                    i = 0;
                } else {
                    int i14 = this.d;
                    if (i14 <= 8 || Long.compareUnsigned(((long) this.e) * 32, ((long) i14) * 25) > 0) {
                        j = j3;
                        i = 0;
                        int iD = a01.d(this.d);
                        long[] jArr2 = this.a;
                        Object[] objArr = this.b;
                        Object[] objArr2 = this.c;
                        int i15 = this.d;
                        f(iD);
                        long[] jArr3 = this.a;
                        Object[] objArr3 = this.b;
                        Object[] objArr4 = this.c;
                        int i16 = this.d;
                        int i17 = 0;
                        while (i17 < i15) {
                            if (((jArr2[i17 >> 3] >> ((i17 & 7) << 3)) & j7) < 128) {
                                Object obj2 = objArr[i17];
                                int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                int i18 = iHashCode2 ^ (iHashCode2 << 16);
                                int iC2 = c(i18 >>> 7);
                                long j8 = i18 & 127;
                                int i19 = iC2 >> 3;
                                int i20 = (iC2 & 7) << 3;
                                long j9 = (jArr3[i19] & (~(255 << i20))) | (j8 << i20);
                                jArr3[i19] = j9;
                                jArr3[(((iC2 - 7) & i16) + (i16 & 7)) >> 3] = j9;
                                objArr3[iC2] = obj2;
                                objArr4[iC2] = objArr2[i17];
                            }
                            i17++;
                            jArr2 = jArr2;
                            objArr = objArr;
                            j7 = 255;
                        }
                    } else {
                        long[] jArr4 = this.a;
                        int i21 = this.d;
                        Object[] objArr5 = this.b;
                        Object[] objArr6 = this.c;
                        a01.a(jArr4, i21);
                        int i22 = 0;
                        int iB = -1;
                        while (i22 != i21) {
                            int i23 = i22 >> 3;
                            int i24 = (i22 & 7) << 3;
                            long j10 = (jArr4[i23] >> i24) & 255;
                            if (j10 == j6) {
                                iB = i22;
                                i22++;
                            } else if (j10 != 254) {
                                i22++;
                            } else {
                                Object obj3 = objArr5[i22];
                                int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i3;
                                int i25 = iHashCode3 ^ (iHashCode3 << 16);
                                int i26 = i25 >>> 7;
                                int iC3 = c(i26);
                                int i27 = i26 & i21;
                                if (((iC3 - i27) & i21) / 8 == ((i22 - i27) & i21) / i13) {
                                    jArr4[i23] = (((long) (i25 & 127)) << i24) | (jArr4[i23] & (~(255 << i24)));
                                    jArr4[jArr4.length - 1] = jArr4[0];
                                    i22++;
                                    i13 = 8;
                                    i3 = -862048943;
                                } else {
                                    int i28 = i22;
                                    int i29 = iC3 >> 3;
                                    long j11 = jArr4[i29];
                                    int i30 = (iC3 & 7) << 3;
                                    if (((j11 >> i30) & 255) == j6) {
                                        jArr4[i29] = (((long) (i25 & 127)) << i30) | (j11 & (~(255 << i30)));
                                        jArr4[i23] = (jArr4[i23] & (~(255 << i24))) | (128 << i24);
                                        objArr5[iC3] = objArr5[i28];
                                        objArr5[i28] = null;
                                        objArr6[iC3] = objArr6[i28];
                                        objArr6[i28] = null;
                                        i2 = i28;
                                        iB = i2;
                                    } else {
                                        jArr4[i29] = (((long) (i25 & 127)) << i30) | (j11 & (~(255 << i30)));
                                        int i31 = iB;
                                        iB = i31 == -1 ? a01.b(jArr4, i28 + 1, i21) : i31;
                                        objArr5[iB] = objArr5[iC3];
                                        objArr5[iC3] = objArr5[i28];
                                        objArr5[i28] = objArr5[iB];
                                        objArr6[iB] = objArr6[iC3];
                                        objArr6[iC3] = objArr6[i28];
                                        objArr6[i28] = objArr6[iB];
                                        i2 = i28 - 1;
                                    }
                                    jArr4[jArr4.length - 1] = jArr4[0];
                                    i22 = i2 + 1;
                                    j3 = j3;
                                    i13 = 8;
                                    i3 = -862048943;
                                    j6 = 128;
                                }
                            }
                        }
                        j = j3;
                        i = 0;
                        this.f = a01.c(this.d) - this.e;
                    }
                    iC = c(i5);
                }
                this.e++;
                int i32 = this.f;
                long[] jArr5 = this.a;
                int i33 = iC >> 3;
                long j12 = jArr5[i33];
                int i34 = (iC & 7) << 3;
                this.f = i32 - (((j12 >> i34) & 255) != 128 ? i : 1);
                int i35 = this.d;
                long j13 = (j12 & (~(255 << i34))) | (j << i34);
                jArr5[i33] = j13;
                jArr5[(((iC - 7) & i35) + (i35 & 7)) >> 3] = j13;
                return ~iC;
            }
            i9 += 8;
            i8 = (i8 + i9) & i7;
            i6 = i12;
            i3 = -862048943;
        }
    }

    public final Object e(Object obj) {
        int iNumberOfTrailingZeros;
        int i = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = i2 >>> 7;
        loop0: while (true) {
            int i6 = i5 & i4;
            long[] jArr = this.a;
            int i7 = i6 >> 3;
            int i8 = (i6 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i4;
                if (g60.p(this.b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i += 8;
            i5 = i6 + i;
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
        if (!(obj instanceof am0)) {
            return false;
        }
        am0 am0Var = (am0) obj;
        if (am0Var.e != this.e) {
            return false;
        }
        Object[] objArr = this.b;
        Object[] objArr2 = this.c;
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
                            Object obj2 = objArr[i4];
                            Object obj3 = objArr2[i4];
                            if (obj3 == null) {
                                if (am0Var.e(obj2) != null || !am0Var.b(obj2)) {
                                    return false;
                                }
                            } else if (!obj3.equals(am0Var.e(obj2))) {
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
        this.b = new Object[iMax];
        this.c = new Object[iMax];
    }

    public final Object g(Object obj) {
        int iNumberOfTrailingZeros;
        int i = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = i2 >>> 7;
        loop0: while (true) {
            int i6 = i5 & i4;
            long[] jArr = this.a;
            int i7 = i6 >> 3;
            int i8 = (i6 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i4;
                if (g60.p(this.b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i += 8;
            i5 = i6 + i;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return h(iNumberOfTrailingZeros);
        }
        return null;
    }

    public final Object h(int i) {
        this.e--;
        long[] jArr = this.a;
        int i2 = this.d;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.b[i] = null;
        Object[] objArr = this.c;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    public final int hashCode() {
        Object[] objArr = this.b;
        Object[] objArr2 = this.c;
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
                            Object obj = objArr[i5];
                            Object obj2 = objArr2[i5];
                            iHashCode += (obj2 != null ? obj2.hashCode() : 0) ^ (obj != null ? obj.hashCode() : 0);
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

    public final void i(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD < 0) {
            iD = ~iD;
        }
        this.b[iD] = obj;
        this.c[iD] = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070 A[DONT_INVERT, PHI: r8
  0x0070: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:25:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0072 A[LOOP:0: B:9:0x001e->B:27:0x0072, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0075 A[EDGE_INSN: B:31:0x0075->B:28:0x0075 BREAK  A[LOOP:0: B:9:0x001e->B:27:0x0072], SYNTHETIC] */
    public final String toString() {
        if (this.e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.b;
        Object[] objArr2 = this.c;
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
                            Object obj = objArr[i5];
                            Object obj2 = objArr2[i5];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            if (obj2 == this) {
                                obj2 = "(this)";
                            }
                            sb.append(obj2);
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

    public /* synthetic */ am0() {
        this(6);
    }
}
