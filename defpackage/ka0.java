package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ka0 {
    public final pl0 a;

    public ka0(ex exVar) {
        pl0 pl0Var = new pl0();
        pl0Var.e = new lm0(new d60[16]);
        this.a = pl0Var;
        exVar.g(this);
    }

    public static void c(ka0 ka0Var, ri riVar) {
        ka0Var.getClass();
        ia0 ia0Var = new ia0(null, new w20(1, null), new ri(-1010194746, new f5(1, riVar), true));
        pl0 pl0Var = ka0Var.a;
        pl0Var.getClass();
        d60 d60Var = new d60(pl0Var.d, 1, ia0Var);
        pl0Var.d++;
        ((lm0) pl0Var.e).b(d60Var);
    }

    public final Object a(int i) {
        d60 d60VarB = b().b(i);
        return d60VarB.c.a.g(Integer.valueOf(i - d60VarB.a));
    }

    public final pl0 b() {
        return this.a;
    }
}
