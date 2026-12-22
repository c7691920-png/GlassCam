package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wd1 {
    public final gw a;
    public final vw b;
    public final int c;
    public final int d;
    public final Object e;

    public wd1(gw gwVar, vw vwVar, int i, int i2, Object obj) {
        this.a = gwVar;
        this.b = vwVar;
        this.c = i;
        this.d = i2;
        this.e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wd1)) {
            return false;
        }
        wd1 wd1Var = (wd1) obj;
        return g60.p(this.a, wd1Var.a) && g60.p(this.b, wd1Var.b) && tw.a(this.c, wd1Var.c) && uw.a(this.d, wd1Var.d) && g60.p(this.e, wd1Var.e);
    }

    public final int hashCode() {
        gw gwVar = this.a;
        int iA = r71.a(this.d, r71.a(this.c, (((gwVar == null ? 0 : gwVar.hashCode()) * 31) + this.b.d) * 31, 31), 31);
        Object obj = this.e;
        return iA + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.a);
        sb.append(", fontWeight=");
        sb.append(this.b);
        sb.append(", fontStyle=");
        int i = this.c;
        if (tw.a(i, 0)) {
            str = "Normal";
        } else {
            str = tw.a(i, 1) ? "Italic" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", fontSynthesis=");
        sb.append((Object) uw.b(this.d));
        sb.append(", resourceLoaderCacheKey=");
        sb.append(this.e);
        sb.append(')');
        return sb.toString();
    }
}
