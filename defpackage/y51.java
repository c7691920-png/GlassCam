package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y51 extends w71 {
    public float c;

    public y51(float f) {
        this.c = f;
    }

    @Override // defpackage.w71
    public final void a(w71 w71Var) {
        g60.t(w71Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.c = ((y51) w71Var).c;
    }

    @Override // defpackage.w71
    public final w71 b() {
        return new y51(this.c);
    }
}
