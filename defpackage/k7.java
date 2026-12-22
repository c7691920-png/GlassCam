package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k7 implements CharSequence {
    public final String a;
    public final List b;
    public final List c;
    public final List d;

    static {
        q7 q7Var = zz0.a;
    }

    public k7(String str, List list, List list2, List list3) {
        List listAsList;
        this.a = str;
        this.b = list;
        this.c = list2;
        this.d = list3;
        if (list2 != null) {
            p3 p3Var = new p3(5);
            int i = 0;
            if (list2.size() <= 1) {
                listAsList = lg.q0(list2);
            } else {
                Object[] array = list2.toArray(new Object[0]);
                g60.v(array, "<this>");
                if (array.length > 1) {
                    Arrays.sort(array, p3Var);
                }
                listAsList = Arrays.asList(array);
                g60.u(listAsList, "asList(...)");
            }
            int size = listAsList.size();
            int i2 = -1;
            while (i < size) {
                j7 j7Var = (j7) listAsList.get(i);
                if (j7Var.b < i2) {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap");
                }
                int length = this.a.length();
                int i3 = j7Var.c;
                if (i3 > length) {
                    throw new IllegalArgumentException(("ParagraphStyle range [" + j7Var.b + ", " + i3 + ") is out of boundary").toString());
                }
                i++;
                i2 = i3;
            }
        }
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.a.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k7)) {
            return false;
        }
        k7 k7Var = (k7) obj;
        return g60.p(this.a, k7Var.a) && g60.p(this.b, k7Var.b) && g60.p(this.c, k7Var.c) && g60.p(this.d, k7Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.c;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.d;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.a.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        if (i > i2) {
            throw new IllegalArgumentException(("start (" + i + ") should be less or equal to end (" + i2 + ')').toString());
        }
        String str = this.a;
        if (i == 0 && i2 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i, i2);
        g60.u(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return new k7(strSubstring, l7.a(this.b, i, i2), l7.a(this.c, i, i2), l7.a(this.d, i, i2));
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.a;
    }
}
