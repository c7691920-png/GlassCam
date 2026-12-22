package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class q81 {
    public final q7 a;
    public b90 b;
    public final p81 c = new p81(this, 2);
    public final p81 d = new p81(this, 0);
    public final p81 e = new p81(this, 1);

    public q81(q7 q7Var) {
        this.a = q7Var;
    }

    public final b90 a() {
        b90 b90Var = this.b;
        if (b90Var != null) {
            return b90Var;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }
}
