package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class z51 extends w71 {
    public int c;

    public z51(int i) {
        this.c = i;
    }

    @Override // defpackage.w71
    public final void a(w71 w71Var) {
        g60.t(w71Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.c = ((z51) w71Var).c;
    }

    @Override // defpackage.w71
    public final w71 b() {
        return new z51(this.c);
    }
}
