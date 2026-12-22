package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class ul0 {
    public long[] a;
    public Object[] b;
    public int[] c;
    public int d;
    public int e;
    public int f;

    public ul0(int i) {
        this.a = a01.a;
        this.b = od1.d;
        this.c = y50.a;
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
        long j;
        int i;
        int i2 = -862048943;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this.d;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j2 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j3 = i5;
            int i11 = i5;
            long j4 = j2 ^ (j3 * 72340172838076673L);
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                int iNumberOfTrailingZeros = (i7 + (Long.numberOfTrailingZeros(j5) >> 3)) & i6;
                if (g60.p(this.b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            int i12 = 8;
            if ((((~j2) << 6) & j2 & (-9187201950435737472L)) != 0) {
                int iA = a(i4);
                long j6 = 128;
                long j7 = 255;
                if (this.f != 0 || ((this.a[iA >> 3] >> ((iA & 7) << 3)) & 255) == 254) {
                    j = j3;
                    i = 0;
                } else {
                    int i13 = this.d;
                    if (i13 <= 8 || Long.compareUnsigned(((long) this.e) * 32, ((long) i13) * 25) > 0) {
                        j = j3;
                        i = 0;
                        int iD = a01.d(this.d);
                        long[] jArr2 = this.a;
                        Object[] objArr = this.b;
                        int[] iArr = this.c;
                        int i14 = this.d;
                        d(iD);
                        long[] jArr3 = this.a;
                        Object[] objArr2 = this.b;
                        int[] iArr2 = this.c;
                        int i15 = this.d;
                        int i16 = 0;
                        while (i16 < i14) {
                            if (((jArr2[i16 >> 3] >> ((i16 & 7) << 3)) & j7) < 128) {
                                Object obj2 = objArr[i16];
                                int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                int i17 = iHashCode2 ^ (iHashCode2 << 16);
                                int iA2 = a(i17 >>> 7);
                                long j8 = i17 & 127;
                                int i18 = iA2 >> 3;
                                int i19 = (iA2 & 7) << 3;
                                long j9 = (jArr3[i18] & (~(255 << i19))) | (j8 << i19);
                                jArr3[i18] = j9;
                                jArr3[(((iA2 - 7) & i15) + (i15 & 7)) >> 3] = j9;
                                objArr2[iA2] = obj2;
                                iArr2[iA2] = iArr[i16];
                            }
                            i16++;
                            jArr2 = jArr2;
                            objArr = objArr;
                            j7 = 255;
                        }
                    } else {
                        long[] jArr4 = this.a;
                        int i20 = this.d;
                        Object[] objArr3 = this.b;
                        int[] iArr3 = this.c;
                        a01.a(jArr4, i20);
                        int i21 = 0;
                        int iB = -1;
                        while (i21 != i20) {
                            int i22 = i21 >> 3;
                            int i23 = (i21 & 7) << 3;
                            long j10 = (jArr4[i22] >> i23) & 255;
                            if (j10 == j6) {
                                iB = i21;
                                i21++;
                            } else if (j10 != 254) {
                                i21++;
                            } else {
                                Object obj3 = objArr3[i21];
                                int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i2;
                                int i24 = iHashCode3 ^ (iHashCode3 << 16);
                                int i25 = i24 >>> 7;
                                int iA3 = a(i25);
                                int i26 = i25 & i20;
                                if (((iA3 - i26) & i20) / 8 == ((i21 - i26) & i20) / i12) {
                                    jArr4[i22] = (((long) (i24 & 127)) << i23) | (jArr4[i22] & (~(255 << i23)));
                                    jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i21++;
                                    i12 = 8;
                                    i2 = -862048943;
                                } else {
                                    int i27 = i21;
                                    int i28 = iA3 >> 3;
                                    long j11 = jArr4[i28];
                                    int i29 = (iA3 & 7) << 3;
                                    if (((j11 >> i29) & 255) == j6) {
                                        jArr4[i28] = (((long) (i24 & 127)) << i29) | (j11 & (~(255 << i29)));
                                        jArr4[i22] = (jArr4[i22] & (~(255 << i23))) | (128 << i23);
                                        objArr3[iA3] = objArr3[i27];
                                        objArr3[i27] = null;
                                        iArr3[iA3] = iArr3[i27];
                                        iArr3[i27] = 0;
                                        iB = i27;
                                    } else {
                                        jArr4[i28] = (((long) (i24 & 127)) << i29) | (j11 & (~(255 << i29)));
                                        int i30 = iB;
                                        iB = i30 == -1 ? a01.b(jArr4, i27 + 1, i20) : i30;
                                        objArr3[iB] = objArr3[iA3];
                                        objArr3[iA3] = objArr3[i27];
                                        objArr3[i27] = objArr3[iB];
                                        iArr3[iB] = iArr3[iA3];
                                        iArr3[iA3] = iArr3[i27];
                                        iArr3[i27] = iArr3[iB];
                                        i27--;
                                    }
                                    jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i21 = i27 + 1;
                                    j3 = j3;
                                    i12 = 8;
                                    i2 = -862048943;
                                    j6 = 128;
                                }
                            }
                        }
                        j = j3;
                        i = 0;
                        this.f = a01.c(this.d) - this.e;
                    }
                    iA = a(i4);
                }
                this.e++;
                int i31 = this.f;
                long[] jArr5 = this.a;
                int i32 = iA >> 3;
                long j12 = jArr5[i32];
                int i33 = (iA & 7) << 3;
                this.f = i31 - (((j12 >> i33) & 255) != 128 ? i : 1);
                int i34 = this.d;
                long j13 = (j12 & (~(255 << i33))) | (j << i33);
                jArr5[i32] = j13;
                jArr5[(((iA - 7) & i34) + (i34 & 7)) >> 3] = j13;
                return ~iA;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
            i5 = i11;
            i2 = -862048943;
        }
    }

    public final int c(Object obj) {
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
        this.c = new int[iMax];
    }

    public final void e(int i) {
        this.e--;
        long[] jArr = this.a;
        int i2 = this.d;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.b[i] = null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x007d A[LOOP:0: B:14:0x0023->B:30:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0080 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ul0)) {
            return false;
        }
        ul0 ul0Var = (ul0) obj;
        if (ul0Var.e != this.e) {
            return false;
        }
        Object[] objArr = this.b;
        int[] iArr = this.c;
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
                            Object obj2 = objArr[i4];
                            int i5 = iArr[i4];
                            int iC = ul0Var.c(obj2);
                            if (iC < 0) {
                                throw new NoSuchElementException("There is no key " + obj2 + " in the map");
                            }
                            if (i5 != ul0Var.c[iC]) {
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

    public final void f(int i, Object obj) {
        int iB = b(obj);
        if (iB < 0) {
            iB = ~iB;
        }
        this.b[iB] = obj;
        this.c[iB] = i;
    }

    public final int hashCode() {
        Object[] objArr = this.b;
        int[] iArr = this.c;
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
                            iHashCode += Integer.hashCode(iArr[i5]) ^ (obj != null ? obj.hashCode() : 0);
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
        Object[] objArr = this.b;
        int[] iArr = this.c;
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
                            int i6 = iArr[i5];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(i6);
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

    public /* synthetic */ ul0() {
        this(6);
    }
}
