package defpackage;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class nz0 implements qz0 {
    public final rz0 a;
    public boolean b;
    public Bundle c;
    public final k91 d;

    public nz0(rz0 rz0Var, ComponentActivity componentActivity) {
        g60.v(rz0Var, "savedStateRegistry");
        this.a = rz0Var;
        this.d = vi1.H(new oi(componentActivity, 4));
    }

    @Override // defpackage.qz0
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        Iterator it = ((oz0) this.d.getValue()).b.entrySet().iterator();
        if (!it.hasNext()) {
            this.b = false;
            return bundle;
        }
        Map.Entry entry = (Map.Entry) it.next();
        ((lz0) entry.getValue()).getClass();
        throw null;
    }
}
