package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends od1 {
    @Override // defpackage.od1
    public final void O(f0 f0Var, f0 f0Var2) {
        f0Var.b = f0Var2;
    }

    @Override // defpackage.od1
    public final void P(f0 f0Var, Thread thread) {
        f0Var.a = thread;
    }

    @Override // defpackage.od1
    public final boolean x(g0 g0Var, c0 c0Var) {
        c0 c0Var2 = c0.b;
        synchronized (g0Var) {
            try {
                if (g0Var.b != c0Var) {
                    return false;
                }
                g0Var.b = c0Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.od1
    public final boolean y(g0 g0Var, Object obj, Object obj2) {
        synchronized (g0Var) {
            try {
                if (g0Var.a != obj) {
                    return false;
                }
                g0Var.a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.od1
    public final boolean z(g0 g0Var, f0 f0Var, f0 f0Var2) {
        synchronized (g0Var) {
            try {
                if (g0Var.c != f0Var) {
                    return false;
                }
                g0Var.c = f0Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
