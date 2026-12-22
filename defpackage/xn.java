package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xn extends v71 implements m71 {
    public final s70 e;
    public final d2 f;
    public vn g = new vn();

    /* JADX WARN: Multi-variable type inference failed */
    public xn(cx cxVar, d2 d2Var) {
        this.e = (s70) cxVar;
        this.f = d2Var;
    }

    @Override // defpackage.u71
    public final w71 a() {
        return this.g;
    }

    @Override // defpackage.u71
    public final void b(w71 w71Var) {
        g60.t(w71Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.g = (vn) w71Var;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x00a5 A[EDGE_INSN: B:120:0x00a5->B:34:0x00a5 BREAK  A[LOOP:1: B:18:0x004b->B:33:0x009e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x009e A[Catch: all -> 0x003a, LOOP:1: B:18:0x004b->B:33:0x009e, LOOP_END, TryCatch #3 {all -> 0x003a, blocks: (B:10:0x0025, B:12:0x0031, B:15:0x003d, B:18:0x004b, B:20:0x0060, B:22:0x006c, B:24:0x0076, B:26:0x008c, B:29:0x0093, B:33:0x009e, B:34:0x00a5), top: B:115:0x0025 }] */
    public final vn g(vn vnVar, r51 r51Var, boolean z, cx cxVar) {
        int i;
        d2 d2Var;
        int i2;
        vn vnVar2 = vnVar;
        if (!vnVar2.c(this, r51Var)) {
            ul0 ul0Var = new ul0();
            p7 p7Var = e61.a;
            x50 x50Var = (x50) p7Var.g();
            if (x50Var == null) {
                i = 0;
                x50Var = new x50(0);
                p7Var.s(x50Var);
            } else {
                i = 0;
            }
            int i3 = x50Var.a;
            lm0 lm0VarT = wk0.t();
            int i4 = lm0VarT.f;
            if (i4 > 0) {
                Object[] objArr = lm0VarT.d;
                int i5 = i;
                while (true) {
                    ((rj) objArr[i5]).b();
                    int i6 = i5 + 1;
                    if (i6 >= i4) {
                        break;
                    }
                    i5 = i6;
                }
            }
            try {
                x50Var.a = i3 + 1;
                Object objU = en0.u(new wn(this, x50Var, ul0Var, i3), cxVar);
                x50Var.a = i3;
                int i7 = lm0VarT.f;
                if (i7 > 0) {
                    Object[] objArr2 = lm0VarT.d;
                    do {
                        ((rj) objArr2[i]).a();
                        i++;
                    } while (i < i7);
                }
                Object obj = x51.b;
                synchronized (obj) {
                    try {
                        r51 r51VarK = x51.k();
                        Object obj2 = vnVar2.f;
                        if (obj2 == vn.h || (d2Var = this.f) == null || !d2Var.b(objU, obj2)) {
                            vn vnVar3 = this.g;
                            synchronized (obj) {
                                w71 w71VarM = x51.m(vnVar3, this);
                                w71VarM.a(vnVar3);
                                w71VarM.a = r51VarK.d();
                                vnVar2 = (vn) w71VarM;
                                vnVar2.e = ul0Var;
                                vnVar2.g = vnVar2.d(this, r51VarK);
                                vnVar2.f = objU;
                            }
                            return vnVar2;
                        }
                        vnVar2.e = ul0Var;
                        vnVar2.g = vnVar2.d(this, r51VarK);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                x50 x50Var2 = (x50) e61.a.g();
                if (x50Var2 != null && x50Var2.a == 0) {
                    x51.k().m();
                    synchronized (obj) {
                        r51 r51VarK2 = x51.k();
                        vnVar2.c = r51VarK2.d();
                        vnVar2.d = r51VarK2.h();
                    }
                }
                return vnVar2;
            } catch (Throwable th2) {
                int i8 = lm0VarT.f;
                if (i8 > 0) {
                    Object[] objArr3 = lm0VarT.d;
                    do {
                        ((rj) objArr3[i]).a();
                        i++;
                    } while (i < i8);
                }
                throw th2;
            }
        }
        if (z) {
            lm0 lm0VarT2 = wk0.t();
            int i9 = lm0VarT2.f;
            if (i9 > 0) {
                Object[] objArr4 = lm0VarT2.d;
                int i10 = 0;
                do {
                    ((rj) objArr4[i10]).b();
                    i10++;
                } while (i10 < i9);
            }
            try {
                ul0 ul0Var2 = vnVar2.e;
                p7 p7Var2 = e61.a;
                x50 x50Var3 = (x50) p7Var2.g();
                if (x50Var3 == null) {
                    x50Var3 = new x50(0);
                    p7Var2.s(x50Var3);
                }
                int i11 = x50Var3.a;
                Object[] objArr5 = ul0Var2.b;
                int[] iArr = ul0Var2.c;
                long[] jArr = ul0Var2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j = jArr[i12];
                        long[] jArr2 = jArr;
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i12 != length) {
                                break;
                                break;
                            }
                            i12++;
                            jArr = jArr2;
                        } else {
                            int i13 = 8;
                            int i14 = 8 - ((~(i12 - length)) >>> 31);
                            int i15 = 0;
                            while (i15 < i14) {
                                if ((j & 255) < 128) {
                                    int i16 = (i12 << 3) + i15;
                                    u71 u71Var = (u71) objArr5[i16];
                                    x50Var3.a = i11 + iArr[i16];
                                    ex exVarF = r51Var.f();
                                    if (exVarF != null) {
                                        exVarF.g(u71Var);
                                    }
                                    i2 = 8;
                                } else {
                                    i2 = i13;
                                }
                                j >>= i2;
                                i15++;
                                i13 = i2;
                            }
                            if (i14 != i13) {
                                break;
                            }
                            if (i12 != length) {
                                break;
                            }
                            i12++;
                            jArr = jArr2;
                        }
                    }
                }
                x50Var3.a = i11;
                int i17 = lm0VarT2.f;
                if (i17 > 0) {
                    Object[] objArr6 = lm0VarT2.d;
                    int i18 = 0;
                    do {
                        ((rj) objArr6[i18]).a();
                        i18++;
                    } while (i18 < i17);
                }
            } catch (Throwable th3) {
                int i19 = lm0VarT2.f;
                if (i19 > 0) {
                    Object[] objArr7 = lm0VarT2.d;
                    int i20 = 0;
                    do {
                        ((rj) objArr7[i20]).a();
                        i20++;
                    } while (i20 < i19);
                }
                throw th3;
            }
        }
        return vnVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [cx, s70] */
    @Override // defpackage.m71
    public final Object getValue() {
        ex exVarF = x51.k().f();
        if (exVarF != null) {
            exVarF.g(this);
        }
        r51 r51VarK = x51.k();
        return g((vn) x51.j(this.g, r51VarK), r51VarK, true, this.e).f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [cx, s70] */
    public final vn h() {
        r51 r51VarK = x51.k();
        return g((vn) x51.j(this.g, r51VarK), r51VarK, false, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        vn vnVar = (vn) x51.i(this.g);
        sb.append(vnVar.c(this, x51.k()) ? String.valueOf(vnVar.f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
