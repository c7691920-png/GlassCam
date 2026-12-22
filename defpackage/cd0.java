package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cd0 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float[] e;

    public cd0(float f, float f2, float f3) {
        float fTan;
        float fI;
        float fMax = Math.max(1.0f, f);
        this.a = fMax;
        this.b = f2;
        this.c = f3;
        this.d = 1.5f;
        int iMax = Math.max(2, ((int) Math.ceil(fMax * 2.0f)) + 1);
        this.e = new float[iMax];
        float f4 = 0.0f;
        for (int i = 0; i < iMax; i++) {
            float f5 = i * 0.5f;
            float f6 = this.a;
            if (f6 <= 0.001f || f5 >= f6) {
                fTan = 0.0f;
            } else {
                if (f6 <= 0.001f || f5 >= f6) {
                    fI = 0.0f;
                } else {
                    float fMax2 = Math.max(0.001f, Math.min(0.999f, f5 / f6));
                    fI = (f2 / f6) * ((wi0.I(fMax2 + 0.001f) - wi0.I(fMax2 - 0.001f)) / 0.002f);
                }
                double dAtan = Math.atan(fI);
                fTan = (float) (Math.tan(dAtan - Math.asin(Math.max(-0.9999d, Math.min(0.9999d, Math.sin(dAtan) / ((double) 1.5f))))) * ((double) ((wi0.I(Math.max(0.0f, f5) / f6) * f2) + f3)));
            }
            this.e[i] = fTan;
            float fAbs = Math.abs(fTan);
            if (fAbs > f4) {
                f4 = fAbs;
            }
        }
    }
}
