package defpackage;

import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
public final class c4 extends s70 implements gx {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c4(Object obj, Object obj2, Object obj3, int i) {
        super(2);
        this.e = i;
        this.f = obj;
        this.g = obj2;
        this.h = obj3;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        switch (this.e) {
            case 0:
                sj sjVar = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar.B()) {
                    sjVar.P();
                } else {
                    dk.a((AndroidComposeView) this.f, (v5) this.g, (ri) this.h, sjVar, 0);
                }
                break;
            default:
                float fFloatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                xv0 xv0Var = (xv0) this.f;
                float f = fFloatValue - xv0Var.d;
                p11 p11Var = (p11) this.g;
                long jG = p11Var.g(p11Var.c(f));
                p11 p11Var2 = ((m11) this.h).a;
                xv0Var.d += p11Var.c(p11Var.f(p11.a(p11Var2, p11Var2.h, jG, 1)));
                break;
        }
        return ie1.a;
    }
}
