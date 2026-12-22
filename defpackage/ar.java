package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ar implements Runnable {
    public final ArrayList d;
    public final int e;

    public ar(List list, int i, Throwable th) {
        hl0.b(list, "initCallbacks cannot be null");
        this.d = new ArrayList(list);
        this.e = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        if (this.e != 1) {
            while (i < size) {
                ((xm) arrayList.get(i)).b.e = yi0.d;
                i++;
            }
            return;
        }
        while (i < size) {
            xm xmVar = (xm) arrayList.get(i);
            xmVar.a.setValue(Boolean.TRUE);
            xmVar.b.e = new p40(true);
            i++;
        }
    }
}
