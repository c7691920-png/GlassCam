package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ed0 {
    public final dd0 a = new dd0();
    public final dd0 b = new dd0();
    public float c = 0.0f;
    public float d = 0.0f;
    public float e = 1.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public float h = 0.0f;
    public long i = 0;

    public final float a() {
        return Math.max(0.8f, Math.min(1.26f, this.a.a + 1.0f));
    }

    public final float b() {
        return Math.max(0.76f, Math.min(1.24f, this.b.a + 1.0f));
    }

    public final void c() {
        dd0 dd0Var = this.a;
        dd0Var.a = 0.0f;
        dd0Var.b = 0.0f;
        dd0Var.c = 0.0f;
        dd0 dd0Var2 = this.b;
        dd0Var2.a = 0.0f;
        dd0Var2.b = 0.0f;
        dd0Var2.c = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
        this.h = 0.0f;
        this.i = 0L;
    }

    public final void d(float f, float f2, float f3) {
        long jNanoTime = System.nanoTime();
        long j = this.i;
        float fMax = j == 0 ? 0.016666668f : Math.max(0.002f, Math.min(0.05f, (jNanoTime - j) * 1.0E-9f));
        this.i = jNanoTime;
        float fMax2 = Math.max(0.5f, f2);
        float fHypot = (float) Math.hypot(f, 0.0f);
        if (fHypot > 8.0f * fMax2) {
            float fExp = 1.0f - ((float) Math.exp((-fMax) / 0.024f));
            float f4 = this.e;
            this.e = (((f / fHypot) - f4) * fExp) + f4;
            float f5 = this.f;
            this.f = (((0.0f / fHypot) - f5) * fExp) + f5;
        }
        float f6 = -fMax;
        float fExp2 = 1.0f - ((float) Math.exp(f6 / 0.039f));
        float f7 = this.c;
        float fA = z1.a(fHypot, f7, fExp2, f7);
        this.c = fA;
        float f8 = this.d;
        float fA2 = z1.a(fA, f8, fExp2, f8);
        this.d = fA2;
        float fTanh = ((float) Math.tanh((fA - fA2) / (107.0f * fMax2))) * f3;
        float f9 = (fTanh > 0.0f ? 0.21f : 0.26f) * fTanh;
        float f10 = (-fTanh) * (fTanh > 0.0f ? 0.35f : 0.24f);
        float f11 = this.e;
        float f12 = f11 * f11;
        float f13 = this.f;
        float f14 = (f13 * f13) + f12;
        float f15 = f14 > 1.0E-5f ? f12 / f14 : 1.0f;
        float f16 = 1.0f - f15;
        dd0 dd0Var = this.a;
        dd0Var.b = (f10 * f16) + (f9 * f15);
        float f17 = f10 * f15;
        dd0 dd0Var2 = this.b;
        dd0Var2.b = f17 + (f9 * f16);
        dd0Var.a(fMax);
        dd0Var2.a(fMax);
        float fMin = Math.min(1.0f, this.c / (fMax2 * 480.0f));
        this.g = ((((1.45f * fMin) + 0.35f) * fMax) + this.g) % 1.0f;
        float f18 = this.h;
        this.h = z1.a(1.0f, (float) Math.exp(f6 / 0.09f), fMin - f18, f18);
    }
}
