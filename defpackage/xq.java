package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xq {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final int g;

    public xq(float f, float f2, float f3, float f4, float f5, float f6, int i) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = i;
    }

    public static xq a(xq xqVar, float f, float f2, float f3, float f4, int i, int i2) {
        if ((i2 & 1) != 0) {
            f = xqVar.a;
        }
        float f5 = f;
        if ((i2 & 2) != 0) {
            f2 = xqVar.b;
        }
        float f6 = f2;
        if ((i2 & 4) != 0) {
            f3 = xqVar.c;
        }
        float f7 = f3;
        float f8 = xqVar.d;
        float f9 = xqVar.e;
        if ((i2 & 32) != 0) {
            f4 = xqVar.f;
        }
        float f10 = f4;
        if ((i2 & 64) != 0) {
            i = xqVar.g;
        }
        xqVar.getClass();
        return new xq(f5, f6, f7, f8, f9, f10, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xq)) {
            return false;
        }
        xq xqVar = (xq) obj;
        return Float.compare(this.a, xqVar.a) == 0 && Float.compare(this.b, xqVar.b) == 0 && Float.compare(this.c, xqVar.c) == 0 && Float.compare(this.d, xqVar.d) == 0 && Float.compare(this.e, xqVar.e) == 0 && Float.compare(this.f, xqVar.f) == 0 && this.g == xqVar.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + z1.g(this.f, z1.g(this.e, z1.g(this.d, z1.g(this.c, z1.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EditorParamsUi(exposure=");
        sb.append(this.a);
        sb.append(", contrast=");
        sb.append(this.b);
        sb.append(", saturation=");
        sb.append(this.c);
        sb.append(", warmth=");
        sb.append(this.d);
        sb.append(", sharpness=");
        sb.append(this.e);
        sb.append(", straightenDeg=");
        sb.append(this.f);
        sb.append(", filterIndex=");
        return z1.o(sb, this.g, ")");
    }
}
