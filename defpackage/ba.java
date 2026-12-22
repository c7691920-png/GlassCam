package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class ba extends s70 implements ex {
    public final /* synthetic */ vs0 e;
    public final /* synthetic */ zi0 f;
    public final /* synthetic */ ej0 g;
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ da j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba(vs0 vs0Var, zi0 zi0Var, ej0 ej0Var, int i, int i2, da daVar) {
        super(1);
        this.e = vs0Var;
        this.f = zi0Var;
        this.g = ej0Var;
        this.h = i;
        this.i = i2;
        this.j = daVar;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        LayoutDirection layoutDirection = this.g.getLayoutDirection();
        j9 j9Var = this.j.a;
        aa.b((us0) obj, this.e, this.f, layoutDirection, this.h, this.i, j9Var);
        return ie1.a;
    }
}
