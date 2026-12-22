package defpackage;

import android.view.View;
import androidx.lifecycle.Lifecycle$Event;
import java.util.ArrayList;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes.dex */
public final class gi1 implements pb0 {
    public final /* synthetic */ gl d;
    public final /* synthetic */ u5 e;
    public final /* synthetic */ ov0 f;
    public final /* synthetic */ aw0 g;
    public final /* synthetic */ View h;

    public gi1(gl glVar, u5 u5Var, ov0 ov0Var, aw0 aw0Var, View view) {
        this.d = glVar;
        this.e = u5Var;
        this.f = ov0Var;
        this.g = aw0Var;
        this.h = view;
    }

    @Override // defpackage.pb0
    public final void a(rb0 rb0Var, Lifecycle$Event lifecycle$Event) {
        boolean z;
        int i = di1.a[lifecycle$Event.ordinal()];
        nd ndVarT = null;
        if (i == 1) {
            yi0.y(this.d, null, CoroutineStart.g, new fi1(this.g, this.f, rb0Var, this, this.h, null), 1);
            return;
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    return;
                }
                this.f.s();
                return;
            } else {
                ov0 ov0Var = this.f;
                synchronized (ov0Var.b) {
                    ov0Var.q = true;
                }
                return;
            }
        }
        u5 u5Var = this.e;
        if (u5Var != null) {
            t70 t70Var = (t70) u5Var.f;
            synchronized (t70Var.b) {
                try {
                    synchronized (t70Var.b) {
                        z = t70Var.a;
                    }
                    if (!z) {
                        ArrayList arrayList = (ArrayList) t70Var.c;
                        t70Var.c = (ArrayList) t70Var.d;
                        t70Var.d = arrayList;
                        t70Var.a = true;
                        int size = arrayList.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ((hl) arrayList.get(i2)).o(ie1.a);
                        }
                        arrayList.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ov0 ov0Var2 = this.f;
        synchronized (ov0Var2.b) {
            if (ov0Var2.q) {
                ov0Var2.q = false;
                ndVarT = ov0Var2.t();
            }
        }
        if (ndVarT != null) {
            ((pd) ndVarT).o(ie1.a);
        }
    }
}
