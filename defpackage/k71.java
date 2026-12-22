package defpackage;

import kotlinx.coroutines.flow.SharingCommand;

/* JADX INFO: loaded from: classes.dex */
public final class k71 extends z81 implements gx {
    public /* synthetic */ Object h;

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((k71) h((hl) obj2, (SharingCommand) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        k71 k71Var = new k71(2, hlVar);
        k71Var.h = obj;
        return k71Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        k2.B(obj);
        return Boolean.valueOf(((SharingCommand) this.h) != SharingCommand.d);
    }
}
