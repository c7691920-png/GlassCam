package defpackage;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class y80 extends j80 {
    public final /* synthetic */ b90 b;
    public final /* synthetic */ gx c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y80(b90 b90Var, gx gxVar, String str) {
        super(str);
        this.b = b90Var;
        this.c = gxVar;
    }

    @Override // defpackage.cj0
    public final dj0 b(ej0 ej0Var, List list, long j) {
        b90 b90Var = this.b;
        LayoutDirection layoutDirection = ej0Var.getLayoutDirection();
        w80 w80Var = b90Var.k;
        w80Var.d = layoutDirection;
        w80Var.e = ej0Var.getDensity();
        w80Var.f = ej0Var.p();
        boolean z = ej0Var.z();
        gx gxVar = this.c;
        if (z || b90Var.d.f == null) {
            b90Var.g = 0;
            dj0 dj0Var = (dj0) gxVar.f(w80Var, new rk(j));
            return new x80(dj0Var, b90Var, b90Var.g, dj0Var, 1);
        }
        b90Var.h = 0;
        dj0 dj0Var2 = (dj0) gxVar.f(b90Var.l, new rk(j));
        return new x80(dj0Var2, b90Var, b90Var.h, dj0Var2, 0);
    }
}
