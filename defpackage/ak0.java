package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ak0 {
    public final float[] a = new float[256];
    public final float[] b = new float[256];
    public final float[] c = new float[256];
    public final float d;

    public ak0(boolean z, float f, o20 o20Var) {
        float f2 = (z ? 0.1f : 0.13f) * f * o20Var.k;
        float fMin = Math.min(1.0f, f) * (z ? 0.018f : 0.024f) * o20Var.i;
        float fMax = Math.max(0.58f, Math.min(0.84f, 0.72f / Math.max(0.75f, Math.min(1.35f, o20Var.l))));
        float fMax2 = Math.max(0.0f, o20Var.q);
        this.d = (z ? 0.12f : 0.1f) * f * o20Var.j;
        for (int i = 0; i < 256; i++) {
            float fMax3 = i / 255.0f;
            if (fMax2 > 0.001f) {
                float f3 = 1.0f - fMax3;
                fMax3 = Math.max(0.0f, fMax3 - ((0.185f * fMax2) * ((fk0.A(fMax3, 0.022f, 0.22f) * f3) * f3)));
            }
            float f4 = 1.0f - fMax3;
            float fSqrt = f4 * f4 * f4 * f2 * ((float) Math.sqrt(Math.max(0.0f, 3.2f * fMax3)));
            this.b[i] = fSqrt;
            float f5 = fSqrt + fMax3;
            if (f5 > fMax) {
                float fMax4 = Math.max(0.05f, 1.0f - fMax);
                float fMin2 = Math.min(1.0f, (f5 - fMax) / fMax4);
                f5 = ((1.28f - (0.28f * fMin2)) * fMin2 * fMax4) + fMax;
            }
            this.a[i] = Math.max(0.0f, Math.min(1.0f, f5 - (((float) Math.sin((((double) f5) * 3.141592653589793d) * 2.0d)) * fMin)));
            this.c[i] = Math.min(1.0f, (f4 * 5.0f) + 0.15f) * Math.min(1.0f, fMax3 * 4.5f);
        }
    }
}
