package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class n41 extends s70 implements ex {
    public final /* synthetic */ c51 e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;
    public final /* synthetic */ long h;
    public final /* synthetic */ long i;
    public final /* synthetic */ float j;
    public final /* synthetic */ float k;
    public final /* synthetic */ gx l;
    public final /* synthetic */ hx m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n41(c51 c51Var, long j, long j2, long j3, long j4, float f, float f2, gx gxVar, hx hxVar) {
        super(1);
        this.e = c51Var;
        this.f = j;
        this.g = j2;
        this.h = j3;
        this.i = j4;
        this.j = f;
        this.k = f2;
        this.l = gxVar;
        this.m = hxVar;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        float fJ;
        gx gxVar;
        int i;
        float f;
        float[] fArr;
        int i2;
        int i3;
        gx gxVar2;
        long j;
        long j2;
        nq nqVar;
        nq nqVar2 = (nq) obj;
        p41 p41Var = p41.a;
        c51 c51Var = this.e;
        float[] fArr2 = c51Var.f;
        float fB = c51Var.b();
        float fE0 = nqVar2.e0(c51Var.i.g());
        float fE = nqVar2.E();
        float fE1 = nqVar2.e0(c51Var.j.g());
        long jA = wk0.a(0.0f, io0.e(nqVar2.t()));
        long jA2 = wk0.a(g41.d(nqVar2.f()), io0.e(nqVar2.t()));
        float fJ2 = nqVar2.J(fE0);
        long jA3 = wk0.a(((io0.d(jA2) - io0.d(jA)) * fB) + io0.d(jA), io0.e(nqVar2.t()));
        long jA4 = wk0.a(((io0.d(jA2) - io0.d(jA)) * 0.0f) + io0.d(jA), io0.e(nqVar2.t()));
        float f2 = 2;
        float f3 = fJ2 / f2;
        float fJ3 = nqVar2.J(this.k);
        float f4 = this.j;
        if (Float.compare(f4, 0) > 0) {
            nqVar2.J(fE);
            nqVar2.J(f4);
            fJ = nqVar2.J(f4) + (nqVar2.J(fE1) / f2);
        } else {
            fJ = 0.0f;
        }
        float fD = io0.d(jA3);
        float fD2 = (io0.d(jA2) - fJ) - f3;
        gx gxVar3 = this.l;
        if (fD < fD2) {
            float fD3 = io0.d(jA3) + fJ;
            float fD4 = io0.d(jA2);
            gxVar = gxVar3;
            i = 0;
            f = fJ2;
            p41.d(nqVar2, wk0.a(fD3, 0.0f), go0.a(fD4 - fD3, fJ2), this.f, fJ3, f3);
            if (gxVar != null) {
                gxVar.f(nqVar2, new io0(wk0.a(fD4 - f3, io0.e(nqVar2.t()))));
            }
        } else {
            gxVar = gxVar3;
            i = 0;
            f = fJ2;
        }
        float fD5 = (io0.d(jA3) - fJ) - 0.0f;
        if (fD5 > f3) {
            p41.d(nqVar2, wk0.a(0.0f, 0.0f), go0.a(fD5, f), this.g, f3, fJ3);
        }
        long jA5 = wk0.a(io0.d(jA) + f3, io0.e(jA));
        long jA6 = wk0.a(io0.d(jA2) - f3, io0.e(jA2));
        io0.d(jA4);
        io0.d(jA4);
        float fD6 = io0.d(jA3) - fJ;
        float fD7 = io0.d(jA3) + fJ;
        int length = fArr2.length;
        int i4 = i;
        int i5 = i4;
        while (i4 < length) {
            float f5 = fArr2[i4];
            int i6 = i5 + 1;
            if (gxVar == null || i5 != fArr2.length - 1) {
                int i7 = (f5 > fB || f5 < 0.0f) ? 1 : i;
                nq nqVar3 = nqVar2;
                fArr = fArr2;
                i2 = length;
                i3 = i4;
                gxVar2 = gxVar;
                j = jA5;
                j2 = jA6;
                long jA7 = wk0.a(io0.d((((long) Float.floatToRawIntBits(hm.S(Float.intBitsToFloat((int) (jA5 >> 32)), Float.intBitsToFloat((int) (jA6 >> 32)), f5))) << 32) | (((long) Float.floatToRawIntBits(hm.S(Float.intBitsToFloat((int) (jA5 & 4294967295L)), Float.intBitsToFloat((int) (jA6 & 4294967295L)), f5))) & 4294967295L)), io0.e(nqVar3.t()));
                float fD8 = io0.d(jA7);
                if (fD8 < fD6 || fD8 > fD7) {
                    nqVar = nqVar3;
                    this.m.e(nqVar, new io0(jA7), new sg(i7 != 0 ? this.h : this.i));
                } else {
                    nqVar = nqVar3;
                }
            } else {
                j = jA5;
                j2 = jA6;
                i2 = length;
                i3 = i4;
                nqVar = nqVar2;
                fArr = fArr2;
                gxVar2 = gxVar;
            }
            nqVar2 = nqVar;
            gxVar = gxVar2;
            i5 = i6;
            fArr2 = fArr;
            length = i2;
            jA6 = j2;
            i4 = i3 + 1;
            jA5 = j;
        }
        return ie1.a;
    }
}
