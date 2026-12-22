package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ne0 {
    public final byte[] a;
    public final int b;
    public int c = 0;
    public long d = 0;
    public boolean e = false;
    public int f = 3;
    public int g = 3;
    public int h = 0;
    public int i = 0;
    public int j = 0;
    public int k = 0;
    public int l = 0;
    public int m = 0;
    public final short[] n = new short[192];
    public final short[] o = new short[12];
    public final short[] p = new short[12];
    public final short[] q = new short[12];
    public final short[] r = new short[12];
    public final short[] s = new short[192];
    public final short[][] t = (short[][]) Array.newInstance((Class<?>) Short.TYPE, 4, 64);
    public final short[] u = new short[114];
    public final short[] v = new short[16];
    public short[] w = new short[6144];
    public final mw x = new mw();
    public final mw y = new mw();

    public ne0(int i) {
        int iMax = Math.max(4096, i);
        this.b = iMax;
        this.a = new byte[iMax];
    }

    public final void a(oe0 oe0Var, byte[] bArr, int i, int i2) {
        int i3;
        int iC;
        int i4;
        int i5;
        int i6 = 0;
        while (i6 < i2) {
            int i7 = (int) this.d;
            int i8 = this.g & i7;
            int iA = 1;
            if (oe0Var.a(this.n, (this.i << 4) + i8) == 0) {
                int iB = (this.c != 0 || this.e) ? b(0) & 255 : 0;
                int i9 = i7 & this.h;
                int i10 = this.f;
                int i11 = ((i9 << i10) + (iB >>> (8 - i10))) * 768;
                if (this.i >= 7) {
                    int iB2 = b(this.j) & 255;
                    int i12 = 1;
                    do {
                        int i13 = (iB2 >>> 7) & 1;
                        iB2 <<= 1;
                        int iA2 = oe0Var.a(this.w, ((i13 + 1) << 8) + i11 + i12);
                        i12 = (i12 << 1) | iA2;
                        if (i13 != iA2) {
                            break;
                        }
                    } while (i12 < 256);
                    iA = i12;
                }
                while (iA < 256) {
                    iA = (iA << 1) | oe0Var.a(this.w, iA + i11);
                }
                byte b = (byte) (iA & 255);
                i3 = i6 + 1;
                bArr[i + i6] = b;
                c(b);
                int i14 = this.i;
                this.i = i14 < 4 ? 0 : i14 < 10 ? i14 - 3 : i14 - 6;
            } else {
                if (oe0Var.a(this.o, this.i) == 1) {
                    if (oe0Var.a(this.p, this.i) != 0) {
                        if (oe0Var.a(this.q, this.i) == 0) {
                            i5 = this.k;
                        } else {
                            if (oe0Var.a(this.r, this.i) == 0) {
                                i5 = this.l;
                            } else {
                                i5 = this.m;
                                this.m = this.l;
                            }
                            this.l = this.k;
                        }
                        this.k = this.j;
                        this.j = i5;
                    } else if (oe0Var.a(this.s, (this.i << 4) + i8) == 0) {
                        this.i = this.i < 7 ? 9 : 11;
                        byte b2 = b(this.j);
                        i3 = i6 + 1;
                        bArr[i + i6] = b2;
                        c(b2);
                    }
                    iC = this.y.c(oe0Var, i8) + 2;
                    this.i = this.i >= 7 ? 11 : 8;
                } else {
                    this.m = this.l;
                    this.l = this.k;
                    this.k = this.j;
                    int iC2 = this.x.c(oe0Var, i8);
                    int i15 = iC2 + 2;
                    this.i = this.i >= 7 ? 10 : 7;
                    int iB3 = oe0Var.b(this.t[Math.min(3, iC2)], 6);
                    if (iB3 >= 4) {
                        int i16 = (iB3 >>> 1) - 1;
                        int i17 = ((iB3 & 1) | 2) << i16;
                        if (iB3 < 14) {
                            int i18 = (i17 - iB3) - 1;
                            int i19 = 0;
                            int i20 = 1;
                            for (int i21 = 0; i21 < i16; i21++) {
                                int iA3 = oe0Var.a(this.u, i18 + i20);
                                i20 = (i20 << 1) | iA3;
                                i19 |= iA3 << i21;
                            }
                            i4 = i19 + i17;
                        } else {
                            int i22 = 0;
                            for (int i23 = r7 - 5; i23 > 0; i23--) {
                                int i24 = oe0Var.d >>> 1;
                                oe0Var.d = i24;
                                int i25 = oe0Var.e;
                                int i26 = (i25 - i24) >>> 31;
                                oe0Var.e = i25 - (i24 & (i26 - 1));
                                i22 = (i22 << 1) | (1 - i26);
                                oe0Var.d();
                            }
                            int i27 = i17 + (i22 << 4);
                            int i28 = 0;
                            int i29 = 1;
                            for (int i30 = 0; i30 < 4; i30++) {
                                int iA4 = oe0Var.a(this.v, i29);
                                i29 = (i29 << 1) | iA4;
                                i28 |= iA4 << i30;
                            }
                            i4 = i28 + i27;
                        }
                        this.j = i4;
                    } else {
                        this.j = iB3;
                    }
                    if (this.j == -1) {
                        return;
                    } else {
                        iC = i15;
                    }
                }
                int i31 = this.j;
                if (i31 < 0 || i31 >= this.b) {
                    throw new IOException("Corrupt LZMA back-reference distance " + this.j);
                }
                int i32 = 0;
                while (i32 < iC && i6 < i2) {
                    byte b3 = b(this.j);
                    bArr[i + i6] = b3;
                    c(b3);
                    i32++;
                    i6++;
                }
            }
            i6 = i3;
        }
    }

    public final byte b(int i) {
        int i2 = (this.c - i) - 1;
        if (i2 < 0) {
            i2 += this.b;
        }
        return this.a[i2];
    }

    public final void c(byte b) {
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        this.a[i] = b;
        this.d++;
        if (i2 == this.b) {
            this.c = 0;
            this.e = true;
        }
    }

    public final void d() {
        this.i = 0;
        this.m = 0;
        this.l = 0;
        this.k = 0;
        this.j = 0;
        Arrays.fill(this.n, (short) 1024);
        Arrays.fill(this.o, (short) 1024);
        Arrays.fill(this.p, (short) 1024);
        Arrays.fill(this.q, (short) 1024);
        Arrays.fill(this.r, (short) 1024);
        Arrays.fill(this.s, (short) 1024);
        for (short[] sArr : this.t) {
            Arrays.fill(sArr, (short) 1024);
        }
        Arrays.fill(this.u, (short) 1024);
        Arrays.fill(this.v, (short) 1024);
        Arrays.fill(this.w, (short) 1024);
        this.x.e();
        this.y.e();
    }

    public final void e(int i) {
        if (i >= 225) {
            throw new IOException(z1.l("Bad LZMA prop byte ", i));
        }
        int i2 = i % 9;
        this.f = i2;
        int i3 = i / 9;
        int i4 = i3 % 5;
        this.g = (1 << (i3 / 5)) - 1;
        this.h = (1 << i4) - 1;
        int i5 = 768 << (i2 + i4);
        if (this.w.length != i5) {
            this.w = new short[i5];
        }
    }
}
