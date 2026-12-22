package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c61 extends w71 {
    public Object c;

    public c61(Object obj) {
        this.c = obj;
    }

    @Override // defpackage.w71
    public final void a(w71 w71Var) {
        g60.t(w71Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
        this.c = ((c61) w71Var).c;
    }

    @Override // defpackage.w71
    public final w71 b() {
        return new c61(this.c);
    }
}
