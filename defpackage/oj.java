package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class oj {
    public final sj a;
    public je b;
    public boolean c;
    public int f;
    public int g;
    public int l;
    public final a60 d = new a60();
    public final boolean e = true;
    public final d71 h = new d71();
    public int i = -1;
    public int j = -1;
    public int k = -1;

    public oj(sj sjVar, je jeVar) {
        this.a = sjVar;
        this.b = jeVar;
    }

    public final void a() {
        c();
        d71 d71Var = this.h;
        if (d71Var.d.isEmpty()) {
            this.g++;
        } else {
            ArrayList arrayList = d71Var.d;
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void b() {
        oj ojVar = this;
        int i = ojVar.g;
        int i2 = 0;
        if (i > 0) {
            je jeVar = ojVar.b;
            jeVar.getClass();
            hq0 hq0Var = hq0.c;
            kq0 kq0Var = jeVar.a;
            kq0Var.v(hq0Var);
            wk0.I(kq0Var, 0, i);
            int i3 = kq0Var.g;
            int i4 = hq0Var.a;
            int iO = kq0.o(kq0Var, i4);
            int i5 = hq0Var.b;
            if (i3 != iO || kq0Var.h != kq0.o(kq0Var, i5)) {
                StringBuilder sb = new StringBuilder();
                int i6 = 0;
                while (i6 < i4) {
                    int i7 = i4;
                    if (((1 << i6) & kq0Var.g) != 0) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(hq0Var.b(i6));
                        i2++;
                    }
                    i6++;
                    i4 = i7;
                }
                String string = sb.toString();
                StringBuilder sbQ = z1.q(string, "StringBuilder().apply(builderAction).toString()");
                int i8 = 0;
                int i9 = 0;
                while (i9 < i5) {
                    int i10 = i5;
                    if (((1 << i9) & kq0Var.h) != 0) {
                        if (i2 > 0) {
                            sbQ.append(", ");
                        }
                        sbQ.append(hq0Var.c(i9));
                        i8++;
                    }
                    i9++;
                    i5 = i10;
                }
                String string2 = sbQ.toString();
                g60.u(string2, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb2 = new StringBuilder("Error while pushing ");
                sb2.append(hq0Var);
                sb2.append(". Not all arguments were provided. Missing ");
                z1.w(sb2, i2, " int arguments (", string, ") and ");
                z1.y(sb2, i8, " object arguments (", string2, ").");
                throw null;
            }
            ojVar.g = 0;
        } else {
            ojVar = this;
        }
        d71 d71Var = ojVar.h;
        if (d71Var.d.isEmpty()) {
            return;
        }
        je jeVar2 = ojVar.b;
        ArrayList arrayList = d71Var.d;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i11] = arrayList.get(i11);
        }
        jeVar2.getClass();
        if (size != 0) {
            np0 np0Var = np0.c;
            kq0 kq0Var2 = jeVar2.a;
            kq0Var2.v(np0Var);
            wk0.J(kq0Var2, 0, objArr);
            int i12 = kq0Var2.g;
            int i13 = np0Var.a;
            int iO2 = kq0.o(kq0Var2, i13);
            int i14 = np0Var.b;
            if (i12 != iO2 || kq0Var2.h != kq0.o(kq0Var2, i14)) {
                StringBuilder sb3 = new StringBuilder();
                int i15 = 0;
                for (int i16 = 0; i16 < i13; i16++) {
                    if (((1 << i16) & kq0Var2.g) != 0) {
                        if (i15 > 0) {
                            sb3.append(", ");
                        }
                        sb3.append(np0Var.b(i16));
                        i15++;
                    }
                }
                String string3 = sb3.toString();
                StringBuilder sbQ2 = z1.q(string3, "StringBuilder().apply(builderAction).toString()");
                int i17 = 0;
                int i18 = 0;
                while (i17 < i14) {
                    int i19 = i14;
                    if (((1 << i17) & kq0Var2.h) != 0) {
                        if (i15 > 0) {
                            sbQ2.append(", ");
                        }
                        sbQ2.append(np0Var.c(i17));
                        i18++;
                    }
                    i17++;
                    i14 = i19;
                }
                String string4 = sbQ2.toString();
                g60.u(string4, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb4 = new StringBuilder("Error while pushing ");
                sb4.append(np0Var);
                sb4.append(". Not all arguments were provided. Missing ");
                z1.w(sb4, i15, " int arguments (", string3, ") and ");
                z1.y(sb4, i18, " object arguments (", string4, ").");
                throw null;
            }
        }
        arrayList.clear();
    }

    public final void c() {
        int i = this.l;
        if (i > 0) {
            int i2 = this.i;
            if (i2 >= 0) {
                b();
                je jeVar = this.b;
                jeVar.getClass();
                aq0 aq0Var = aq0.c;
                kq0 kq0Var = jeVar.a;
                kq0Var.v(aq0Var);
                wk0.I(kq0Var, 0, i2);
                wk0.I(kq0Var, 1, i);
                int i3 = kq0Var.g;
                int i4 = aq0Var.a;
                int iO = kq0.o(kq0Var, i4);
                int i5 = aq0Var.b;
                if (i3 != iO || kq0Var.h != kq0.o(kq0Var, i5)) {
                    StringBuilder sb = new StringBuilder();
                    int i6 = 0;
                    int i7 = 0;
                    while (i6 < i4) {
                        int i8 = i4;
                        if (((1 << i6) & kq0Var.g) != 0) {
                            if (i7 > 0) {
                                sb.append(", ");
                            }
                            sb.append(aq0Var.b(i6));
                            i7++;
                        }
                        i6++;
                        i4 = i8;
                    }
                    String string = sb.toString();
                    StringBuilder sbQ = z1.q(string, "StringBuilder().apply(builderAction).toString()");
                    int i9 = 0;
                    int i10 = 0;
                    while (i10 < i5) {
                        int i11 = i5;
                        if (((1 << i10) & kq0Var.h) != 0) {
                            if (i7 > 0) {
                                sbQ.append(", ");
                            }
                            sbQ.append(aq0Var.c(i10));
                            i9++;
                        }
                        i10++;
                        i5 = i11;
                    }
                    String string2 = sbQ.toString();
                    g60.u(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(aq0Var);
                    sb2.append(". Not all arguments were provided. Missing ");
                    z1.w(sb2, i7, " int arguments (", string, ") and ");
                    z1.y(sb2, i9, " object arguments (", string2, ").");
                    throw null;
                }
                this.i = -1;
            } else {
                int i12 = this.k;
                int i13 = this.j;
                b();
                je jeVar2 = this.b;
                jeVar2.getClass();
                xp0 xp0Var = xp0.c;
                kq0 kq0Var2 = jeVar2.a;
                kq0Var2.v(xp0Var);
                wk0.I(kq0Var2, 1, i12);
                wk0.I(kq0Var2, 0, i13);
                wk0.I(kq0Var2, 2, i);
                int i14 = kq0Var2.g;
                int i15 = xp0Var.a;
                int iO2 = kq0.o(kq0Var2, i15);
                int i16 = xp0Var.b;
                if (i14 != iO2 || kq0Var2.h != kq0.o(kq0Var2, i16)) {
                    int i17 = 0;
                    StringBuilder sb3 = new StringBuilder();
                    for (int i18 = 0; i18 < i15; i18++) {
                        if (((1 << i18) & kq0Var2.g) != 0) {
                            if (i17 > 0) {
                                sb3.append(", ");
                            }
                            sb3.append(xp0Var.b(i18));
                            i17++;
                        }
                    }
                    String string3 = sb3.toString();
                    StringBuilder sbQ2 = z1.q(string3, "StringBuilder().apply(builderAction).toString()");
                    int i19 = 0;
                    int i20 = 0;
                    while (i19 < i16) {
                        int i21 = i16;
                        if (((1 << i19) & kq0Var2.h) != 0) {
                            if (i17 > 0) {
                                sbQ2.append(", ");
                            }
                            sbQ2.append(xp0Var.c(i19));
                            i20++;
                        }
                        i19++;
                        i16 = i21;
                    }
                    String string4 = sbQ2.toString();
                    g60.u(string4, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb4 = new StringBuilder("Error while pushing ");
                    sb4.append(xp0Var);
                    sb4.append(". Not all arguments were provided. Missing ");
                    z1.w(sb4, i17, " int arguments (", string3, ") and ");
                    z1.y(sb4, i20, " object arguments (", string4, ").");
                    throw null;
                }
                this.j = -1;
                this.k = -1;
            }
            this.l = 0;
        }
    }

    public final void d(boolean z) {
        sj sjVar = this.a;
        int i = z ? sjVar.F.i : sjVar.F.g;
        int i2 = i - this.f;
        if (!(i2 >= 0)) {
            hm.v("Tried to seek backward");
            throw null;
        }
        if (i2 > 0) {
            je jeVar = this.b;
            jeVar.getClass();
            kp0 kp0Var = kp0.c;
            kq0 kq0Var = jeVar.a;
            kq0Var.v(kp0Var);
            wk0.I(kq0Var, 0, i2);
            int i3 = kq0Var.g;
            int i4 = kp0Var.a;
            int iO = kq0.o(kq0Var, i4);
            int i5 = kp0Var.b;
            if (i3 == iO && kq0Var.h == kq0.o(kq0Var, i5)) {
                this.f = i;
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                if (((1 << i7) & kq0Var.g) != 0) {
                    if (i6 > 0) {
                        sb.append(", ");
                    }
                    sb.append(kp0Var.b(i7));
                    i6++;
                }
            }
            String string = sb.toString();
            StringBuilder sbQ = z1.q(string, "StringBuilder().apply(builderAction).toString()");
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                if (((1 << i9) & kq0Var.h) != 0) {
                    if (i6 > 0) {
                        sbQ.append(", ");
                    }
                    sbQ.append(kp0Var.c(i9));
                    i8++;
                }
            }
            String string2 = sbQ.toString();
            g60.u(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(kp0Var);
            sb2.append(". Not all arguments were provided. Missing ");
            z1.w(sb2, i6, " int arguments (", string, ") and ");
            z1.y(sb2, i8, " object arguments (", string2, ").");
            throw null;
        }
    }

    public final void e(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                hm.v("Invalid remove index " + i);
                throw null;
            }
            if (this.i == i) {
                this.l += i2;
                return;
            }
            c();
            this.i = i;
            this.l = i2;
        }
    }
}
