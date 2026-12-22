package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class ci1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ View d;
    public final /* synthetic */ ov0 e;

    public ci1(View view, ov0 ov0Var) {
        this.d = view;
        this.e = ov0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.d.removeOnAttachStateChangeListener(this);
        this.e.s();
    }
}
