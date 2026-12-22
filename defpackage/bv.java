package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bv extends z81 implements gx {
    public /* synthetic */ int h;

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((bv) h((hl) obj2, Integer.valueOf(((Number) obj).intValue()))).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        bv bvVar = new bv(2, hlVar);
        bvVar.h = ((Number) obj).intValue();
        return bvVar;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        k2.B(obj);
        return Boolean.valueOf(this.h > 0);
    }
}
