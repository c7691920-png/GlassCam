package defpackage;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class km extends z81 implements gx {
    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((km) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new km(2, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        k2.B(obj);
        return Choreographer.getInstance();
    }
}
