package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lu {
    public final float a;
    public final float b;

    public lu(float f, rn rnVar) {
        this.a = f;
        float density = rnVar.getDensity();
        float f2 = mu.a;
        this.b = density * 386.0878f * 160.0f * 0.84f;
    }

    public final ku a(float f) {
        double dB = b(f);
        double d = mu.a;
        double d2 = d - 1.0d;
        return new ku(f, (float) (Math.exp((d / d2) * dB) * ((double) (this.a * this.b))), (long) (Math.exp(dB / d2) * 1000.0d));
    }

    public final double b(float f) {
        float[] fArr = u4.a;
        return Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) (this.a * this.b)));
    }
}
