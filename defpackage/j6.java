package defpackage;

import androidx.compose.animation.core.MutatePriority;

/* JADX INFO: loaded from: classes.dex */
public final class j6 {
    public final q7 a;
    public final Object b;
    public final c7 c;
    public final qr0 d;
    public final qr0 e;
    public final rm0 f;
    public final h7 g;
    public final h7 h;
    public final h7 i;
    public final h7 j;

    public j6(Object obj, q7 q7Var, Object obj2) {
        this.a = q7Var;
        this.b = obj2;
        c7 c7Var = new c7(q7Var, obj, null, 60);
        this.c = c7Var;
        Boolean bool = Boolean.FALSE;
        d2 d2Var = d2.M;
        this.d = wk0.E(bool, d2Var);
        this.e = wk0.E(obj, d2Var);
        this.f = new rm0();
        new c71(1.0f, 1500.0f, obj2);
        h7 h7Var = c7Var.f;
        boolean z = h7Var instanceof d7;
        h7 h7Var2 = z ? f60.e : h7Var instanceof e7 ? f60.f : h7Var instanceof f7 ? f60.g : f60.h;
        this.g = h7Var2;
        h7 h7Var3 = z ? f60.a : h7Var instanceof e7 ? f60.b : h7Var instanceof f7 ? f60.c : f60.d;
        this.h = h7Var3;
        this.i = h7Var2;
        this.j = h7Var3;
    }

    public static final void a(j6 j6Var) {
        c7 c7Var = j6Var.c;
        c7Var.f.d();
        c7Var.g = Long.MIN_VALUE;
        j6Var.d.setValue(Boolean.FALSE);
    }

    public static Object b(j6 j6Var, Object obj, b7 b7Var, ex exVar, hl hlVar, int i) {
        Object objG = ((ex) j6Var.a.f).g(j6Var.c.f);
        ex exVar2 = (i & 8) != 0 ? null : exVar;
        Object objC = j6Var.c();
        q7 q7Var = j6Var.a;
        i6 i6Var = new i6(j6Var, objG, new oa1(b7Var, q7Var, objC, obj, (h7) ((ex) q7Var.e).g(objG)), j6Var.c.g, exVar2, null);
        rm0 rm0Var = j6Var.f;
        MutatePriority mutatePriority = MutatePriority.d;
        rm0Var.getClass();
        return wi0.x(new om0(mutatePriority, rm0Var, i6Var, null), hlVar);
    }

    public final Object c() {
        return this.c.e.getValue();
    }
}
