package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class cx0 extends b9 {
    public cx0(hl hlVar) {
        super(hlVar);
        if (hlVar != null && hlVar.m() != or.d) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // defpackage.hl
    public final pl m() {
        return or.d;
    }
}
