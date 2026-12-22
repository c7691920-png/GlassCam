package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class mr0 {
    public static final long a;
    public static final /* synthetic */ int b = 0;

    static {
        yb1[] yb1VarArr = xb1.b;
        a = xb1.c;
    }

    public static final lr0 a(lr0 lr0Var, int i, int i2, long j, eb1 eb1Var, bt0 bt0Var, xb0 xb0Var, int i3, int i4, nb1 nb1Var) {
        long j2;
        int i5 = i;
        int i6 = i2;
        eb1 eb1Var2 = eb1Var;
        bt0 bt0Var2 = bt0Var;
        xb0 xb0Var2 = xb0Var;
        int i7 = i3;
        int i8 = i4;
        nb1 nb1Var2 = nb1Var;
        if (sa1.a(i, Integer.MIN_VALUE) || sa1.a(i, lr0Var.a)) {
            if (en0.q(j)) {
                j2 = j;
            } else {
                j2 = j;
                if (xb1.a(j2, lr0Var.c)) {
                }
            }
            if ((eb1Var2 == null || eb1Var2.equals(lr0Var.d)) && ((ab1.a(i6, Integer.MIN_VALUE) || ab1.a(i6, lr0Var.b)) && ((bt0Var2 == null || bt0Var2.equals(lr0Var.e)) && ((xb0Var2 == null || xb0Var2.equals(lr0Var.f)) && ((i7 == 0 || i7 == lr0Var.g) && ((wi0.C(i8, Integer.MIN_VALUE) || wi0.C(i8, lr0Var.h)) && (nb1Var2 == null || nb1Var2.equals(lr0Var.i)))))))) {
                return lr0Var;
            }
        } else {
            j2 = j;
        }
        long j3 = en0.q(j) ? lr0Var.c : j2;
        if (eb1Var2 == null) {
            eb1Var2 = lr0Var.d;
        }
        if (sa1.a(i, Integer.MIN_VALUE)) {
            i5 = lr0Var.a;
        }
        if (ab1.a(i6, Integer.MIN_VALUE)) {
            i6 = lr0Var.b;
        }
        bt0 bt0Var3 = lr0Var.e;
        if (bt0Var3 != null && bt0Var2 == null) {
            bt0Var2 = bt0Var3;
        }
        if (xb0Var2 == null) {
            xb0Var2 = lr0Var.f;
        }
        if (i7 == 0) {
            i7 = lr0Var.g;
        }
        if (wi0.C(i8, Integer.MIN_VALUE)) {
            i8 = lr0Var.h;
        }
        if (nb1Var2 == null) {
            nb1Var2 = lr0Var.i;
        }
        return new lr0(i5, i6, j3, eb1Var2, bt0Var2, xb0Var2, i7, i8, nb1Var2);
    }
}
