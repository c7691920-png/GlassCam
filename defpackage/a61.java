package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a61 extends w71 {
    public long c;

    public a61(long j) {
        this.c = j;
    }

    @Override // defpackage.w71
    public final void a(w71 w71Var) {
        g60.t(w71Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.c = ((a61) w71Var).c;
    }

    @Override // defpackage.w71
    public final w71 b() {
        return new a61(this.c);
    }
}
