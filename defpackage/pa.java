package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pa implements oa {
    public final nd1 b = vi1.Q(125, new bm(0.25f, 0.1f, 0.25f));

    @Override // defpackage.oa
    public final float a(float f, float f2, float f3) {
        float fAbs = Math.abs((f2 + f) - f);
        float f4 = (0.3f * f3) - (0.0f * fAbs);
        float f5 = f3 - f4;
        if ((fAbs <= f3) && f5 < fAbs) {
            f4 = f3 - fAbs;
        }
        return f - f4;
    }

    @Override // defpackage.oa
    public final b7 b() {
        return this.b;
    }
}
