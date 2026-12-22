package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class so0 extends ok0 implements y70 {
    public ex q;
    public long r;

    @Override // defpackage.ok0
    public final boolean n0() {
        return true;
    }

    @Override // defpackage.y70
    public final void y(long j) {
        if (z50.a(this.r, j)) {
            return;
        }
        this.q.g(new z50(j));
        this.r = j;
    }
}
