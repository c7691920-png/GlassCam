package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface nk0 extends pk0 {
    @Override // defpackage.pk0
    default boolean c(ex exVar) {
        return ((Boolean) exVar.g(this)).booleanValue();
    }

    @Override // defpackage.pk0
    default Object f(Object obj, gx gxVar) {
        return gxVar.f(obj, this);
    }
}
