package defpackage;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class la implements ea {
    public final /* synthetic */ mn d;

    public la(mn mnVar) {
        this.d = mnVar;
    }

    @Override // defpackage.ea
    public final Object k0(un0 un0Var, cx cxVar, z81 z81Var) {
        mn mnVar = this.d;
        if (!((ok0) mnVar).d.p) {
            g60.Z("Cannot get View because the Modifier node is not currently attached.");
            throw null;
        }
        View view = (View) o80.a(g60.U(mnVar));
        long jW = un0Var.w(0L);
        vv0 vv0Var = (vv0) cxVar.a();
        vv0 vv0VarE = vv0Var != null ? vv0Var.e(jW) : null;
        if (vv0VarE != null) {
            view.requestRectangleOnScreen(new Rect((int) vv0VarE.a, (int) vv0VarE.b, (int) vv0VarE.c, (int) vv0VarE.d), false);
        }
        return ie1.a;
    }
}
