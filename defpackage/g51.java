package defpackage;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class g51 implements Iterable, e70 {
    public final f51 d;
    public final int e;
    public final int f;

    public g51(f51 f51Var, int i, int i2) {
        this.d = f51Var;
        this.e = i;
        this.f = i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i;
        ArrayList arrayList;
        int iG;
        f51 f51Var = this.d;
        if (f51Var.j != this.f) {
            throw new ConcurrentModificationException();
        }
        HashMap map = f51Var.l;
        j2 j2Var = null;
        int i2 = this.e;
        if (map != null) {
            if (f51Var.i) {
                hm.v("use active SlotWriter to crate an anchor for location instead");
                throw null;
            }
            if (i2 >= 0 && i2 < (i = f51Var.e) && (iG = wk0.G((arrayList = f51Var.k), i2, i)) >= 0) {
                j2Var = (j2) arrayList.get(iG);
            }
            if (j2Var != null) {
            }
        }
        return new n30(f51Var, i2 + 1, f51Var.d[(i2 * 5) + 3] + i2);
    }
}
