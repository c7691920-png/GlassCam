package defpackage;

import androidx.compose.foundation.gestures.Orientation;

/* JADX INFO: loaded from: classes.dex */
public final class da0 extends s70 implements cx {
    public final /* synthetic */ int e;
    public final /* synthetic */ ga0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ da0(ga0 ga0Var, int i) {
        super(0);
        this.e = i;
        this.f = ga0Var;
    }

    @Override // defpackage.cx
    public final Object a() {
        long jL;
        switch (this.e) {
            case 0:
                ga0 ga0Var = this.f;
                za0 za0Var = ga0Var.r.a;
                if (za0Var.g().n == Orientation.d) {
                    dj0 dj0Var = za0Var.g().q;
                    jL = wi0.l(dj0Var.f(), dj0Var.g()) & 4294967295L;
                } else {
                    dj0 dj0Var2 = za0Var.g().q;
                    jL = wi0.l(dj0Var2.f(), dj0Var2.g()) >> 32;
                }
                int i = (int) jL;
                za0 za0Var2 = ga0Var.r.a;
                return Float.valueOf(i - ((-za0Var2.g().k) + za0Var2.g().o));
            case 1:
                za0 za0Var3 = this.f.r.a;
                return Float.valueOf((((or0) za0Var3.d.b).g() * 500) + ((or0) za0Var3.d.c).g());
            default:
                za0 za0Var4 = this.f.r.a;
                int iG = ((or0) za0Var4.d.b).g();
                int iG2 = ((or0) za0Var4.d.c).g();
                return Float.valueOf(za0Var4.b() ? (iG * 500) + iG2 + 100 : (iG * 500) + iG2);
        }
    }
}
