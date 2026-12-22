package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class hh extends s70 implements ex {
    public final /* synthetic */ vs0[] e;
    public final /* synthetic */ ih f;
    public final /* synthetic */ int g;
    public final /* synthetic */ ej0 h;
    public final /* synthetic */ int[] i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh(vs0[] vs0VarArr, ih ihVar, int i, ej0 ej0Var, int[] iArr) {
        super(1);
        this.e = vs0VarArr;
        this.f = ihVar;
        this.g = i;
        this.h = ej0Var;
        this.i = iArr;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        us0 us0Var = (us0) obj;
        vs0[] vs0VarArr = this.e;
        int length = vs0VarArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            vs0 vs0Var = vs0VarArr[i];
            g60.s(vs0Var);
            boolean z = vs0Var.m() instanceof qy0;
            LayoutDirection layoutDirection = this.h.getLayoutDirection();
            ih ihVar = this.f;
            ihVar.getClass();
            us0.d(us0Var, vs0Var, ihVar.b.a(0, this.g - vs0Var.d, layoutDirection), this.i[i2]);
            i++;
            i2++;
        }
        return ie1.a;
    }
}
