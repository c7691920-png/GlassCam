package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yu0 {
    public static final yu0 d = new yu0(0.0f, new hg(0.0f, 0.0f), 0);
    public final float a;
    public final hg b;
    public final int c;

    public yu0(float f, hg hgVar, int i) {
        this.a = f;
        this.b = hgVar;
        this.c = i;
        if (Float.isNaN(f)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public final hg a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yu0)) {
            return false;
        }
        yu0 yu0Var = (yu0) obj;
        return this.a == yu0Var.a && g60.p(this.b, yu0Var.b) && this.c == yu0Var.c;
    }

    public final int hashCode() {
        return ((this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31) + this.c;
    }

    public final String toString() {
        return "ProgressBarRangeInfo(current=" + this.a + ", range=" + this.b + ", steps=" + this.c + ')';
    }
}
