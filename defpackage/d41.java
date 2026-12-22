package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d41 {
    public int[] a;
    public Object[] b;
    public int c;

    public final int a(int i, Object obj) {
        int i2 = this.c;
        if (i2 == 0) {
            return -1;
        }
        int iD = yi0.d(i2, i, this.a);
        if (iD < 0 || g60.p(obj, this.b[iD << 1])) {
            return iD;
        }
        int i3 = iD + 1;
        while (i3 < i2 && this.a[i3] == i) {
            if (g60.p(obj, this.b[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iD - 1; i4 >= 0 && this.a[i4] == i; i4--) {
            if (g60.p(obj, this.b[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public final int b() {
        int i = this.c;
        if (i == 0) {
            return -1;
        }
        int iD = yi0.d(i, 0, this.a);
        if (iD < 0 || this.b[iD << 1] == null) {
            return iD;
        }
        int i2 = iD + 1;
        while (i2 < i && this.a[i2] == 0) {
            if (this.b[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iD - 1; i3 >= 0 && this.a[i3] == 0; i3--) {
            if (this.b[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (!(obj instanceof d41)) {
                if (!(obj instanceof Map) || this.c != ((Map) obj).size()) {
                    return false;
                }
                int i = this.c;
                for (int i2 = 0; i2 < i; i2++) {
                    Object[] objArr = this.b;
                    int i3 = i2 << 1;
                    Object obj2 = objArr[i3];
                    Object obj3 = objArr[i3 + 1];
                    Object obj4 = ((Map) obj).get(obj2);
                    if (obj3 == null) {
                        if (obj4 != null || !((Map) obj).containsKey(obj2)) {
                            return false;
                        }
                    } else if (!obj3.equals(obj4)) {
                        return false;
                    }
                }
                return true;
            }
            d41 d41Var = (d41) obj;
            int i4 = this.c;
            if (i4 != d41Var.c) {
                return false;
            }
            for (int i5 = 0; i5 < i4; i5++) {
                Object[] objArr2 = this.b;
                int i6 = i5 << 1;
                Object obj5 = objArr2[i6];
                Object obj6 = objArr2[i6 + 1];
                int iB = obj5 == null ? d41Var.b() : d41Var.a(obj5.hashCode(), obj5);
                Object obj7 = iB >= 0 ? d41Var.b[(iB << 1) + 1] : null;
                if (obj6 == null) {
                    if (obj7 == null) {
                        if ((obj5 == null ? d41Var.b() : d41Var.a(obj5.hashCode(), obj5)) >= 0) {
                        }
                    }
                    return false;
                }
                if (!obj6.equals(obj7)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.a;
        Object[] objArr = this.b;
        int i = this.c;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public final String toString() {
        int i = this.c;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        int i2 = this.c;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            int i4 = i3 << 1;
            Object obj = this.b[i4];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object obj2 = this.b[i4 + 1];
            if (obj2 != this) {
                sb.append(obj2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
