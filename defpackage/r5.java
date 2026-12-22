package defpackage;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class r5 implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ s5 d;

    public r5(s5 s5Var) {
        this.d = s5Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.d.g.removeCallbacks(this);
        s5.m(this.d);
        s5 s5Var = this.d;
        synchronized (s5Var.h) {
            if (s5Var.m) {
                s5Var.m = false;
                ArrayList arrayList = s5Var.j;
                s5Var.j = s5Var.k;
                s5Var.k = arrayList;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) arrayList.get(i)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        s5.m(this.d);
        s5 s5Var = this.d;
        synchronized (s5Var.h) {
            if (s5Var.j.isEmpty()) {
                s5Var.f.removeFrameCallback(this);
                s5Var.m = false;
            }
        }
    }
}
