package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class xo implements su {
    public final su d;

    public xo(su suVar) {
        this.d = suVar;
    }

    @Override // defpackage.su
    public final Object c(tu tuVar, hl hlVar) {
        aw0 aw0Var = new aw0();
        aw0Var.d = wi0.f;
        Object objC = this.d.c(new r6(this, aw0Var, tuVar, 1), hlVar);
        return objC == CoroutineSingletons.d ? objC : ie1.a;
    }
}
