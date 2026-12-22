package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c7 implements m71 {
    public final q7 d;
    public final qr0 e;
    public h7 f;
    public long g;
    public long h;
    public boolean i;

    public /* synthetic */ c7(q7 q7Var, Object obj, h7 h7Var, int i) {
        this(q7Var, obj, (i & 4) != 0 ? null : h7Var, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    @Override // defpackage.m71
    public final Object getValue() {
        return this.e.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.e.getValue() + ", velocity=" + ((ex) this.d.f).g(this.f) + ", isRunning=" + this.i + ", lastFrameTimeNanos=" + this.g + ", finishedTimeNanos=" + this.h + ')';
    }

    public c7(q7 q7Var, Object obj, h7 h7Var, long j, long j2, boolean z) {
        h7 h7VarW;
        this.d = q7Var;
        this.e = wk0.E(obj, d2.M);
        if (h7Var != null) {
            h7VarW = wi0.w(h7Var);
        } else {
            h7VarW = (h7) ((ex) q7Var.e).g(obj);
            h7VarW.d();
        }
        this.f = h7VarW;
        this.g = j;
        this.h = j2;
        this.i = z;
    }
}
