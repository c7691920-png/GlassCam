package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class pk {
    public static final ml0 a;

    static {
        lx0 lx0Var = dh.c;
        int i = lx0Var.c;
        mk mkVar = new mk(lx0Var, lx0Var, 1);
        jo0 jo0Var = dh.t;
        int i2 = jo0Var.c << 6;
        int i3 = lx0Var.c;
        int i4 = i2 | i3;
        ok okVar = new ok(lx0Var, jo0Var, 0);
        int i5 = (i3 << 6) | jo0Var.c;
        ok okVar2 = new ok(jo0Var, lx0Var, 0);
        ml0 ml0Var = r50.a;
        ml0 ml0Var2 = new ml0();
        ml0Var2.h(i | (i << 6), mkVar);
        ml0Var2.h(i4, okVar);
        ml0Var2.h(i5, okVar2);
        a = ml0Var2;
    }
}
