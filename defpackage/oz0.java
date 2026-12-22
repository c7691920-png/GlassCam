package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class oz0 {
    public final hg1 a = new hg1();
    public final LinkedHashMap b = new LinkedHashMap();

    public final void a() {
        hg1 hg1Var = this.a;
        if (hg1Var == null || hg1Var.d) {
            return;
        }
        hg1Var.d = true;
        synchronized (hg1Var.a) {
            try {
                Iterator it = hg1Var.b.values().iterator();
                while (it.hasNext()) {
                    hg1.a((AutoCloseable) it.next());
                }
                Iterator it2 = hg1Var.c.iterator();
                while (it2.hasNext()) {
                    hg1.a((AutoCloseable) it2.next());
                }
                hg1Var.c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
