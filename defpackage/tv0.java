package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class tv0 implements qz0 {
    public final LinkedHashSet a;

    public tv0(rz0 rz0Var) {
        g60.v(rz0Var, "registry");
        this.a = new LinkedHashSet();
        rz0Var.b("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.qz0
    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }
}
