package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* JADX INFO: loaded from: classes.dex */
public final class h4 implements ComponentCallbacks2 {
    public final /* synthetic */ bx0 d;

    public h4(bx0 bx0Var) {
        this.d = bx0Var;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        bx0 bx0Var = this.d;
        synchronized (bx0Var) {
            bx0Var.a.a();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        bx0 bx0Var = this.d;
        synchronized (bx0Var) {
            bx0Var.a.a();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        bx0 bx0Var = this.d;
        synchronized (bx0Var) {
            bx0Var.a.a();
        }
    }
}
