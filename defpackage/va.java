package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class va implements cb1 {
    public final p31 d;
    public final float e;

    public va(p31 p31Var, float f) {
        this.d = p31Var;
        this.e = f;
    }

    @Override // defpackage.cb1
    public final float a() {
        return this.e;
    }

    @Override // defpackage.cb1
    public final long c() {
        int i = sg.h;
        return sg.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof va)) {
            return false;
        }
        va vaVar = (va) obj;
        return g60.p(this.d, vaVar.d) && Float.compare(this.e, vaVar.e) == 0;
    }

    @Override // defpackage.cb1
    public final ta g() {
        return this.d;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + (this.d.hashCode() * 31);
    }

    public final String toString() {
        return "BrushStyle(value=" + this.d + ", alpha=" + this.e + ')';
    }
}
