package defpackage;

import androidx.compose.runtime.Recomposer$State;

/* JADX INFO: loaded from: classes.dex */
public final class jv0 extends z81 implements gx {
    public /* synthetic */ Object h;

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((jv0) h((hl) obj2, (Recomposer$State) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        jv0 jv0Var = new jv0(2, hlVar);
        jv0Var.h = obj;
        return jv0Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        k2.B(obj);
        return Boolean.valueOf(((Recomposer$State) this.h) == Recomposer$State.d);
    }
}
