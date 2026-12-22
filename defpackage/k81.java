package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class k81 extends j81 {
    public static final int q(CharSequence charSequence) {
        g60.v(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int r(String str, String str2, int i, boolean z) {
        g60.v(str2, "string");
        if (!z) {
            return str.indexOf(str2, i);
        }
        int length = str.length();
        if (i < 0) {
            i = 0;
        }
        int length2 = str.length();
        if (length > length2) {
            length = length2;
        }
        int i2 = new v50(i, length, 1).e;
        if (i <= i2) {
            while (true) {
                int length3 = str2.length();
                if (!z ? str2.regionMatches(0, str, i, length3) : str2.regionMatches(z, 0, str, i, length3)) {
                    return i;
                }
                if (i != i2) {
                    i++;
                }
            }
        }
        return -1;
    }

    public static int s(CharSequence charSequence, char c, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        g60.v(charSequence, "<this>");
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(c, i);
        }
        char[] cArr = {c};
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(cArr[0], i);
        }
        if (i < 0) {
            i = 0;
        }
        int iQ = q(charSequence);
        if (i <= iQ) {
            while (!wi0.B(cArr[0], charSequence.charAt(i), z)) {
                if (i != iQ) {
                    i++;
                }
            }
            return i;
        }
        return -1;
    }

    public static boolean t(String str) {
        g60.v(str, "<this>");
        for (int i = 0; i < str.length(); i++) {
            if (!wi0.N(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static String u(String str) {
        g60.v(str, "<this>");
        String strReplace = str.replace('_', ' ');
        g60.u(strReplace, "replace(...)");
        return strReplace;
    }

    public static String v(String str, String str2) {
        g60.v(str2, "delimiter");
        int iR = r(str, str2, 0, false);
        if (iR == -1) {
            return str;
        }
        String strSubstring = str.substring(str2.length() + iR, str.length());
        g60.u(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String w(String str) {
        int iLastIndexOf = str.lastIndexOf(46, q(str));
        if (iLastIndexOf == -1) {
            return str;
        }
        String strSubstring = str.substring(iLastIndexOf + 1, str.length());
        g60.u(strSubstring, "substring(...)");
        return strSubstring;
    }
}
