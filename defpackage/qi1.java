package defpackage;

import androidx.compose.ui.platform.AndroidComposeView;
import androidx.lifecycle.Lifecycle$Event;

/* JADX INFO: loaded from: classes.dex */
public final class qi1 implements uj, pb0 {
    public final AndroidComposeView d;
    public final yj e;
    public boolean f;
    public tb0 g;
    public ri h = aj.a;

    public qi1(AndroidComposeView androidComposeView, yj yjVar) {
        this.d = androidComposeView;
        this.e = yjVar;
    }

    @Override // defpackage.pb0
    public final void a(rb0 rb0Var, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            e();
        } else {
            if (lifecycle$Event != Lifecycle$Event.ON_CREATE || this.f) {
                return;
            }
            f(this.h);
        }
    }

    public final void e() {
        if (!this.f) {
            this.f = true;
            this.d.getView().setTag(2131034200, null);
            tb0 tb0Var = this.g;
            if (tb0Var != null) {
                tb0Var.f(this);
            }
        }
        this.e.l();
    }

    public final void f(ri riVar) {
        this.d.setOnViewTreeOwnersAvailable(new f4(27, this, riVar));
    }
}
