package defpackage;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle$Event;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class tj implements pb0 {
    public final /* synthetic */ int d;
    public final Object e;

    public /* synthetic */ tj(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.pb0
    public final void a(rb0 rb0Var, Lifecycle$Event lifecycle$Event) {
        switch (this.d) {
            case 0:
                new HashMap();
                q20[] q20VarArr = (q20[]) this.e;
                if (q20VarArr.length > 0) {
                    q20 q20Var = q20VarArr[0];
                    throw null;
                }
                if (q20VarArr.length <= 0) {
                    return;
                }
                q20 q20Var2 = q20VarArr[0];
                throw null;
            default:
                if (lifecycle$Event != Lifecycle$Event.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + lifecycle$Event).toString());
                }
                rb0Var.a().f(this);
                nz0 nz0Var = (nz0) this.e;
                if (nz0Var.b) {
                    return;
                }
                Bundle bundleA = nz0Var.a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
                Bundle bundle = new Bundle();
                Bundle bundle2 = nz0Var.c;
                if (bundle2 != null) {
                    bundle.putAll(bundle2);
                }
                if (bundleA != null) {
                    bundle.putAll(bundleA);
                }
                nz0Var.c = bundle;
                nz0Var.b = true;
                return;
        }
    }
}
