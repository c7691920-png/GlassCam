package defpackage;

import android.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class m3 {
    public static final void a(e1 e1Var, b21 b21Var) {
        if (g60.k(b21Var)) {
            Object obj = b21Var.d.d.get(w11.g);
            if (obj == null) {
                obj = null;
            }
            k0 k0Var = (k0) obj;
            if (k0Var != null) {
                e1Var.a(new y0(null, R.id.accessibilityActionSetProgress, k0Var.a, null));
            }
        }
    }
}
