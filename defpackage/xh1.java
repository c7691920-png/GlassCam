package defpackage;

import android.os.Build;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class xh1 {
    public static final WeakHashMap u = new WeakHashMap();
    public final g6 a = it0.c("captionBar", 4);
    public final g6 b;
    public final g6 c;
    public final g6 d;
    public final g6 e;
    public final g6 f;
    public final g6 g;
    public final g6 h;
    public final g6 i;
    public final ve1 j;
    public final ve1 k;
    public final ve1 l;
    public final ve1 m;
    public final ve1 n;
    public final ve1 o;
    public final ve1 p;
    public final ve1 q;
    public final boolean r;
    public int s;
    public final l50 t;

    public xh1(View view) {
        g6 g6VarC = it0.c("displayCutout", 128);
        this.b = g6VarC;
        g6 g6VarC2 = it0.c("ime", 8);
        this.c = g6VarC2;
        g6 g6VarC3 = it0.c("mandatorySystemGestures", 32);
        this.d = g6VarC3;
        this.e = it0.c("navigationBars", 2);
        this.f = it0.c("statusBars", 1);
        g6 g6VarC4 = it0.c("systemBars", 7);
        this.g = g6VarC4;
        g6 g6VarC5 = it0.c("systemGestures", 16);
        this.h = g6VarC5;
        g6 g6VarC6 = it0.c("tappableElement", 64);
        this.i = g6VarC6;
        ve1 ve1Var = new ve1(k2.C(k50.e), "waterfall");
        this.j = ve1Var;
        new he1(new he1(g6VarC4, g6VarC2), g6VarC);
        new he1(new he1(new he1(g6VarC6, g6VarC3), g6VarC5), ve1Var);
        this.k = it0.i("captionBarIgnoringVisibility", 4);
        this.l = it0.i("navigationBarsIgnoringVisibility", 2);
        this.m = it0.i("statusBarsIgnoringVisibility", 1);
        this.n = it0.i("systemBarsIgnoringVisibility", 7);
        this.o = it0.i("tappableElementIgnoringVisibility", 64);
        this.p = it0.i("imeAnimationTarget", 8);
        this.q = it0.i("imeAnimationSource", 8);
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(2131034155) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.r = bool != null ? bool.booleanValue() : true;
        this.t = new l50(this);
    }

    public static void a(xh1 xh1Var, wh1 wh1Var) {
        boolean z = false;
        xh1Var.a.f(wh1Var, 0);
        xh1Var.c.f(wh1Var, 0);
        xh1Var.b.f(wh1Var, 0);
        xh1Var.e.f(wh1Var, 0);
        xh1Var.f.f(wh1Var, 0);
        xh1Var.g.f(wh1Var, 0);
        xh1Var.h.f(wh1Var, 0);
        xh1Var.i.f(wh1Var, 0);
        xh1Var.d.f(wh1Var, 0);
        xh1Var.k.f(k2.C(wh1Var.a.g(4)));
        xh1Var.l.f(k2.C(wh1Var.a.g(2)));
        xh1Var.m.f(k2.C(wh1Var.a.g(1)));
        xh1Var.n.f(k2.C(wh1Var.a.g(7)));
        xh1Var.o.f(k2.C(wh1Var.a.g(64)));
        po poVarE = wh1Var.a.e();
        if (poVarE != null) {
            xh1Var.j.f(k2.C(Build.VERSION.SDK_INT >= 30 ? k50.c(oo.b(poVarE.a)) : k50.e));
        }
        synchronized (x51.b) {
            em0 em0Var = ((y20) x51.i.get()).h;
            if (em0Var != null && em0Var.h()) {
                z = true;
            }
        }
        if (z) {
            x51.a();
        }
    }
}
