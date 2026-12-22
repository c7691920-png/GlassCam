package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class o40 {
    public static final /* synthetic */ int g = 0;
    public final boolean a;
    public final int b;
    public final boolean c;
    public final int d;
    public final int e;
    public final xd0 f;

    static {
        new o40();
    }

    public o40() {
        xd0 xd0Var = xd0.f;
        this.a = false;
        this.b = 0;
        this.c = true;
        this.d = 1;
        this.e = 1;
        this.f = xd0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o40)) {
            return false;
        }
        o40 o40Var = (o40) obj;
        return this.a == o40Var.a && yi0.m(this.b, o40Var.b) && this.c == o40Var.c && od1.D(this.d, o40Var.d) && n40.a(this.e, o40Var.e) && g60.p(null, null) && g60.p(this.f, o40Var.f);
    }

    public final int hashCode() {
        return this.f.d.hashCode() + r71.a(this.e, r71.a(this.d, r71.b(r71.a(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c), 31), 961);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("ImeOptions(singleLine=");
        sb.append(this.a);
        sb.append(", capitalization=");
        int i = this.b;
        String str3 = "None";
        if (yi0.m(i, -1)) {
            str = "Unspecified";
        } else if (yi0.m(i, 0)) {
            str = "None";
        } else if (yi0.m(i, 1)) {
            str = "Characters";
        } else if (yi0.m(i, 2)) {
            str = "Words";
        } else {
            str = yi0.m(i, 3) ? "Sentences" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", autoCorrect=");
        sb.append(this.c);
        sb.append(", keyboardType=");
        int i2 = this.d;
        if (od1.D(i2, 0)) {
            str2 = "Unspecified";
        } else if (od1.D(i2, 1)) {
            str2 = "Text";
        } else if (od1.D(i2, 2)) {
            str2 = "Ascii";
        } else if (od1.D(i2, 3)) {
            str2 = "Number";
        } else if (od1.D(i2, 4)) {
            str2 = "Phone";
        } else if (od1.D(i2, 5)) {
            str2 = "Uri";
        } else if (od1.D(i2, 6)) {
            str2 = "Email";
        } else if (od1.D(i2, 7)) {
            str2 = "Password";
        } else if (od1.D(i2, 8)) {
            str2 = "NumberPassword";
        } else {
            str2 = od1.D(i2, 9) ? "Decimal" : "Invalid";
        }
        sb.append((Object) str2);
        sb.append(", imeAction=");
        int i3 = this.e;
        if (n40.a(i3, -1)) {
            str3 = "Unspecified";
        } else if (!n40.a(i3, 0)) {
            if (n40.a(i3, 1)) {
                str3 = "Default";
            } else if (n40.a(i3, 2)) {
                str3 = "Go";
            } else if (n40.a(i3, 3)) {
                str3 = "Search";
            } else if (n40.a(i3, 4)) {
                str3 = "Send";
            } else if (n40.a(i3, 5)) {
                str3 = "Previous";
            } else if (n40.a(i3, 6)) {
                str3 = "Next";
            } else {
                str3 = n40.a(i3, 7) ? "Done" : "Invalid";
            }
        }
        sb.append((Object) str3);
        sb.append(", platformImeOptions=null, hintLocales=");
        sb.append(this.f);
        sb.append(')');
        return sb.toString();
    }
}
