package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lr implements s40 {
    public final boolean d;

    public lr(boolean z) {
        this.d = z;
    }

    @Override // defpackage.s40
    public final boolean b() {
        return this.d;
    }

    @Override // defpackage.s40
    public final xn0 d() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.d ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
