package defpackage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class yt extends cz0 {
    public final HashMap h = new HashMap();

    @Override // defpackage.cz0
    public final zy0 a(Object obj) {
        return (zy0) this.h.get(obj);
    }

    @Override // defpackage.cz0
    public final Object b(Object obj) {
        Object objB = super.b(obj);
        this.h.remove(obj);
        return objB;
    }
}
