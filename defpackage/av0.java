package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class av0 extends jb implements k70 {
    public final boolean j;

    public av0(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.j = false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof av0) {
            av0 av0Var = (av0) obj;
            return h().equals(av0Var.h()) && this.g.equals(av0Var.g) && this.h.equals(av0Var.h) && g60.p(this.e, av0Var.e);
        }
        if (obj instanceof k70) {
            return obj.equals(i());
        }
        return false;
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + (h().hashCode() * 31)) * 31);
    }

    public final c70 i() {
        if (this.j) {
            return this;
        }
        c70 c70Var = this.d;
        if (c70Var != null) {
            return c70Var;
        }
        c70 c70VarB = b();
        this.d = c70VarB;
        return c70VarB;
    }

    public final String toString() {
        c70 c70VarI = i();
        return c70VarI != this ? c70VarI.toString() : z1.p(new StringBuilder("property "), this.g, " (Kotlin reflection is not available)");
    }
}
