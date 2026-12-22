package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public final class o5 extends TextPaint {
    public a5 a;
    public ya1 b;
    public int c;
    public r31 d;
    public ta e;
    public xn f;
    public g41 g;
    public g60 h;

    public final a5 a() {
        a5 a5Var = this.a;
        if (a5Var != null) {
            return a5Var;
        }
        a5 a5Var2 = new a5(this);
        this.a = a5Var2;
        return a5Var2;
    }

    public final void b(int i) {
        if (hm.E(i, this.c)) {
            return;
        }
        a().d(i);
        this.c = i;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    public final void c(ta taVar, long j, float f) {
        if (taVar == null) {
            this.f = null;
            this.e = null;
            this.g = null;
            setShader(null);
            return;
        }
        if (taVar instanceof v61) {
            d(go0.j(f, ((v61) taVar).a));
            return;
        }
        if (taVar instanceof p31) {
            if (g60.p(this.e, taVar)) {
                g41 g41Var = this.g;
                if (!(g41Var == null ? false : g41.a(g41Var.a, j))) {
                    if (j != 9205357640488583168L) {
                        this.e = taVar;
                        this.g = new g41(j);
                        this.f = wk0.u(new n5(taVar, j, 0));
                    }
                }
            } else {
                if (j != 9205357640488583168L) {
                    this.e = taVar;
                    this.g = new g41(j);
                    this.f = wk0.u(new n5(taVar, j, 0));
                }
            }
            a5 a5VarA = a();
            xn xnVar = this.f;
            a5VarA.g(xnVar != null ? (Shader) xnVar.getValue() : null);
            od1.T(this, f);
        }
    }

    public final void d(long j) {
        if (j != 16) {
            setColor(wi0.d0(j));
            this.f = null;
            this.e = null;
            this.g = null;
            setShader(null);
        }
    }

    public final void e(g60 g60Var) {
        if (g60Var == null || g60.p(this.h, g60Var)) {
            return;
        }
        this.h = g60Var;
        if (g60Var.equals(bu.q)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (g60Var instanceof l81) {
            a().j(1);
            l81 l81Var = (l81) g60Var;
            a().a.setStrokeWidth(l81Var.q);
            a().a.setStrokeMiter(l81Var.r);
            a().i(l81Var.t);
            a().h(l81Var.s);
            a().a.setPathEffect(null);
        }
    }

    public final void f(r31 r31Var) {
        if (r31Var == null || g60.p(this.d, r31Var)) {
            return;
        }
        this.d = r31Var;
        if (r31Var.equals(r31.d)) {
            clearShadowLayer();
            return;
        }
        r31 r31Var2 = this.d;
        float f = r31Var2.c;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, io0.d(r31Var2.b), io0.e(this.d.b), wi0.d0(this.d.a));
    }

    public final void g(ya1 ya1Var) {
        if (ya1Var == null || g60.p(this.b, ya1Var)) {
            return;
        }
        this.b = ya1Var;
        int i = ya1Var.a;
        setUnderlineText((i | 1) == i);
        ya1 ya1Var2 = this.b;
        ya1Var2.getClass();
        int i2 = ya1Var2.a;
        setStrikeThruText((i2 | 2) == i2);
    }
}
