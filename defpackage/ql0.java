package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ql0 {
    public long[] a;
    public long[] b;
    public Object[] c;
    public int d;
    public int e;
    public int f;

    public final int a(int i) {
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

    public final Object b(long j) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.d;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j2 = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j3 = (((long) i2) * 72340172838076673L) ^ j2;
            for (long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i4) & i3;
                if (this.b[iNumberOfTrailingZeros] == j) {
                    break loop0;
                }
            }
            if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.c[iNumberOfTrailingZeros];
        }
        return null;
    }

    public final void c(int i) {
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
        this.b = new long[iMax];
        this.c = new Object[iMax];
    }

    public final void d(long j, vl0 vl0Var) {
        long j2;
        int i;
        int iNumberOfTrailingZeros;
        int i2;
        byte b = -862048943;
        int iHashCode = Long.hashCode(j) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this.d;
        int i7 = i4 & i6;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = i5;
            int i11 = i8;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = (i7 + (Long.numberOfTrailingZeros(j6) >> 3)) & i6;
                if (this.b[iNumberOfTrailingZeros] == j) {
                    break loop0;
                }
            }
            int i12 = 8;
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int iA = a(i4);
                long j7 = 128;
                long j8 = 255;
                if (this.f != 0 || ((this.a[iA >> 3] >> ((iA & 7) << 3)) & 255) == 254) {
                    j2 = j4;
                    i = 0;
                } else {
                    int i13 = this.d;
                    if (i13 > 8) {
                        i2 = i4;
                        if (Long.compareUnsigned(((long) this.e) * 32, ((long) i13) * 25) <= 0) {
                            long[] jArr2 = this.a;
                            int i14 = this.d;
                            long[] jArr3 = this.b;
                            Object[] objArr = this.c;
                            a01.a(jArr2, i14);
                            int iB = -1;
                            int i15 = 0;
                            while (i15 != i14) {
                                int i16 = i15 >> 3;
                                int i17 = (i15 & 7) << 3;
                                long j9 = (jArr2[i16] >> i17) & 255;
                                if (j9 == j7) {
                                    int i18 = i15;
                                    i15++;
                                    iB = i18;
                                } else if (j9 != 254) {
                                    i15++;
                                } else {
                                    int iHashCode2 = Long.hashCode(jArr3[i15]) * (-862048943);
                                    int i19 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i20 = i19 >>> 7;
                                    int iA2 = a(i20);
                                    int i21 = i20 & i14;
                                    if (((iA2 - i21) & i14) / 8 == ((i15 - i21) & i14) / i12) {
                                        jArr2[i16] = (((long) (i19 & 127)) << i17) | (jArr2[i16] & (~(255 << i17)));
                                        jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i15++;
                                        j7 = 128;
                                    } else {
                                        int i22 = iB;
                                        int i23 = iA2 >> 3;
                                        long j10 = jArr2[i23];
                                        int i24 = (iA2 & 7) << 3;
                                        if (((j10 >> i24) & 255) == 128) {
                                            jArr2[i23] = (j10 & (~(255 << i24))) | (((long) (i19 & 127)) << i24);
                                            jArr2[i16] = (jArr2[i16] & (~(255 << i17))) | (128 << i17);
                                            jArr3[iA2] = jArr3[i15];
                                            jArr3[i15] = 0;
                                            objArr[iA2] = objArr[i15];
                                            objArr[i15] = null;
                                            iB = i15;
                                        } else {
                                            int i25 = i15;
                                            jArr2[i23] = (((long) (i19 & 127)) << i24) | (j10 & (~(255 << i24)));
                                            iB = i22 == -1 ? a01.b(jArr2, i25 + 1, i14) : i22;
                                            jArr3[iB] = jArr3[iA2];
                                            jArr3[iA2] = jArr3[i25];
                                            jArr3[i25] = jArr3[iB];
                                            objArr[iB] = objArr[iA2];
                                            objArr[iA2] = objArr[i25];
                                            objArr[i25] = objArr[iB];
                                            i15 = i25 - 1;
                                        }
                                        jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i15++;
                                        j7 = 128;
                                        i12 = 8;
                                    }
                                }
                            }
                            i = 0;
                            this.f = a01.c(this.d) - this.e;
                        }
                        j2 = j4;
                        iA = a(i2);
                    } else {
                        i2 = i4;
                    }
                    i = 0;
                    int iD = a01.d(this.d);
                    long[] jArr4 = this.a;
                    long[] jArr5 = this.b;
                    Object[] objArr2 = this.c;
                    int i26 = this.d;
                    c(iD);
                    long[] jArr6 = this.a;
                    long[] jArr7 = this.b;
                    Object[] objArr3 = this.c;
                    int i27 = this.d;
                    int i28 = 0;
                    while (i28 < i26) {
                        if (((jArr4[i28 >> 3] >> ((i28 & 7) << 3)) & j8) < 128) {
                            long j11 = jArr5[i28];
                            int iHashCode3 = Long.hashCode(j11) * (-862048943);
                            int i29 = iHashCode3 ^ (iHashCode3 << 16);
                            int iA3 = a(i29 >>> 7);
                            int i30 = iA3 >> 3;
                            int i31 = (iA3 & 7) << 3;
                            long j12 = (((long) (i29 & 127)) << i31) | (jArr6[i30] & (~(255 << i31)));
                            jArr6[i30] = j12;
                            jArr6[(((iA3 - 7) & i27) + (i27 & 7)) >> 3] = j12;
                            jArr7[iA3] = j11;
                            objArr3[iA3] = objArr2[i28];
                        }
                        i28++;
                        jArr4 = jArr4;
                        jArr5 = jArr5;
                        j4 = j4;
                        j8 = 255;
                    }
                    j2 = j4;
                    iA = a(i2);
                }
                iNumberOfTrailingZeros = iA;
                this.e++;
                int i32 = this.f;
                long[] jArr8 = this.a;
                int i33 = iNumberOfTrailingZeros >> 3;
                long j13 = jArr8[i33];
                int i34 = (iNumberOfTrailingZeros & 7) << 3;
                this.f = i32 - (((j13 >> i34) & 255) != 128 ? i : 1);
                int i35 = this.d;
                long j14 = (j13 & (~(255 << i34))) | (j2 << i34);
                jArr8[i33] = j14;
                jArr8[(((iNumberOfTrailingZeros - 7) & i35) + (i35 & 7)) >> 3] = j14;
                break;
            }
            i8 = i11 + 8;
            i7 = (i7 + i8) & i6;
            i4 = i4;
            b = b;
        }
        this.b[iNumberOfTrailingZeros] = j;
        this.c[iNumberOfTrailingZeros] = vl0Var;
    }

    public final boolean equals(Object obj) {
        long[] jArr;
        int i;
        Object[] objArr;
        long[] jArr2;
        int i2;
        int i3;
        long[] jArr3;
        Object[] objArr2;
        long[] jArr4;
        int i4;
        int i5;
        long j;
        int i6;
        int iNumberOfTrailingZeros;
        if (obj == this) {
            return true;
        }
        int i7 = 0;
        if (!(obj instanceof ql0)) {
            return false;
        }
        ql0 ql0Var = (ql0) obj;
        if (ql0Var.e != this.e) {
            return false;
        }
        long[] jArr5 = this.b;
        Object[] objArr3 = this.c;
        long[] jArr6 = this.a;
        int length = jArr6.length - 2;
        if (length < 0) {
            return true;
        }
        int i8 = 0;
        while (true) {
            long j2 = jArr6[i8];
            int i9 = 7;
            long j3 = -9187201950435737472L;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8;
                int i11 = 8 - ((~(i8 - length)) >>> 31);
                while (i7 < i11) {
                    if ((j2 & 255) < 128) {
                        int i12 = (i8 << 3) + i7;
                        long j4 = jArr5[i12];
                        Object obj2 = objArr3[i12];
                        if (obj2 != null) {
                            jArr3 = jArr5;
                            objArr2 = objArr3;
                            jArr4 = jArr6;
                            i4 = length;
                            i5 = i8;
                            j = -9187201950435737472L;
                            if (!obj2.equals(ql0Var.b(j4))) {
                                return false;
                            }
                        } else {
                            if (ql0Var.b(j4) != null) {
                                return false;
                            }
                            int iHashCode = Long.hashCode(j4) * (-862048943);
                            int i13 = iHashCode ^ (iHashCode << 16);
                            int i14 = i13 & 127;
                            int i15 = ql0Var.d;
                            int i16 = (i13 >>> i9) & i15;
                            int i17 = 0;
                            while (true) {
                                long[] jArr7 = ql0Var.a;
                                int i18 = i16 >> 3;
                                jArr3 = jArr5;
                                int i19 = (i16 & 7) << 3;
                                long j5 = jArr7[i18] >>> i19;
                                long j6 = jArr7[i18 + 1] << (64 - i19);
                                objArr2 = objArr3;
                                jArr4 = jArr6;
                                long j7 = j5 | (j6 & ((-i19) >> 63));
                                i4 = length;
                                i5 = i8;
                                long j8 = (((long) i14) * 72340172838076673L) ^ j7;
                                long j9 = (j8 - 72340172838076673L) & (~j8) & (-9187201950435737472L);
                                while (j9 != 0) {
                                    iNumberOfTrailingZeros = (i16 + (Long.numberOfTrailingZeros(j9) >> 3)) & i15;
                                    int i20 = i14;
                                    if (ql0Var.b[iNumberOfTrailingZeros] == j4) {
                                        j = -9187201950435737472L;
                                        break;
                                    }
                                    j9 &= j9 - 1;
                                    i14 = i20;
                                }
                                int i21 = i14;
                                j = -9187201950435737472L;
                                if ((j7 & ((~j7) << 6) & (-9187201950435737472L)) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i17 += 8;
                                i16 = (i16 + i17) & i15;
                                length = i4;
                                objArr3 = objArr2;
                                i8 = i5;
                                jArr5 = jArr3;
                                jArr6 = jArr4;
                                i14 = i21;
                            }
                            if (!(iNumberOfTrailingZeros >= 0)) {
                                return false;
                            }
                        }
                        i6 = 8;
                    } else {
                        jArr3 = jArr5;
                        objArr2 = objArr3;
                        jArr4 = jArr6;
                        i4 = length;
                        i5 = i8;
                        j = j3;
                        i6 = i10;
                    }
                    j2 >>= i6;
                    i7++;
                    i10 = i6;
                    j3 = j;
                    objArr3 = objArr2;
                    i8 = i5;
                    jArr6 = jArr4;
                    i9 = 7;
                    length = i4;
                    jArr5 = jArr3;
                }
                jArr = jArr5;
                objArr = objArr3;
                jArr2 = jArr6;
                i2 = length;
                int i22 = i8;
                i = 0;
                if (i11 != i10) {
                    return true;
                }
                i3 = i22;
            } else {
                jArr = jArr5;
                i = i7;
                objArr = objArr3;
                jArr2 = jArr6;
                i2 = length;
                i3 = i8;
            }
            if (i3 == i2) {
                return true;
            }
            i8 = i3 + 1;
            i7 = i;
            length = i2;
            objArr3 = objArr;
            jArr5 = jArr;
            jArr6 = jArr2;
        }
    }

    public final int hashCode() {
        long[] jArr = this.b;
        Object[] objArr = this.c;
        long[] jArr2 = this.a;
        int length = jArr2.length - 2;
        int i = 0;
        if (length >= 0) {
            int i2 = 0;
            int iHashCode = 0;
            while (true) {
                long j = jArr2[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            long j2 = jArr[i5];
                            Object obj = objArr[i5];
                            iHashCode += (obj != null ? obj.hashCode() : 0) ^ Long.hashCode(j2);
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

    public final String toString() {
        int i;
        int i2;
        if (this.e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        long[] jArr = this.b;
        Object[] objArr = this.c;
        long[] jArr2 = this.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i3 = 0;
            int i4 = 0;
            while (true) {
                long j = jArr2[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((255 & j) < 128) {
                            int i7 = (i3 << 3) + i6;
                            i2 = i3;
                            long j2 = jArr[i7];
                            Object obj = objArr[i7];
                            sb.append(j2);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i4++;
                            if (i4 < this.e) {
                                sb.append(", ");
                            }
                        } else {
                            i2 = i3;
                        }
                        j >>= 8;
                        i6++;
                        i3 = i2;
                    }
                    int i8 = i3;
                    if (i5 != 8) {
                        break;
                    }
                    i = i8;
                } else {
                    i = i3;
                }
                if (i == length) {
                    break;
                }
                i3 = i + 1;
            }
        }
        sb.append('}');
        String string = sb.toString();
        g60.u(string, "s.append('}').toString()");
        return string;
    }
}
