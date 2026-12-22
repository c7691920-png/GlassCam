package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class l51 {
    public final c71 a;
    public final c71 b;
    public final c71 c;
    public final float d;

    public l51(c71 c71Var, c71 c71Var2, c71 c71Var3, float f) {
        this.a = c71Var;
        this.b = c71Var2;
        this.c = c71Var3;
        this.d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l51)) {
            return false;
        }
        l51 l51Var = (l51) obj;
        return g60.p(this.a, l51Var.a) && g60.p(this.b, l51Var.b) && g60.p(this.c, l51Var.c) && Float.compare(this.d, l51Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SmoothCamMotion(mainSpring=" + this.a + ", bouncySpring=" + this.b + ", snappySpring=" + this.c + ", animScale=" + this.d + ")";
    }
}
