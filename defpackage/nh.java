package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nh extends cy0 {
    public final am0 A;

    public nh(ol0 ol0Var, boolean z, float f, d1 d1Var, on onVar) {
        super(ol0Var, z, f, d1Var, onVar);
        this.A = new am0();
    }

    @Override // defpackage.cy0
    public final void B0(ju0 ju0Var) {
        vx0 vx0Var = (vx0) this.A.e(ju0Var);
        if (vx0Var != null) {
            vx0Var.k.setValue(Boolean.TRUE);
            vx0Var.i.T(ie1.a);
        }
    }

    @Override // defpackage.ok0
    public final void r0() {
        this.A.a();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0058 A[LOOP:0: B:5:0x0012->B:15:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x005b A[EDGE_INSN: B:23:0x005b->B:16:0x005b BREAK  A[LOOP:0: B:5:0x0012->B:15:0x0058], SYNTHETIC] */
    @Override // defpackage.cy0
    public final void y0(ju0 ju0Var, long j, float f) {
        am0 am0Var = this.A;
        Object[] objArr = am0Var.b;
        Object[] objArr2 = am0Var.c;
        long[] jArr = am0Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j2 = jArr[i];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j2) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            vx0 vx0Var = (vx0) objArr2[i4];
                            vx0Var.k.setValue(Boolean.TRUE);
                            vx0Var.i.T(ie1.a);
                        }
                        j2 >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        boolean z = this.r;
        vx0 vx0Var2 = new vx0(z ? new io0(ju0Var.a) : null, f, z);
        am0Var.i(ju0Var, vx0Var2);
        yi0.y(m0(), null, null, new mh(vx0Var2, this, ju0Var, null), 3);
        f60.u(this);
    }

    @Override // defpackage.cy0
    public final void z0(n80 n80Var) {
        float f;
        long[] jArr;
        Object[] objArr;
        Object[] objArr2;
        float f2;
        long[] jArr2;
        Object[] objArr3;
        int i;
        nh nhVar = this;
        float f3 = ((nx0) nhVar.u.a()).d;
        if (f3 == 0.0f) {
            return;
        }
        am0 am0Var = nhVar.A;
        Object[] objArr4 = am0Var.b;
        Object[] objArr5 = am0Var.c;
        long[] jArr3 = am0Var.a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr3[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8;
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((255 & j) < 128) {
                        int i6 = (i2 << 3) + i5;
                        Object obj = objArr4[i6];
                        vx0 vx0Var = (vx0) objArr5[i6];
                        long jB = sg.b(f3, nhVar.t.w());
                        Float f4 = vx0Var.d;
                        f2 = f3;
                        yd ydVar = n80Var.d;
                        if (f4 == null) {
                            long jF = ydVar.f();
                            float f5 = wx0.a;
                            vx0Var.d = Float.valueOf(Math.max(g41.d(jF), g41.b(jF)) * 0.3f);
                        }
                        long[] jArr4 = jArr3;
                        if (vx0Var.a == null) {
                            vx0Var.a = new io0(ydVar.t());
                        }
                        if (vx0Var.e == null) {
                            vx0Var.e = new io0(wk0.a(g41.d(ydVar.f()) / 2.0f, g41.b(ydVar.f()) / 2.0f));
                        }
                        float fFloatValue = (!((Boolean) vx0Var.k.getValue()).booleanValue() || ((Boolean) vx0Var.j.getValue()).booleanValue()) ? ((Number) vx0Var.f.c()).floatValue() : 1.0f;
                        Float f6 = vx0Var.d;
                        g60.s(f6);
                        objArr3 = objArr5;
                        float fS = hm.S(f6.floatValue(), vx0Var.b, ((Number) vx0Var.g.c()).floatValue());
                        io0 io0Var = vx0Var.a;
                        g60.s(io0Var);
                        float fD = io0.d(io0Var.a);
                        io0 io0Var2 = vx0Var.e;
                        g60.s(io0Var2);
                        float fD2 = io0.d(io0Var2.a);
                        j6 j6Var = vx0Var.h;
                        jArr2 = jArr4;
                        float fS2 = hm.S(fD, fD2, ((Number) j6Var.c()).floatValue());
                        io0 io0Var3 = vx0Var.a;
                        g60.s(io0Var3);
                        i = length;
                        float fE = io0.e(io0Var3.a);
                        io0 io0Var4 = vx0Var.e;
                        g60.s(io0Var4);
                        long jA = wk0.a(fS2, hm.S(fE, io0.e(io0Var4.a), ((Number) j6Var.c()).floatValue()));
                        long jB2 = sg.b(sg.d(jB) * fFloatValue, jB);
                        if (vx0Var.c) {
                            float fD3 = g41.d(ydVar.f());
                            float fB = g41.b(ydVar.f());
                            p7 p7Var = ydVar.e;
                            long jN = p7Var.n();
                            p7Var.h().f();
                            try {
                                ((p7) ((d1) p7Var.a).e).h().n(0.0f, 0.0f, fD3, fB, 1);
                                n80Var.Y(jB2, fS, (120 & 4) != 0 ? n80Var.t() : jA, 1.0f, bu.q, null, 3);
                                p7Var.h().a();
                                p7Var.x(jN);
                            } catch (Throwable th) {
                                p7Var.h().a();
                                p7Var.x(jN);
                                throw th;
                            }
                        } else {
                            n80Var.Y(jB2, fS, (120 & 4) != 0 ? n80Var.t() : jA, 1.0f, bu.q, null, 3);
                        }
                    } else {
                        f2 = f3;
                        jArr2 = jArr3;
                        objArr4 = objArr4;
                        objArr3 = objArr5;
                        i = length;
                    }
                    j >>= 8;
                    i5++;
                    nhVar = this;
                    i3 = 8;
                    f3 = f2;
                    objArr4 = objArr4;
                    objArr5 = objArr3;
                    jArr3 = jArr2;
                    length = i;
                }
                f = f3;
                jArr = jArr3;
                objArr = objArr4;
                objArr2 = objArr5;
                int i7 = length;
                if (i4 != i3) {
                    return;
                } else {
                    length = i7;
                }
            } else {
                f = f3;
                jArr = jArr3;
                objArr = objArr4;
                objArr2 = objArr5;
            }
            if (i2 == length) {
                return;
            }
            i2++;
            nhVar = this;
            f3 = f;
            objArr4 = objArr;
            objArr5 = objArr2;
            jArr3 = jArr;
        }
    }
}
