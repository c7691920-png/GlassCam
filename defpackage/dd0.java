package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dd0 {
    public float a = 0.0f;
    public float b = 0.0f;
    public float c = 0.0f;

    public final void a(float f) {
        float fMax = Math.max(0.001f, Math.min(0.05f, f));
        double dMin = Math.min(0.89f, 0.9999d);
        double d = 14.9f;
        double d2 = dMin * d;
        double dSqrt = Math.sqrt(Math.max(1.0E-7d, 1.0d - (dMin * dMin))) * d;
        double d3 = this.a - this.b;
        double d4 = d2 * d3;
        double d5 = (((double) this.c) + d4) / dSqrt;
        double d6 = fMax;
        double dExp = Math.exp((-d2) * d6);
        double d7 = d6 * dSqrt;
        double dCos = Math.cos(d7);
        double dSin = Math.sin(d7);
        this.a = (float) ((((d5 * dSin) + (d3 * dCos)) * dExp) + ((double) this.b));
        this.c = (float) (((((d5 * dSqrt) - d4) * dCos) - (((d5 * d2) + (d3 * dSqrt)) * dSin)) * dExp);
    }
}
