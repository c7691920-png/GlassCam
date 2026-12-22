package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gl implements wl {
    public final pl d;

    public gl(pl plVar) {
        this.d = plVar;
    }

    @Override // defpackage.wl
    public final pl getCoroutineContext() {
        return this.d;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.d + ')';
    }
}
