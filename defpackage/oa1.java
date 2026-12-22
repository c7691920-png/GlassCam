package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class oa1 implements x6 {
    public final ye1 a;
    public final q7 b;
    public final Object c;
    public final Object d;
    public final h7 e;
    public final h7 f;
    public final h7 g;
    public long h;
    public h7 i;

    public oa1(b7 b7Var, q7 q7Var, Object obj, Object obj2, h7 h7Var) {
        this.a = b7Var.a(q7Var);
        this.b = q7Var;
        this.c = obj2;
        this.d = obj;
        this.e = (h7) ((ex) q7Var.e).g(obj);
        ex exVar = (ex) q7Var.e;
        this.f = (h7) exVar.g(obj2);
        this.g = h7Var != null ? wi0.w(h7Var) : ((h7) exVar.g(obj)).c();
        this.h = -1L;
    }

    @Override // defpackage.x6
    public final boolean a() {
        return this.a.a();
    }

    @Override // defpackage.x6
    public final Object b(long j) {
        if (f(j)) {
            return this.c;
        }
        h7 h7VarI = this.a.i(j, this.e, this.f, this.g);
        int iB = h7VarI.b();
        for (int i = 0; i < iB; i++) {
            if (Float.isNaN(h7VarI.a(i))) {
                throw new IllegalStateException("AnimationVector cannot contain a NaN. " + h7VarI + ". Animation: " + this + ", playTimeNanos: " + j);
            }
        }
        return ((ex) this.b.f).g(h7VarI);
    }

    @Override // defpackage.x6
    public final long c() {
        if (this.h < 0) {
            this.h = this.a.b(this.e, this.f, this.g);
        }
        return this.h;
    }

    @Override // defpackage.x6
    public final q7 d() {
        return this.b;
    }

    @Override // defpackage.x6
    public final Object e() {
        return this.c;
    }

    @Override // defpackage.x6
    public final h7 g(long j) {
        if (!f(j)) {
            return this.a.g(j, this.e, this.f, this.g);
        }
        h7 h7Var = this.i;
        if (h7Var != null) {
            return h7Var;
        }
        h7 h7VarJ = this.a.j(this.e, this.f, this.g);
        this.i = h7VarJ;
        return h7VarJ;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.d + " -> " + this.c + ",initial velocity: " + this.g + ", duration: " + (c() / 1000000) + " ms,animationSpec: " + this.a;
    }
}
