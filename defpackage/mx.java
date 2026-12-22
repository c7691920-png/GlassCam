package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class mx extends jb implements lx, c70, kx {
    public final int j;
    public final int k;

    public mx(int i, Class cls, String str, String str2, int i2) {
        this(i, i2, cls, ib.d, str, str2);
    }

    @Override // defpackage.jb
    public final c70 b() {
        bw0.a.getClass();
        return this;
    }

    @Override // defpackage.lx
    public final int c() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mx) {
            mx mxVar = (mx) obj;
            return this.g.equals(mxVar.g) && this.h.equals(mxVar.h) && this.k == mxVar.k && this.j == mxVar.j && g60.p(this.e, mxVar.e) && h().equals(mxVar.h());
        }
        if (!(obj instanceof mx)) {
            return false;
        }
        c70 c70Var = this.d;
        if (c70Var == null) {
            b();
            this.d = this;
            c70Var = this;
        }
        return obj.equals(c70Var);
    }

    public final int hashCode() {
        h();
        return this.h.hashCode() + ((this.g.hashCode() + (h().hashCode() * 31)) * 31);
    }

    public final String toString() {
        c70 c70Var = this.d;
        if (c70Var == null) {
            b();
            this.d = this;
            c70Var = this;
        }
        if (c70Var != this) {
            return c70Var.toString();
        }
        String str = this.g;
        if ("<init>".equals(str)) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + str + " (Kotlin reflection is not available)";
    }

    public mx(int i, int i2, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.j = i;
        this.k = 0;
    }
}
