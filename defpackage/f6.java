package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.ui.viewinterop.ViewFactoryHolder;

/* JADX INFO: loaded from: classes.dex */
public final class f6 extends s70 implements cx {
    public final /* synthetic */ Context e;
    public final /* synthetic */ ex f;
    public final /* synthetic */ qj g;
    public final /* synthetic */ iz0 h;
    public final /* synthetic */ int i;
    public final /* synthetic */ View j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(Context context, ex exVar, qj qjVar, iz0 iz0Var, int i, View view) {
        super(0);
        this.e = context;
        this.f = exVar;
        this.g = qjVar;
        this.h = iz0Var;
        this.i = i;
        this.j = view;
    }

    @Override // defpackage.cx
    public final Object a() {
        KeyEvent.Callback callback = this.j;
        g60.t(callback, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
        vq0 vq0Var = (vq0) callback;
        return new ViewFactoryHolder(this.e, this.f, this.g, this.h, this.i, vq0Var).getLayoutNode();
    }
}
