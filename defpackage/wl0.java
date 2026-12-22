package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class wl0 {
    public long[] a = a01.a;
    public Object[] b = od1.d;
    public long[] c = de0.a;
    public int d;
    public int e;
    public int f;

    public wl0(int i) {
        if (i >= 0) {
            d(a01.f(i));
        } else {
            wk0.K("Capacity must be a positive value.");
            throw null;
        }
    }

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

    public final int b(Object obj) {
        int i = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = i2 >>> 7;
        while (true) {
            int i6 = i5 & i4;
            long[] jArr = this.a;
            int i7 = i6 >> 3;
            int i8 = (i6 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i4;
                if (g60.p(this.b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i += 8;
            i5 = i6 + i;
        }
    }

    public final long c(Object obj) {
        int iB = b(obj);
        if (iB >= 0) {
            return this.c[iB];
        }
        throw new NoSuchElementException("There is no key " + obj + " in the map");
    }

    public final void d(int i) {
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
        this.c = new long[iMax];
    }

    public final void e(long j, Object obj) {
        long j2;
        int i;
        int i2;
        long[] jArr;
        int i3;
        wl0 wl0Var = this;
        int i4 = -862048943;
        int iHashCode = obj.hashCode() * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = wl0Var.d;
        int i9 = i6 & i8;
        int i10 = 0;
        loop0: while (true) {
            long[] jArr2 = wl0Var.a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            int i13 = i10;
            long j3 = (((-i12) >> 63) & (jArr2[i11 + 1] << (64 - i12))) | (jArr2[i11] >>> i12);
            long j4 = i7;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j6) >> 3)) & i8;
                if (g60.p(wl0Var.b[iNumberOfTrailingZeros], obj)) {
                    wl0Var = wl0Var;
                    i2 = iNumberOfTrailingZeros;
                    break loop0;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                int iA = wl0Var.a(i6);
                long j7 = 128;
                long j8 = 255;
                if (wl0Var.f != 0 || ((wl0Var.a[iA >> 3] >> ((iA & 7) << 3)) & 255) == 254) {
                    wl0Var = wl0Var;
                    j2 = j4;
                    i = 0;
                } else {
                    int i14 = wl0Var.d;
                    if (i14 > 8) {
                        j2 = j4;
                        if (Long.compareUnsigned(((long) wl0Var.e) * 32, ((long) i14) * 25) <= 0) {
                            long[] jArr3 = wl0Var.a;
                            int i15 = wl0Var.d;
                            Object[] objArr = wl0Var.b;
                            long[] jArr4 = wl0Var.c;
                            a01.a(jArr3, i15);
                            int i16 = -1;
                            int i17 = 0;
                            while (i17 != i15) {
                                int i18 = i17 >> 3;
                                int i19 = (i17 & 7) << 3;
                                long j9 = (jArr3[i18] >> i19) & 255;
                                if (j9 == j7) {
                                    int i20 = i17;
                                    i17++;
                                    i16 = i20;
                                } else if (j9 != 254) {
                                    i17++;
                                } else {
                                    Object obj2 = objArr[i17];
                                    int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i4;
                                    int i21 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i22 = i21 >>> 7;
                                    int iA2 = wl0Var.a(i22);
                                    int i23 = i22 & i15;
                                    if (((iA2 - i23) & i15) / 8 == ((i17 - i23) & i15) / 8) {
                                        jArr3[i18] = (jArr3[i18] & (~(255 << i19))) | (((long) (i21 & 127)) << i19);
                                        jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i17++;
                                        i16 = i16;
                                        i4 = -862048943;
                                    } else {
                                        int i24 = i16;
                                        int i25 = i17;
                                        int i26 = iA2 >> 3;
                                        long j10 = jArr3[i26];
                                        int i27 = (iA2 & 7) << 3;
                                        if (((j10 >> i27) & 255) == 128) {
                                            jArr3[i26] = (j10 & (~(255 << i27))) | (((long) (i21 & 127)) << i27);
                                            jArr3[i18] = (jArr3[i18] & (~(255 << i19))) | (128 << i19);
                                            objArr[iA2] = objArr[i25];
                                            objArr[i25] = null;
                                            jArr4[iA2] = jArr4[i25];
                                            jArr4[i25] = 0;
                                            i3 = i25;
                                            jArr = jArr4;
                                        } else {
                                            jArr = jArr4;
                                            jArr3[i26] = (((long) (i21 & 127)) << i27) | (j10 & (~(255 << i27)));
                                            int iB = i24 == -1 ? a01.b(jArr3, i25 + 1, i15) : i24;
                                            objArr[iB] = objArr[iA2];
                                            objArr[iA2] = objArr[i25];
                                            objArr[i25] = objArr[iB];
                                            jArr[iB] = jArr[iA2];
                                            jArr[iA2] = jArr[i25];
                                            jArr[i25] = jArr[iB];
                                            i3 = i25 - 1;
                                            i25 = iB;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i17 = i3 + 1;
                                        i4 = -862048943;
                                        wl0Var = this;
                                        i16 = i25;
                                        jArr4 = jArr;
                                    }
                                    j7 = 128;
                                }
                            }
                            wl0Var = wl0Var;
                            i = 0;
                            wl0Var.f = a01.c(wl0Var.d) - wl0Var.e;
                        }
                        iA = wl0Var.a(i6);
                    } else {
                        j2 = j4;
                    }
                    i = 0;
                    int iD = a01.d(wl0Var.d);
                    long[] jArr5 = wl0Var.a;
                    Object[] objArr2 = wl0Var.b;
                    long[] jArr6 = wl0Var.c;
                    int i28 = wl0Var.d;
                    wl0Var.d(iD);
                    long[] jArr7 = wl0Var.a;
                    Object[] objArr3 = wl0Var.b;
                    long[] jArr8 = wl0Var.c;
                    int i29 = wl0Var.d;
                    int i30 = 0;
                    while (i30 < i28) {
                        if (((jArr5[i30 >> 3] >> ((i30 & 7) << 3)) & j8) < 128) {
                            Object obj3 = objArr2[i30];
                            int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * (-862048943);
                            int i31 = iHashCode3 ^ (iHashCode3 << 16);
                            int iA3 = wl0Var.a(i31 >>> 7);
                            long j11 = i31 & 127;
                            int i32 = iA3 >> 3;
                            int i33 = (iA3 & 7) << 3;
                            long j12 = (jArr7[i32] & (~(255 << i33))) | (j11 << i33);
                            jArr7[i32] = j12;
                            jArr7[(((iA3 - 7) & i29) + (i29 & 7)) >> 3] = j12;
                            objArr3[iA3] = obj3;
                            jArr8[iA3] = jArr6[i30];
                        }
                        i30++;
                        jArr5 = jArr5;
                        objArr2 = objArr2;
                        j8 = 255;
                    }
                    iA = wl0Var.a(i6);
                }
                wl0Var.e++;
                int i34 = wl0Var.f;
                long[] jArr9 = wl0Var.a;
                int i35 = iA >> 3;
                long j13 = jArr9[i35];
                int i36 = (iA & 7) << 3;
                wl0Var.f = i34 - (((j13 >> i36) & 255) != 128 ? i : 1);
                int i37 = wl0Var.d;
                long j14 = (j13 & (~(255 << i36))) | (j2 << i36);
                jArr9[i35] = j14;
                jArr9[(((iA - 7) & i37) + (i37 & 7)) >> 3] = j14;
                i2 = ~iA;
                break;
            }
            i10 = i13 + 8;
            i9 = (i9 + i10) & i8;
            wl0Var = wl0Var;
        }
        if (i2 < 0) {
            i2 = ~i2;
        }
        wl0Var.b[i2] = obj;
        wl0Var.c[i2] = j;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0060 A[LOOP:0: B:14:0x0023->B:26:0x0060, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0063 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wl0)) {
            return false;
        }
        wl0 wl0Var = (wl0) obj;
        if (wl0Var.e != this.e) {
            return false;
        }
        Object[] objArr = this.b;
        long[] jArr = this.c;
        long[] jArr2 = this.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr2[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            if (jArr[i4] != wl0Var.c(objArr[i4])) {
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

    public final int hashCode() {
        Object[] objArr = this.b;
        long[] jArr = this.c;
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
                            Object obj = objArr[i5];
                            iHashCode += (obj != null ? obj.hashCode() : 0) ^ Long.hashCode(jArr[i5]);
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
        Object[] objArr = this.b;
        long[] jArr = this.c;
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
                            Object obj = objArr[i7];
                            i2 = i3;
                            long j2 = jArr[i7];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(j2);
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
