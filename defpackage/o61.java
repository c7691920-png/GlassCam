package defpackage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class o61 {
    public final ex a;
    public wq0 b;
    public ul0 c;
    public int j;
    public int d = -1;
    public final d1 e = new d1(24);
    public final am0 f = new am0();
    public final em0 g = new em0();
    public final lm0 h = new lm0(new xn[16]);
    public final rj i = new rj(1, this);
    public final d1 k = new d1(24);
    public final HashMap l = new HashMap();

    public o61(ex exVar) {
        this.a = exVar;
    }

    public final void a(wq0 wq0Var, k61 k61Var, cx cxVar) {
        long[] jArr;
        int i;
        wq0 wq0Var2 = this.b;
        ul0 ul0Var = this.c;
        int i2 = this.d;
        this.b = wq0Var;
        this.c = (ul0) this.f.e(wq0Var);
        if (this.d == -1) {
            this.d = x51.k().d();
        }
        rj rjVar = this.i;
        lm0 lm0VarT = wk0.t();
        try {
            lm0VarT.b(rjVar);
            en0.u(k61Var, cxVar);
            lm0VarT.n(lm0VarT.f - 1);
            wq0 wq0Var3 = this.b;
            g60.s(wq0Var3);
            int i3 = this.d;
            ul0 ul0Var2 = this.c;
            if (ul0Var2 != null) {
                long[] jArr2 = ul0Var2.a;
                int length = jArr2.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j = jArr2[i4];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i5 = 8;
                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                            int i7 = 0;
                            while (i7 < i6) {
                                if ((j & 255) < 128) {
                                    int i8 = (i4 << 3) + i7;
                                    Object obj = ul0Var2.b[i8];
                                    boolean z = ul0Var2.c[i8] != i3;
                                    if (z) {
                                        d(wq0Var3, obj);
                                    }
                                    if (z) {
                                        ul0Var2.e(i8);
                                    }
                                    i = 8;
                                } else {
                                    i = i5;
                                }
                                j >>= i;
                                i7++;
                                i5 = i;
                                jArr2 = jArr2;
                            }
                            jArr = jArr2;
                            if (i6 != i5) {
                                break;
                            }
                        } else {
                            jArr = jArr2;
                        }
                        if (i4 == length) {
                            break;
                        }
                        i4++;
                        jArr2 = jArr;
                    }
                }
            }
            this.b = wq0Var2;
            this.c = ul0Var;
            this.d = i2;
        } catch (Throwable th) {
            lm0VarT.n(lm0VarT.f - 1);
            throw th;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 18561. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final boolean b(java.util.Set r46) {
        /*
            Method dump skipped, instruction units count: 1856
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o61.b(java.util.Set):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x008c A[LOOP:0: B:15:0x0047->B:28:0x008c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x008f A[EDGE_INSN: B:37:0x008f->B:29:0x008f BREAK  A[LOOP:0: B:15:0x0047->B:28:0x008c], SYNTHETIC] */
    public final void c(Object obj, int i, Object obj2, ul0 ul0Var) {
        int i2;
        if (this.j > 0) {
            return;
        }
        int iB = ul0Var.b(obj);
        if (iB < 0) {
            iB = ~iB;
            i2 = -1;
        } else {
            i2 = ul0Var.c[iB];
        }
        ul0Var.b[iB] = obj;
        ul0Var.c[iB] = i;
        if ((obj instanceof xn) && i2 != i) {
            vn vnVarH = ((xn) obj).h();
            this.l.put(obj, vnVarH.f);
            ul0 ul0Var2 = vnVarH.e;
            d1 d1Var = this.k;
            d1Var.A(obj);
            Object[] objArr = ul0Var2.b;
            long[] jArr = ul0Var2.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((j & 255) < 128) {
                                u71 u71Var = (u71) objArr[(i3 << 3) + i5];
                                if (u71Var instanceof v71) {
                                    ((v71) u71Var).f(2);
                                }
                                d1Var.r(u71Var, obj);
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            break;
                        } else if (i3 != length) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            }
        }
        if (i2 == -1) {
            if (obj instanceof v71) {
                ((v71) obj).f(2);
            }
            this.e.r(obj, obj2);
        }
    }

    public final void d(Object obj, Object obj2) {
        d1 d1Var = this.e;
        d1Var.z(obj2, obj);
        if (!(obj2 instanceof xn) || ((am0) d1Var.e).b(obj2)) {
            return;
        }
        this.k.A(obj2);
        this.l.remove(obj2);
    }

    public final void e() {
        ra0 ra0Var;
        long[] jArr;
        int i;
        ra0 ra0Var2;
        long[] jArr2;
        int i2;
        int i3;
        int i4;
        char c;
        long j;
        int i5;
        ra0 ra0Var3 = ra0.l;
        am0 am0Var = this.f;
        long[] jArr3 = am0Var.a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j2 = jArr3[i6];
            char c2 = 7;
            long j3 = -9187201950435737472L;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8;
                int i8 = 8 - ((~(i6 - length)) >>> 31);
                int i9 = 0;
                while (i9 < i8) {
                    if ((j2 & 255) < 128) {
                        int i10 = (i6 << 3) + i9;
                        Object obj = am0Var.b[i10];
                        ul0 ul0Var = (ul0) am0Var.c[i10];
                        Boolean bool = (Boolean) ra0Var3.g(obj);
                        if (bool.booleanValue()) {
                            Object[] objArr = ul0Var.b;
                            int[] iArr = ul0Var.c;
                            long[] jArr4 = ul0Var.a;
                            int length2 = jArr4.length - 2;
                            ra0Var2 = ra0Var3;
                            jArr2 = jArr3;
                            i2 = length;
                            if (length2 >= 0) {
                                int i11 = 0;
                                while (true) {
                                    long j4 = jArr4[i11];
                                    i4 = i8;
                                    long[] jArr5 = jArr4;
                                    c = 7;
                                    j = -9187201950435737472L;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                        int i13 = 0;
                                        while (i13 < i12) {
                                            if ((j4 & 255) < 128) {
                                                int i14 = (i11 << 3) + i13;
                                                Object obj2 = objArr[i14];
                                                int i15 = iArr[i14];
                                                d(obj, obj2);
                                            }
                                            j4 >>= 8;
                                            i13++;
                                            i6 = i6;
                                        }
                                        i3 = i6;
                                        if (i12 != 8) {
                                            break;
                                        }
                                    } else {
                                        i3 = i6;
                                    }
                                    if (i11 == length2) {
                                        break;
                                    }
                                    i11++;
                                    i8 = i4;
                                    jArr4 = jArr5;
                                    i6 = i3;
                                }
                            } else {
                                i3 = i6;
                                i4 = i8;
                                j = -9187201950435737472L;
                                c = 7;
                            }
                        } else {
                            ra0Var2 = ra0Var3;
                            jArr2 = jArr3;
                            i2 = length;
                            i3 = i6;
                            i4 = i8;
                            c = c2;
                            j = j3;
                        }
                        if (bool.booleanValue()) {
                            am0Var.h(i10);
                        }
                        i5 = 8;
                    } else {
                        ra0Var2 = ra0Var3;
                        jArr2 = jArr3;
                        i2 = length;
                        i3 = i6;
                        i4 = i8;
                        c = c2;
                        j = j3;
                        i5 = i7;
                    }
                    j2 >>= i5;
                    i9++;
                    i7 = i5;
                    j3 = j;
                    c2 = c;
                    ra0Var3 = ra0Var2;
                    jArr3 = jArr2;
                    length = i2;
                    i8 = i4;
                    i6 = i3;
                }
                ra0Var = ra0Var3;
                jArr = jArr3;
                int i16 = length;
                int i17 = i6;
                if (i8 != i7) {
                    return;
                }
                length = i16;
                i = i17;
            } else {
                ra0Var = ra0Var3;
                jArr = jArr3;
                i = i6;
            }
            if (i == length) {
                return;
            }
            i6 = i + 1;
            ra0Var3 = ra0Var;
            jArr3 = jArr;
        }
    }
}
