package defpackage;

import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class pi1 extends s70 implements gx {
    public final /* synthetic */ int e;
    public final /* synthetic */ qi1 f;
    public final /* synthetic */ ri g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pi1(qi1 qi1Var, ri riVar, int i) {
        super(2);
        this.e = i;
        this.f = qi1Var;
        this.g = riVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        switch (this.e) {
            case 0:
                sj sjVar = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar.B()) {
                    sjVar.P();
                } else {
                    i4.a(this.f.d, this.g, sjVar, 0);
                }
                break;
            default:
                sj sjVar2 = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar2.B()) {
                    sjVar2.P();
                } else {
                    qi1 qi1Var = this.f;
                    Object tag = qi1Var.d.getTag(2131034165);
                    Set set = (tag instanceof Set) && (!(tag instanceof e70) || (tag instanceof i70)) ? (Set) tag : null;
                    AndroidComposeView androidComposeView = qi1Var.d;
                    if (set == null) {
                        Object parent = androidComposeView.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        Object tag2 = view != null ? view.getTag(2131034165) : null;
                        set = (!(tag2 instanceof Set) || ((tag2 instanceof e70) && !(tag2 instanceof i70))) ? null : (Set) tag2;
                    }
                    if (set != null) {
                        set.add(sjVar2.c);
                        sjVar2.p = true;
                        sjVar2.B = true;
                        sjVar2.c.b();
                        sjVar2.G.b();
                        h51 h51Var = sjVar2.H;
                        f51 f51Var = h51Var.a;
                        h51Var.e = f51Var.l;
                        h51Var.f = f51Var.m;
                    }
                    boolean zH = sjVar2.h(qi1Var);
                    Object objK = sjVar2.K();
                    w4 w4Var = nj.a;
                    if (zH || objK == w4Var) {
                        objK = new ni1(qi1Var, null);
                        sjVar2.d0(objK);
                    }
                    g60.d(sjVar2, (gx) objK, androidComposeView);
                    boolean zH2 = sjVar2.h(qi1Var);
                    Object objK2 = sjVar2.K();
                    if (zH2 || objK2 == w4Var) {
                        objK2 = new oi1(qi1Var, null);
                        sjVar2.d0(objK2);
                    }
                    g60.d(sjVar2, (gx) objK2, androidComposeView);
                    vi1.b(p50.a.a(set), wi0.W(-1193460702, new pi1(qi1Var, this.g, 0), sjVar2), sjVar2, 56);
                }
                break;
        }
        return ie1.a;
    }
}
