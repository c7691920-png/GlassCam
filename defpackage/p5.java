package defpackage;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class p5 extends z81 implements gx {
    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((p5) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new p5(2, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        k2.B(obj);
        return Choreographer.getInstance();
    }
}
