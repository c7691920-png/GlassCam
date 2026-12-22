package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m61 extends w71 {
    public z c;
    public int d;
    public int e;

    public m61(z zVar) {
        this.c = zVar;
    }

    @Override // defpackage.w71
    public final void a(w71 w71Var) {
        synchronized (g60.l) {
            g60.t(w71Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>");
            this.c = ((m61) w71Var).c;
            this.d = ((m61) w71Var).d;
            this.e = ((m61) w71Var).e;
        }
    }

    @Override // defpackage.w71
    public final w71 b() {
        return new m61(this.c);
    }
}
