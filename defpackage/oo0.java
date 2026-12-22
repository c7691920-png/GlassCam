package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: loaded from: classes.dex */
public final class oo0 implements OnBackAnimationCallback {
    public final /* synthetic */ lo0 a;
    public final /* synthetic */ lo0 b;
    public final /* synthetic */ mo0 c;
    public final /* synthetic */ mo0 d;

    public oo0(lo0 lo0Var, lo0 lo0Var2, mo0 mo0Var, mo0 mo0Var2) {
        this.a = lo0Var;
        this.b = lo0Var2;
        this.c = mo0Var;
        this.d = mo0Var2;
    }

    public final void onBackCancelled() {
        this.d.a();
    }

    public final void onBackInvoked() {
        this.c.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        g60.v(backEvent, "backEvent");
        this.b.g(new t8(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        g60.v(backEvent, "backEvent");
        this.a.g(new t8(backEvent));
    }
}
