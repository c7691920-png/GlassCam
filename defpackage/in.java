package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class in implements m01 {
    public final /* synthetic */ jn a;

    public in(jn jnVar) {
        this.a = jnVar;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [ex, s70] */
    @Override // defpackage.m01
    public final float a(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        jn jnVar = this.a;
        float fFloatValue = ((Number) jnVar.a.g(Float.valueOf(f))).floatValue();
        jnVar.e.setValue(Boolean.valueOf(fFloatValue > 0.0f));
        jnVar.f.setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}
