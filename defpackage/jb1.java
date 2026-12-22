package defpackage;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class jb1 {
    public final k7 a;
    public final vb1 b;
    public final List c;
    public final int d;
    public final boolean e;
    public final int f;
    public final rn g;
    public final LayoutDirection h;
    public final fw i;
    public final long j;

    public jb1(k7 k7Var, vb1 vb1Var, List list, int i, boolean z, int i2, rn rnVar, LayoutDirection layoutDirection, fw fwVar, long j) {
        this.a = k7Var;
        this.b = vb1Var;
        this.c = list;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = rnVar;
        this.h = layoutDirection;
        this.i = fwVar;
        this.j = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jb1)) {
            return false;
        }
        jb1 jb1Var = (jb1) obj;
        return g60.p(this.a, jb1Var.a) && g60.p(this.b, jb1Var.b) && this.c.equals(jb1Var.c) && this.d == jb1Var.d && this.e == jb1Var.e && wk0.w(this.f, jb1Var.f) && g60.p(this.g, jb1Var.g) && this.h == jb1Var.h && g60.p(this.i, jb1Var.i) && rk.b(this.j, jb1Var.j);
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + r71.a(this.f, r71.b((((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31) + this.d) * 31, 31, this.e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TextLayoutInput(text=");
        sb.append((Object) this.a);
        sb.append(", style=");
        sb.append(this.b);
        sb.append(", placeholders=");
        sb.append(this.c);
        sb.append(", maxLines=");
        sb.append(this.d);
        sb.append(", softWrap=");
        sb.append(this.e);
        sb.append(", overflow=");
        int i = this.f;
        if (wk0.w(i, 1)) {
            str = "Clip";
        } else if (wk0.w(i, 2)) {
            str = "Ellipsis";
        } else {
            str = wk0.w(i, 3) ? "Visible" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", density=");
        sb.append(this.g);
        sb.append(", layoutDirection=");
        sb.append(this.h);
        sb.append(", fontFamilyResolver=");
        sb.append(this.i);
        sb.append(", constraints=");
        sb.append((Object) rk.k(this.j));
        sb.append(')');
        return sb.toString();
    }
}
