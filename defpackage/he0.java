package defpackage;

import androidx.compose.ui.platform.AndroidComposeView;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class he0 extends vs0 implements ej0, cl0 {
    public boolean i;
    public boolean j;
    public boolean k;
    public final ie0 l = new ie0(0, this);
    public tl0 m;
    public tl0 n;

    public static void n0(un0 un0Var) {
        m80 m80Var;
        un0 un0Var2 = un0Var.p;
        l80 l80Var = un0Var2 != null ? un0Var2.o : null;
        l80 l80Var2 = un0Var.o;
        if (!g60.p(l80Var, l80Var2)) {
            l80Var2.C.r.v.f();
            return;
        }
        i2 i2VarD = l80Var2.C.r.d();
        if (i2VarD == null || (m80Var = ((r80) i2VarD).v) == null) {
            return;
        }
        m80Var.f();
    }

    @Override // defpackage.ej0
    public final dj0 O(int i, int i2, Map map, ex exVar) {
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new fe0(i, i2, map, exVar, this);
        }
        g60.Z("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    public abstract int U(z30 z30Var);

    public final void W(xs0 xs0Var) {
        tl0 tl0Var;
        tl0 tl0Var2;
        he0 he0VarK0;
        xq0 snapshotObserver;
        Object[] objArr;
        float[] fArr;
        long[] jArr;
        tl0 tl0Var3;
        long[] jArr2;
        int i;
        int i2;
        long j;
        int i3;
        int i4;
        int i5;
        long j2;
        int i6;
        int i7;
        float[] fArr2;
        int i8;
        float[] fArr3;
        if (!this.k && xs0Var.d.c() != null) {
            tl0 tl0Var4 = this.n;
            if (tl0Var4 == null) {
                tl0Var4 = new tl0();
                this.n = tl0Var4;
            }
            tl0 tl0Var5 = this.m;
            if (tl0Var5 == null) {
                tl0Var5 = new tl0();
                this.m = tl0Var5;
            }
            Object[] objArr2 = tl0Var5.b;
            float[] fArr4 = tl0Var5.c;
            long[] jArr3 = tl0Var5.a;
            int length = jArr3.length - 2;
            char c = 7;
            long j3 = -9187201950435737472L;
            int i9 = 8;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j4 = jArr3[i10];
                    if ((((~j4) << c) & j4 & j3) != j3) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        int i12 = 0;
                        while (i12 < i11) {
                            if ((j4 & 255) < 128) {
                                int i13 = (i10 << 3) + i12;
                                Object obj = objArr2[i13];
                                float f = fArr4[i13];
                                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                                int i14 = iHashCode ^ (iHashCode << 16);
                                int i15 = i14 >>> 7;
                                int i16 = i14 & 127;
                                int i17 = tl0Var4.d;
                                int i18 = i15 & i17;
                                int i19 = 0;
                                while (true) {
                                    long[] jArr4 = tl0Var4.a;
                                    int i20 = i18 >> 3;
                                    jArr2 = jArr3;
                                    int i21 = (i18 & 7) << 3;
                                    long j5 = (jArr4[i20] >>> i21) | ((jArr4[i20 + 1] << (64 - i21)) & ((-i21) >> 63));
                                    long j6 = i16;
                                    i3 = i11;
                                    i4 = i12;
                                    long j7 = j5 ^ (j6 * 72340172838076673L);
                                    long j8 = (j7 - 72340172838076673L) & (~j7) & (-9187201950435737472L);
                                    while (j8 != 0) {
                                        int iNumberOfTrailingZeros = (i18 + (Long.numberOfTrailingZeros(j8) >> 3)) & i17;
                                        int i22 = i16;
                                        if (g60.p(tl0Var4.b[iNumberOfTrailingZeros], obj)) {
                                            tl0Var3 = tl0Var4;
                                            tl0Var5 = tl0Var5;
                                            i = length;
                                            i5 = i10;
                                            j = j4;
                                            i6 = iNumberOfTrailingZeros;
                                            break;
                                        }
                                        j8 &= j8 - 1;
                                        i16 = i22;
                                    }
                                    int i23 = i16;
                                    if ((j5 & ((~j5) << 6) & (-9187201950435737472L)) != 0) {
                                        int iB = tl0Var4.b(i15);
                                        if (tl0Var4.f != 0 || ((tl0Var4.a[iB >> 3] >> ((iB & 7) << 3)) & 255) == 254) {
                                            j2 = j6;
                                            tl0Var3 = tl0Var4;
                                            tl0Var5 = tl0Var5;
                                            i = length;
                                            i5 = i10;
                                            j = j4;
                                        } else {
                                            int i24 = tl0Var4.d;
                                            if (i24 <= 8 || Long.compareUnsigned(((long) tl0Var4.e) * 32, ((long) i24) * 25) > 0) {
                                                j2 = j6;
                                                tl0Var3 = tl0Var4;
                                                i = length;
                                                i7 = i15;
                                                i5 = i10;
                                                j = j4;
                                                int i25 = 0;
                                                int iD = a01.d(tl0Var3.d);
                                                long[] jArr5 = tl0Var3.a;
                                                Object[] objArr3 = tl0Var3.b;
                                                float[] fArr5 = tl0Var3.c;
                                                int i26 = tl0Var3.d;
                                                tl0Var3.d(iD);
                                                long[] jArr6 = tl0Var3.a;
                                                Object[] objArr4 = tl0Var3.b;
                                                float[] fArr6 = tl0Var3.c;
                                                int i27 = tl0Var3.d;
                                                int i28 = 0;
                                                while (i28 < i26) {
                                                    if (((jArr5[i28 >> 3] >> ((i28 & 7) << 3)) & 255) < 128) {
                                                        Object obj2 = objArr3[i28];
                                                        int iHashCode2 = (obj2 != null ? obj2.hashCode() : i25) * (-862048943);
                                                        int i29 = iHashCode2 ^ (iHashCode2 << 16);
                                                        int iB2 = tl0Var3.b(i29 >>> 7);
                                                        fArr2 = fArr6;
                                                        long j9 = i29 & 127;
                                                        int i30 = iB2 >> 3;
                                                        int i31 = (iB2 & 7) << 3;
                                                        long j10 = (jArr6[i30] & (~(255 << i31))) | (j9 << i31);
                                                        jArr6[i30] = j10;
                                                        jArr6[(((iB2 - 7) & i27) + (i27 & 7)) >> 3] = j10;
                                                        objArr4[iB2] = obj2;
                                                        fArr2[iB2] = fArr5[i28];
                                                    } else {
                                                        fArr2 = fArr6;
                                                    }
                                                    i28++;
                                                    fArr6 = fArr2;
                                                    jArr5 = jArr5;
                                                    objArr3 = objArr3;
                                                    i25 = 0;
                                                }
                                            } else {
                                                long[] jArr7 = tl0Var4.a;
                                                int i32 = tl0Var4.d;
                                                Object[] objArr5 = tl0Var4.b;
                                                float[] fArr7 = tl0Var4.c;
                                                a01.a(jArr7, i32);
                                                int iB3 = -1;
                                                int i33 = 0;
                                                while (i33 != i32) {
                                                    int i34 = i33 >> 3;
                                                    int i35 = (i33 & 7) << 3;
                                                    long j11 = (jArr7[i34] >> i35) & 255;
                                                    if (j11 == 128) {
                                                        int i36 = i33;
                                                        i33++;
                                                        iB3 = i36;
                                                    } else if (j11 != 254) {
                                                        i33++;
                                                    } else {
                                                        Object obj3 = objArr5[i33];
                                                        int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * (-862048943);
                                                        int i37 = iHashCode3 ^ (iHashCode3 << 16);
                                                        int i38 = i37 >>> 7;
                                                        int iB4 = tl0Var4.b(i38);
                                                        int i39 = i38 & i32;
                                                        int i40 = length;
                                                        if (((iB4 - i39) & i32) / 8 == ((i33 - i39) & i32) / 8) {
                                                            jArr7[i34] = (jArr7[i34] & (~(255 << i35))) | (((long) (i37 & 127)) << i35);
                                                            jArr7[jArr7.length - 1] = (jArr7[0] & 72057594037927935L) | Long.MIN_VALUE;
                                                            i33++;
                                                            i10 = i10;
                                                            length = i40;
                                                            j4 = j4;
                                                            j6 = j6;
                                                        } else {
                                                            long j12 = j6;
                                                            int i41 = i10;
                                                            long j13 = j4;
                                                            int i42 = iB4 >> 3;
                                                            long j14 = jArr7[i42];
                                                            int i43 = (iB4 & 7) << 3;
                                                            if (((j14 >> i43) & 255) == 128) {
                                                                jArr7[i42] = ((~(255 << i43)) & j14) | (((long) (i37 & 127)) << i43);
                                                                jArr7[i34] = (jArr7[i34] & (~(255 << i35))) | (128 << i35);
                                                                objArr5[iB4] = objArr5[i33];
                                                                objArr5[i33] = null;
                                                                fArr7[iB4] = fArr7[i33];
                                                                fArr7[i33] = 0.0f;
                                                                i8 = i15;
                                                                fArr3 = fArr7;
                                                                iB3 = i33;
                                                            } else {
                                                                i8 = i15;
                                                                fArr3 = fArr7;
                                                                jArr7[i42] = (((long) (i37 & 127)) << i43) | (j14 & (~(255 << i43)));
                                                                if (iB3 == -1) {
                                                                    iB3 = a01.b(jArr7, i33 + 1, i32);
                                                                }
                                                                objArr5[iB3] = objArr5[iB4];
                                                                objArr5[iB4] = objArr5[i33];
                                                                objArr5[i33] = objArr5[iB3];
                                                                fArr3[iB3] = fArr3[iB4];
                                                                fArr3[iB4] = fArr3[i33];
                                                                fArr3[i33] = fArr3[iB3];
                                                                i33--;
                                                            }
                                                            jArr7[jArr7.length - 1] = (jArr7[0] & 72057594037927935L) | Long.MIN_VALUE;
                                                            i33++;
                                                            fArr7 = fArr3;
                                                            i10 = i41;
                                                            tl0Var4 = tl0Var4;
                                                            length = i40;
                                                            j4 = j13;
                                                            j6 = j12;
                                                            i15 = i8;
                                                        }
                                                    }
                                                }
                                                j2 = j6;
                                                tl0Var3 = tl0Var4;
                                                i = length;
                                                i7 = i15;
                                                i5 = i10;
                                                j = j4;
                                                tl0Var3.f = a01.c(tl0Var3.d) - tl0Var3.e;
                                            }
                                            iB = tl0Var3.b(i7);
                                        }
                                        tl0Var3.e++;
                                        int i44 = tl0Var3.f;
                                        long[] jArr8 = tl0Var3.a;
                                        int i45 = iB >> 3;
                                        long j15 = jArr8[i45];
                                        int i46 = (iB & 7) << 3;
                                        tl0Var3.f = i44 - (((j15 >> i46) & 255) != 128 ? 0 : 1);
                                        int i47 = tl0Var3.d;
                                        long j16 = (j15 & (~(255 << i46))) | (j2 << i46);
                                        jArr8[i45] = j16;
                                        jArr8[(((iB - 7) & i47) + (i47 & 7)) >> 3] = j16;
                                        i6 = ~iB;
                                        break;
                                    }
                                    i19 += 8;
                                    i18 = (i18 + i19) & i17;
                                    tl0Var4 = tl0Var4;
                                    i11 = i3;
                                    jArr3 = jArr2;
                                    i16 = i23;
                                    i12 = i4;
                                }
                                if (i6 < 0) {
                                    i6 = ~i6;
                                }
                                tl0Var3.b[i6] = obj;
                                tl0Var3.c[i6] = f;
                                i2 = 8;
                            } else {
                                tl0Var3 = tl0Var4;
                                tl0Var5 = tl0Var5;
                                jArr2 = jArr3;
                                i = length;
                                i2 = i9;
                                j = j4;
                                i3 = i11;
                                i4 = i12;
                                i5 = i10;
                            }
                            j4 = j >> i2;
                            i9 = i2;
                            i10 = i5;
                            objArr2 = objArr2;
                            fArr4 = fArr4;
                            i11 = i3;
                            jArr3 = jArr2;
                            tl0Var5 = tl0Var5;
                            length = i;
                            i12 = i4 + 1;
                            tl0Var4 = tl0Var3;
                        }
                        tl0Var = tl0Var4;
                        tl0Var2 = tl0Var5;
                        objArr = objArr2;
                        fArr = fArr4;
                        jArr = jArr3;
                        int i48 = length;
                        int i49 = i10;
                        if (i11 != i9) {
                            break;
                        }
                        i10 = i49;
                        length = i48;
                    } else {
                        tl0Var = tl0Var4;
                        tl0Var2 = tl0Var5;
                        objArr = objArr2;
                        fArr = fArr4;
                        jArr = jArr3;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                    tl0Var4 = tl0Var;
                    objArr2 = objArr;
                    fArr4 = fArr;
                    jArr3 = jArr;
                    tl0Var5 = tl0Var2;
                    i9 = 8;
                    c = 7;
                    j3 = -9187201950435737472L;
                }
            } else {
                tl0Var = tl0Var4;
                tl0Var2 = tl0Var5;
            }
            tl0Var2.a();
            AndroidComposeView androidComposeView = g0().l;
            if (androidComposeView != null && (snapshotObserver = androidComposeView.getSnapshotObserver()) != null) {
                snapshotObserver.a(xs0Var, ra0.h, new z2(9, xs0Var, this));
            }
            tl0 tl0Var6 = tl0Var2;
            Object[] objArr6 = tl0Var6.b;
            long[] jArr9 = tl0Var6.a;
            int length2 = jArr9.length - 2;
            if (length2 >= 0) {
                int i50 = 0;
                while (true) {
                    long j17 = jArr9[i50];
                    if ((((~j17) << 7) & j17 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i51 = 8 - ((~(i50 - length2)) >>> 31);
                        long j18 = j17;
                        for (int i52 = 0; i52 < i51; i52++) {
                            if ((j18 & 255) < 128) {
                                if (objArr6[(i50 << 3) + i52] != null) {
                                    throw new ClassCastException();
                                }
                                if (tl0Var.c(null) < 0 && (he0VarK0 = k0()) != null) {
                                    do {
                                        tl0 tl0Var7 = he0VarK0.m;
                                        if (tl0Var7 != null && tl0Var7.c(null) >= 0) {
                                            break;
                                        } else {
                                            he0VarK0 = he0VarK0.k0();
                                        }
                                    } while (he0VarK0 != null);
                                }
                            }
                            j18 >>= 8;
                        }
                        if (i51 != 8) {
                            break;
                        }
                    }
                    if (i50 == length2) {
                        break;
                    } else {
                        i50++;
                    }
                }
            }
            tl0Var.a();
        }
    }

    public final int Z(z30 z30Var) {
        int iU;
        if (f0() && (iU = U(z30Var)) != Integer.MIN_VALUE) {
            return iU + ((int) (this.h & 4294967295L));
        }
        return Integer.MIN_VALUE;
    }

    public abstract he0 a0();

    public abstract a80 b0();

    public abstract boolean f0();

    public abstract l80 g0();

    public abstract dj0 h0();

    public abstract he0 k0();

    public abstract long m0();

    public abstract void o0();

    @Override // defpackage.cl0
    public final void r(boolean z) {
        this.i = z;
    }

    @Override // defpackage.e60
    public boolean z() {
        return false;
    }
}
