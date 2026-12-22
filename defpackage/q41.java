package defpackage;

import androidx.compose.material3.b;

/* JADX INFO: loaded from: classes.dex */
public final class q41 extends s70 implements gx {
    public final /* synthetic */ c51 e;
    public final /* synthetic */ pk0 f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ i41 h;
    public final /* synthetic */ ol0 i;
    public final /* synthetic */ hx j;
    public final /* synthetic */ hx k;
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q41(c51 c51Var, pk0 pk0Var, boolean z, i41 i41Var, ol0 ol0Var, hx hxVar, hx hxVar2, int i) {
        super(2);
        this.e = c51Var;
        this.f = pk0Var;
        this.g = z;
        this.h = i41Var;
        this.i = ol0Var;
        this.j = hxVar;
        this.k = hxVar2;
        this.l = i;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iO = eo0.o(this.l | 1);
        c51 c51Var = this.e;
        i41 i41Var = this.h;
        ol0 ol0Var = this.i;
        b.c(c51Var, this.f, this.g, i41Var, ol0Var, this.j, this.k, (sj) obj, iO);
        return ie1.a;
    }
}
