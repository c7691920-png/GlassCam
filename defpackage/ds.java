package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ds {
    public static final ds b = new ds(new bd1(null, null, false, null, 63));
    public final bd1 a;

    public ds(bd1 bd1Var) {
        this.a = bd1Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ds) && g60.p(((ds) obj).a, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "EnterTransition.None";
        }
        StringBuilder sb = new StringBuilder("EnterTransition: \nFade - ");
        wt wtVar = this.a.a;
        sb.append(wtVar != null ? wtVar.toString() : null);
        sb.append(",\nSlide - ");
        sb.append((String) null);
        sb.append(",\nShrink - ");
        sb.append((String) null);
        sb.append(",\nScale - ");
        sb.append((String) null);
        return sb.toString();
    }
}
