package defpackage;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class s5 extends rl {
    public static final k91 p = vi1.H(t1.m);
    public static final q5 q = new q5();
    public final Choreographer f;
    public final Handler g;
    public boolean l;
    public boolean m;
    public final u5 o;
    public final Object h = new Object();
    public final b8 i = new b8();
    public ArrayList j = new ArrayList();
    public ArrayList k = new ArrayList();
    public final r5 n = new r5(this);

    public s5(Choreographer choreographer, Handler handler) {
        this.f = choreographer;
        this.g = handler;
        this.o = new u5(choreographer, this);
    }

    public static final void m(s5 s5Var) {
        Runnable runnable;
        boolean z;
        do {
            synchronized (s5Var.h) {
                b8 b8Var = s5Var.i;
                runnable = (Runnable) (b8Var.isEmpty() ? null : b8Var.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (s5Var.h) {
                    b8 b8Var2 = s5Var.i;
                    runnable = (Runnable) (b8Var2.isEmpty() ? null : b8Var2.removeFirst());
                }
            }
            synchronized (s5Var.h) {
                if (s5Var.i.isEmpty()) {
                    z = false;
                    s5Var.l = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }

    @Override // defpackage.rl
    public final void f(pl plVar, Runnable runnable) {
        synchronized (this.h) {
            this.i.addLast(runnable);
            if (!this.l) {
                this.l = true;
                this.g.post(this.n);
                if (!this.m) {
                    this.m = true;
                    this.f.postFrameCallback(this.n);
                }
            }
        }
    }
}
