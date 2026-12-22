package defpackage;

import android.graphics.ColorFilter;

/* JADX INFO: loaded from: classes.dex */
public final class k9 {
    public final ColorFilter a;
    public final long b;
    public final int c;

    public k9(long j, int i, ColorFilter colorFilter) {
        this.a = colorFilter;
        this.b = j;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k9)) {
            return false;
        }
        k9 k9Var = (k9) obj;
        return sg.c(this.b, k9Var.b) && hm.E(this.c, k9Var.c);
    }

    public final int hashCode() {
        int i = sg.h;
        return Integer.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BlendModeColorFilter(color=");
        z1.u(this.b, sb, ", blendMode=");
        int i = this.c;
        if (hm.E(i, 0)) {
            str = "Clear";
        } else if (hm.E(i, 1)) {
            str = "Src";
        } else if (hm.E(i, 2)) {
            str = "Dst";
        } else if (hm.E(i, 3)) {
            str = "SrcOver";
        } else if (hm.E(i, 4)) {
            str = "DstOver";
        } else if (hm.E(i, 5)) {
            str = "SrcIn";
        } else if (hm.E(i, 6)) {
            str = "DstIn";
        } else if (hm.E(i, 7)) {
            str = "SrcOut";
        } else if (hm.E(i, 8)) {
            str = "DstOut";
        } else if (hm.E(i, 9)) {
            str = "SrcAtop";
        } else if (hm.E(i, 10)) {
            str = "DstAtop";
        } else if (hm.E(i, 11)) {
            str = "Xor";
        } else if (hm.E(i, 12)) {
            str = "Plus";
        } else if (hm.E(i, 13)) {
            str = "Modulate";
        } else if (hm.E(i, 14)) {
            str = "Screen";
        } else if (hm.E(i, 15)) {
            str = "Overlay";
        } else if (hm.E(i, 16)) {
            str = "Darken";
        } else if (hm.E(i, 17)) {
            str = "Lighten";
        } else if (hm.E(i, 18)) {
            str = "ColorDodge";
        } else if (hm.E(i, 19)) {
            str = "ColorBurn";
        } else if (hm.E(i, 20)) {
            str = "HardLight";
        } else if (hm.E(i, 21)) {
            str = "Softlight";
        } else if (hm.E(i, 22)) {
            str = "Difference";
        } else if (hm.E(i, 23)) {
            str = "Exclusion";
        } else if (hm.E(i, 24)) {
            str = "Multiply";
        } else if (hm.E(i, 25)) {
            str = "Hue";
        } else if (hm.E(i, 26)) {
            str = "Saturation";
        } else if (hm.E(i, 27)) {
            str = "Color";
        } else {
            str = hm.E(i, 28) ? "Luminosity" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
