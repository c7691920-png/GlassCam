package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class p21 implements tu {
    public final o21 d;

    public p21(o21 o21Var) {
        this.d = o21Var;
    }

    @Override // defpackage.tu
    public final Object b(Object obj, hl hlVar) {
        Object objF = this.d.f(hlVar, obj);
        return objF == CoroutineSingletons.d ? objF : ie1.a;
    }
}
