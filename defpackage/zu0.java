package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zu0 extends s70 implements ex {
    public final /* synthetic */ float e;
    public final /* synthetic */ hg f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu0(float f, hg hgVar, int i) {
        super(1);
        this.e = f;
        this.f = hgVar;
        this.g = i;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        x11 x11Var = (x11) obj;
        Float fValueOf = Float.valueOf(this.e);
        hg hgVar = this.f;
        if (hgVar.a()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + hgVar + '.');
        }
        float f = hgVar.a;
        if (!hg.b(fValueOf, Float.valueOf(f)) || hg.b(Float.valueOf(f), fValueOf)) {
            float f2 = hgVar.b;
            if (hg.b(Float.valueOf(f2), fValueOf) && !hg.b(fValueOf, Float.valueOf(f2))) {
                fValueOf = Float.valueOf(f2);
            }
        } else {
            fValueOf = Float.valueOf(f);
        }
        yu0 yu0Var = new yu0(fValueOf.floatValue(), hgVar, this.g);
        k70[] k70VarArr = h21.a;
        i21 i21Var = f21.c;
        k70 k70Var = h21.a[1];
        i21Var.a(x11Var, yu0Var);
        return ie1.a;
    }
}
