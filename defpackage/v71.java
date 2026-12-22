package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class v71 implements u71 {
    public final k8 d = new k8(0);

    public final boolean e(int i) {
        return (i & this.d.get()) != 0;
    }

    public final void f(int i) {
        k8 k8Var;
        int i2;
        do {
            k8Var = this.d;
            i2 = k8Var.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!k8Var.compareAndSet(i2, i2 | i));
    }
}
