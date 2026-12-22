package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w8 extends vi1 {
    public sk0 j;

    @Override // defpackage.vi1
    public final boolean n(cv0 cv0Var) {
        return cv0Var == this.j.getKey();
    }

    @Override // defpackage.vi1
    public final Object s(cv0 cv0Var) {
        if (cv0Var == this.j.getKey()) {
            return this.j.getValue();
        }
        g60.Z("Check failed.");
        throw null;
    }
}
