package defpackage;

import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public abstract class p31 extends ta {
    public Shader a;
    public long b = 9205357640488583168L;

    @Override // defpackage.ta
    public final void a(float f, long j, a5 a5Var) {
        Shader shaderB = this.a;
        if (shaderB == null || !g41.a(this.b, j)) {
            if (g41.e(j)) {
                shaderB = null;
                this.a = null;
                this.b = 9205357640488583168L;
            } else {
                shaderB = b(j);
                this.a = shaderB;
                this.b = j;
            }
        }
        long jD = wi0.d(a5Var.a.getColor());
        long j2 = sg.b;
        if (!sg.c(jD, j2)) {
            a5Var.e(j2);
        }
        if (!g60.p(a5Var.c, shaderB)) {
            a5Var.g(shaderB);
        }
        if (a5Var.a.getAlpha() / 255.0f == f) {
            return;
        }
        a5Var.c(f);
    }

    public abstract Shader b(long j);
}
