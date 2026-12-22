package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vq {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final int d;

    public vq(int i, int i2, boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vq)) {
            return false;
        }
        vq vqVar = (vq) obj;
        return this.a == vqVar.a && this.b == vqVar.b && this.c == vqVar.c && this.d == vqVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + r71.a(this.c, r71.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        return "HistoryUiState(canUndo=" + this.a + ", canRedo=" + this.b + ", undoDepth=" + this.c + ", redoDepth=" + this.d + ")";
    }
}
