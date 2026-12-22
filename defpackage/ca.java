package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ca extends s70 implements ex {
    public final /* synthetic */ vs0[] e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ej0 g;
    public final /* synthetic */ yv0 h;
    public final /* synthetic */ yv0 i;
    public final /* synthetic */ da j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca(vs0[] vs0VarArr, List list, ej0 ej0Var, yv0 yv0Var, yv0 yv0Var2, da daVar) {
        super(1);
        this.e = vs0VarArr;
        this.f = list;
        this.g = ej0Var;
        this.h = yv0Var;
        this.i = yv0Var2;
        this.j = daVar;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        us0 us0Var = (us0) obj;
        vs0[] vs0VarArr = this.e;
        int length = vs0VarArr.length;
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            vs0 vs0Var = vs0VarArr[i2];
            g60.t(vs0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
            aa.b(us0Var, vs0Var, (zi0) this.f.get(i), this.g.getLayoutDirection(), this.h.d, this.i.d, this.j.a);
            i2++;
            i++;
        }
        return ie1.a;
    }
}
