package defpackage;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle$Event;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ji implements pb0 {
    public final /* synthetic */ po0 d;
    public final /* synthetic */ ComponentActivity e;

    public /* synthetic */ ji(po0 po0Var, ComponentActivity componentActivity) {
        this.d = po0Var;
        this.e = componentActivity;
    }

    @Override // defpackage.pb0
    public final void a(rb0 rb0Var, Lifecycle$Event lifecycle$Event) {
        int i = ComponentActivity.u;
        if (lifecycle$Event == Lifecycle$Event.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = ki.a(this.e);
            po0 po0Var = this.d;
            OnBackInvokedCallback onBackInvokedCallback = po0Var.c;
            if (onBackInvokedCallback == null || !po0Var.d) {
                return;
            }
            ki.c(onBackInvokedDispatcherA, onBackInvokedCallback);
            po0Var.d = false;
        }
    }
}
