package defpackage;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public final class q70 extends ok0 implements p70 {
    public e3 q;

    @Override // defpackage.p70
    public final boolean m(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.p70
    public final boolean q(KeyEvent keyEvent) {
        e3 e3Var = this.q;
        if (e3Var != null) {
            return ((Boolean) e3Var.g(new n70(keyEvent))).booleanValue();
        }
        return false;
    }
}
