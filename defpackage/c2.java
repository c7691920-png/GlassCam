package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c2 {
    public final boolean a = false;
    public final float b = 0.2f;
    public final float c = 0.2f;
    public final float d = 0.8f;
    public final float e = 0.8f;
    public final boolean f = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c2)) {
            return false;
        }
        c2 c2Var = (c2) obj;
        return this.a == c2Var.a && Float.compare(this.b, c2Var.b) == 0 && Float.compare(this.c, c2Var.c) == 0 && Float.compare(this.d, c2Var.d) == 0 && Float.compare(this.e, c2Var.e) == 0 && this.f == c2Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + z1.g(this.e, z1.g(this.d, z1.g(this.c, z1.g(this.b, Boolean.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "AiComposeOverlayUi(active=" + this.a + ", left=" + this.b + ", top=" + this.c + ", right=" + this.d + ", bottom=" + this.e + ", aligned=" + this.f + ")";
    }
}
