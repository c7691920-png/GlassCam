package defpackage;

import androidx.compose.ui.viewinterop.a;

/* JADX INFO: loaded from: classes.dex */
public final class e6 extends s70 implements gx {
    public final /* synthetic */ ex e;
    public final /* synthetic */ pk0 f;
    public final /* synthetic */ ex g;
    public final /* synthetic */ ex h;
    public final /* synthetic */ ex i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(ex exVar, pk0 pk0Var, ex exVar2, ex exVar3, ex exVar4, int i) {
        super(2);
        this.e = exVar;
        this.f = pk0Var;
        this.g = exVar2;
        this.h = exVar3;
        this.i = exVar4;
        this.j = i;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iO = eo0.o(this.j | 1);
        pk0 pk0Var = this.f;
        ex exVar = this.g;
        a.a(this.e, pk0Var, exVar, this.h, this.i, (sj) obj, iO);
        return ie1.a;
    }
}
