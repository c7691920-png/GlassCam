package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xb0 {
    public static final xb0 c = new xb0(wb0.b, 17);
    public final float a;
    public final int b;

    public xb0(float f, int i) {
        this.a = f;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xb0)) {
            return false;
        }
        xb0 xb0Var = (xb0) obj;
        float f = xb0Var.a;
        float f2 = wb0.a;
        return Float.compare(this.a, f) == 0 && this.b == xb0Var.b;
    }

    public final int hashCode() {
        float f = wb0.a;
        return Integer.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("LineHeightStyle(alignment=");
        float f = this.a;
        if (f == 0.0f) {
            float f2 = wb0.a;
            str = "LineHeightStyle.Alignment.Top";
        } else if (f == wb0.a) {
            str = "LineHeightStyle.Alignment.Center";
        } else if (f == wb0.b) {
            str = "LineHeightStyle.Alignment.Proportional";
        } else if (f == wb0.c) {
            str = "LineHeightStyle.Alignment.Bottom";
        } else {
            str = "LineHeightStyle.Alignment(topPercentage = " + f + ')';
        }
        sb.append((Object) str);
        sb.append(", trim=");
        int i = this.b;
        if (i == 1) {
            str2 = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i == 16) {
            str2 = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i == 17) {
            str2 = "LineHeightStyle.Trim.Both";
        } else {
            str2 = i == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
        sb.append((Object) str2);
        sb.append(')');
        return sb.toString();
    }
}
