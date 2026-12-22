package defpackage;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class q30 implements Runnable {
    public final /* synthetic */ int d;
    public Object e;
    public final Object f;

    public q30(pd pdVar, r30 r30Var) {
        this.d = 0;
        this.e = pdVar;
        this.f = r30Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                ((pd) this.e).D((r30) this.f);
                break;
            case 1:
                int i = 0;
                while (true) {
                    try {
                        ((Runnable) this.e).run();
                    } catch (Throwable th) {
                        vi1.A(or.d, th);
                    }
                    vb0 vb0Var = (vb0) this.f;
                    Runnable runnableM = vb0Var.m();
                    if (runnableM == null) {
                        break;
                    } else {
                        this.e = runnableM;
                        i++;
                        if (i >= 16) {
                            rl rlVar = vb0Var.g;
                            if (rlVar.i(vb0Var)) {
                                rlVar.f(vb0Var, this);
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            case 2:
                ((pd) this.e).D((ms) this.f);
                break;
            default:
                eh1.g((View) this.e);
                ((ValueAnimator) this.f).start();
                break;
        }
    }

    public /* synthetic */ q30(rl rlVar, Runnable runnable, int i) {
        this.d = i;
        this.f = rlVar;
        this.e = runnable;
    }

    public q30(View view, ih1 ih1Var, q7 q7Var, ValueAnimator valueAnimator) {
        this.d = 3;
        this.e = view;
        this.f = valueAnimator;
    }
}
