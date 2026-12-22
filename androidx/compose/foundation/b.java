package androidx.compose.foundation;

import defpackage.a50;
import defpackage.cx;
import defpackage.f60;
import defpackage.hx;
import defpackage.hy0;
import defpackage.mk0;
import defpackage.nj;
import defpackage.ol0;
import defpackage.pk0;
import defpackage.s70;
import defpackage.sj;
import defpackage.w40;

/* JADX INFO: loaded from: classes.dex */
public final class b extends s70 implements hx {
    public final /* synthetic */ boolean e;
    public final /* synthetic */ String f;
    public final /* synthetic */ hy0 g;
    public final /* synthetic */ cx h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(boolean z, String str, hy0 hy0Var, cx cxVar) {
        super(3);
        this.e = z;
        this.f = str;
        this.g = hy0Var;
        this.h = cxVar;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        ol0 ol0Var;
        pk0 pk0VarH;
        sj sjVar = (sj) obj2;
        ((Number) obj3).intValue();
        sjVar.U(-756081143);
        w40 w40Var = (w40) sjVar.k(e.a);
        boolean z = w40Var instanceof a50;
        if (z) {
            sjVar.U(617140216);
            sjVar.p(false);
            ol0Var = null;
        } else {
            sjVar.U(617248189);
            Object objK = sjVar.K();
            if (objK == nj.a) {
                objK = new ol0();
                sjVar.d0(objK);
            }
            ol0Var = (ol0) objK;
            sjVar.p(false);
        }
        ol0 ol0Var2 = ol0Var;
        mk0 mk0Var = mk0.a;
        boolean z2 = this.e;
        String str = this.f;
        hy0 hy0Var = this.g;
        cx cxVar = this.h;
        if (z) {
            pk0VarH = new ClickableElement(ol0Var2, (a50) w40Var, z2, str, hy0Var, cxVar);
        } else if (w40Var == null) {
            pk0VarH = new ClickableElement(ol0Var2, null, z2, str, hy0Var, cxVar);
        } else {
            pk0VarH = ol0Var2 != null ? e.a(mk0Var, ol0Var2, w40Var).h(new ClickableElement(ol0Var2, null, z2, str, hy0Var, cxVar)) : f60.m(mk0Var, new c(w40Var, z2, str, hy0Var, cxVar));
        }
        sjVar.p(false);
        return pk0VarH;
    }
}
