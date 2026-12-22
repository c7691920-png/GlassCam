package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vn extends w71 {
    public static final Object h = new Object();
    public int c;
    public int d;
    public ul0 e;
    public Object f;
    public int g;

    public vn() {
        ul0 ul0Var = co0.a;
        g60.t(ul0Var, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        this.e = ul0Var;
        this.f = h;
    }

    @Override // defpackage.w71
    public final void a(w71 w71Var) {
        g60.t(w71Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
        vn vnVar = (vn) w71Var;
        this.e = vnVar.e;
        this.f = vnVar.f;
        this.g = vnVar.g;
    }

    @Override // defpackage.w71
    public final w71 b() {
        return new vn();
    }

    public final boolean c(xn xnVar, r51 r51Var) {
        boolean z;
        boolean z2;
        Object obj = x51.b;
        synchronized (obj) {
            z = true;
            z2 = (this.c == r51Var.d() && this.d == r51Var.h()) ? false : true;
        }
        if (this.f == h || (z2 && this.g != d(xnVar, r51Var))) {
            z = false;
        }
        if (z && z2) {
            synchronized (obj) {
                this.c = r51Var.d();
                this.d = r51Var.h();
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12, types: [cx, s70] */
    public final int d(xn xnVar, r51 r51Var) throws Throwable {
        ul0 ul0Var;
        int i;
        int i2;
        int i3;
        int i4;
        w71 w71VarJ;
        synchronized (x51.b) {
            ul0Var = this.e;
        }
        char c = 7;
        if (ul0Var.e == 0) {
            return 7;
        }
        lm0 lm0VarT = wk0.t();
        int i5 = lm0VarT.f;
        int i6 = 1;
        if (i5 > 0) {
            Object[] objArr = lm0VarT.d;
            int i7 = 0;
            do {
                ((rj) objArr[i7]).b();
                i7++;
            } while (i7 < i5);
        }
        try {
            Object[] objArr2 = ul0Var.b;
            int[] iArr = ul0Var.c;
            long[] jArr = ul0Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int iIdentityHashCode = 7;
                int i8 = 0;
                while (true) {
                    long j = jArr[i8];
                    if ((((~j) << c) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i9 = 8;
                        int i10 = 8 - ((~(i8 - length)) >>> 31);
                        int i11 = 0;
                        while (i11 < i10) {
                            if ((j & 255) < 128) {
                                int i12 = (i8 << 3) + i11;
                                u71 u71Var = (u71) objArr2[i12];
                                if (iArr[i12] == i6) {
                                    if (u71Var instanceof xn) {
                                        xn xnVar2 = (xn) u71Var;
                                        i = 0;
                                        try {
                                            w71VarJ = xnVar2.g((vn) x51.j(xnVar2.g, r51Var), r51Var, false, xnVar2.e);
                                        } catch (Throwable th) {
                                            th = th;
                                            int i13 = lm0VarT.f;
                                            if (i13 > 0) {
                                                Object[] objArr3 = lm0VarT.d;
                                                int i14 = i;
                                                do {
                                                    ((rj) objArr3[i14]).a();
                                                    i14++;
                                                } while (i14 < i13);
                                            }
                                            throw th;
                                        }
                                    } else {
                                        w71VarJ = x51.j(u71Var.a(), r51Var);
                                    }
                                    iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(w71VarJ)) * 31) + w71VarJ.a;
                                }
                                i4 = 8;
                            } else {
                                i4 = i9;
                            }
                            j >>= i4;
                            i11++;
                            i9 = i4;
                            i6 = 1;
                        }
                        i2 = 0;
                        if (i10 != i9) {
                            break;
                        }
                    } else {
                        i2 = 0;
                    }
                    if (i8 == length) {
                        break;
                    }
                    i8++;
                    c = 7;
                    i6 = 1;
                }
                i3 = iIdentityHashCode;
            } else {
                i2 = 0;
                i3 = 7;
            }
            int i15 = lm0VarT.f;
            if (i15 <= 0) {
                return i3;
            }
            Object[] objArr4 = lm0VarT.d;
            int i16 = i2;
            do {
                ((rj) objArr4[i16]).a();
                i16++;
            } while (i16 < i15);
            return i3;
        } catch (Throwable th2) {
            th = th2;
            i = 0;
        }
    }
}
