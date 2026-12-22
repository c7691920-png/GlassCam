package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class ok {
    public final yg a;
    public final yg b;
    public final yg c;
    public final float[] d;

    public ok(yg ygVar, yg ygVar2, yg ygVar3, float[] fArr) {
        this.a = ygVar;
        this.b = ygVar2;
        this.c = ygVar3;
        this.d = fArr;
    }

    public long a(long j) {
        float fH = sg.h(j);
        float fG = sg.g(j);
        float fE = sg.e(j);
        float fD = sg.d(j);
        yg ygVar = this.b;
        long jD = ygVar.d(fH, fG, fE);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE2 = ygVar.e(fH, fG, fE);
        float[] fArr = this.d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE2 *= fArr[2];
        }
        float f = fIntBitsToFloat;
        float f2 = fIntBitsToFloat2;
        return this.c.f(f, f2, fE2, fD, this.a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ok(yg ygVar, yg ygVar2, int i) {
        long j = ygVar.b;
        long j2 = vg.a;
        yg ygVarL = vg.a(j, j2) ? hm.l(ygVar) : ygVar;
        yg ygVarL2 = vg.a(ygVar2.b, j2) ? hm.l(ygVar2) : ygVar2;
        float[] fArr = null;
        if (i == 3) {
            boolean zA = vg.a(ygVar.b, j2);
            boolean zA2 = vg.a(ygVar2.b, j2);
            if ((!zA || !zA2) && (zA || zA2)) {
                ygVar = zA ? ygVar : ygVar2;
                float[] fArrA = hm.m;
                yg1 yg1Var = ((lx0) ygVar).d;
                float[] fArrA2 = zA ? yg1Var.a() : fArrA;
                fArrA = zA2 ? yg1Var.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            }
        }
        this(ygVar2, ygVarL, ygVarL2, fArr);
    }
}
