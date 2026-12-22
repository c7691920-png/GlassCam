package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hv0 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hv0(Object obj, int i, Object obj2, int i2) {
        super(1);
        this.e = i2;
        this.g = obj;
        this.f = i;
        this.h = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00bb  */
    @Override // defpackage.ex
    public final Object g(Object obj) {
        uj ujVar;
        uj ujVar2;
        int i;
        switch (this.e) {
            case 0:
                uj ujVar3 = (uj) obj;
                iv0 iv0Var = (iv0) this.g;
                int i2 = iv0Var.e;
                int i3 = this.f;
                if (i2 == i3) {
                    ul0 ul0Var = iv0Var.f;
                    ul0 ul0Var2 = (ul0) this.h;
                    if (g60.p(ul0Var2, ul0Var) && (ujVar3 instanceof yj)) {
                        long[] jArr = ul0Var2.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i4 = 0;
                            while (true) {
                                long j = jArr[i4];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i5 = 8;
                                    int i6 = 8 - ((~(i4 - length)) >>> 31);
                                    int i7 = 0;
                                    while (i7 < i6) {
                                        if ((255 & j) < 128) {
                                            int i8 = (i4 << 3) + i7;
                                            Object obj2 = ul0Var2.b[i8];
                                            boolean z = ul0Var2.c[i8] != i3;
                                            if (z) {
                                                yj yjVar = (yj) ujVar3;
                                                yjVar.j.z(obj2, iv0Var);
                                                if (obj2 instanceof xn) {
                                                    xn xnVar = (xn) obj2;
                                                    ujVar2 = ujVar3;
                                                    if (!((am0) yjVar.j.e).b(xnVar)) {
                                                        yjVar.m.A(xnVar);
                                                    }
                                                    am0 am0Var = iv0Var.g;
                                                    if (am0Var != null) {
                                                        am0Var.g(obj2);
                                                    }
                                                } else {
                                                    ujVar2 = ujVar3;
                                                }
                                            } else {
                                                ujVar2 = ujVar3;
                                            }
                                            if (z) {
                                                ul0Var2.e(i8);
                                            }
                                            i = 8;
                                        } else {
                                            ujVar2 = ujVar3;
                                            i = i5;
                                        }
                                        j >>= i;
                                        i7++;
                                        i5 = i;
                                        ujVar3 = ujVar2;
                                    }
                                    ujVar = ujVar3;
                                    if (i6 == i5) {
                                    }
                                } else {
                                    ujVar = ujVar3;
                                }
                                if (i4 != length) {
                                    i4++;
                                    ujVar3 = ujVar;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                us0 us0Var = (us0) obj;
                i11 i11Var = (i11) this.g;
                int iG = i11Var.q.a.g();
                int i9 = this.f;
                int iN = vn0.n(iG, 0, i9);
                int i10 = i11Var.r ? iN - i9 : -iN;
                vs0 vs0Var = (vs0) this.h;
                us0Var.a = true;
                us0.g(us0Var, vs0Var, i10, 0);
                us0Var.a = false;
                break;
        }
        return ie1.a;
    }
}
