package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class je1 extends rl {
    public static final je1 f = new je1();

    @Override // defpackage.rl
    public final void f(pl plVar, Runnable runnable) {
        fn.g.f.b(runnable, true, false);
    }

    @Override // defpackage.rl
    public final rl j(String str, int i) {
        g60.w(i);
        if (i >= ra1.d) {
            return str != null ? new vm0(this, str) : this;
        }
        return super.j(str, i);
    }

    @Override // defpackage.rl
    public final String toString() {
        return "Dispatchers.IO";
    }
}
