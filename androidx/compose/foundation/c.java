package androidx.compose.foundation;

import defpackage.cx;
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
public final class c extends s70 implements hx {
    public final /* synthetic */ w40 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ hy0 h;
    public final /* synthetic */ cx i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(w40 w40Var, boolean z, String str, hy0 hy0Var, cx cxVar) {
        super(3);
        this.e = w40Var;
        this.f = z;
        this.g = str;
        this.h = hy0Var;
        this.i = cxVar;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        sj sjVar = (sj) obj2;
        ((Number) obj3).intValue();
        sjVar.U(-1525724089);
        Object objK = sjVar.K();
        if (objK == nj.a) {
            objK = new ol0();
            sjVar.d0(objK);
        }
        ol0 ol0Var = (ol0) objK;
        pk0 pk0VarH = e.a(mk0.a, ol0Var, this.e).h(new ClickableElement(ol0Var, null, this.f, this.g, this.h, this.i));
        sjVar.p(false);
        return pk0VarH;
    }
}
