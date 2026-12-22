package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class f51 implements Iterable, e70 {
    public int e;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public HashMap l;
    public ml0 m;
    public int[] d = new int[0];
    public Object[] f = new Object[0];
    public ArrayList k = new ArrayList();

    public final int a(j2 j2Var) {
        if (this.i) {
            hm.v("Use active SlotWriter to determine anchor location instead");
            throw null;
        }
        if (j2Var.a()) {
            return j2Var.a;
        }
        k2.z("Anchor refers to a group that was removed");
        throw null;
    }

    public final void b() {
        this.l = new HashMap();
    }

    public final e51 c() {
        if (this.i) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.h++;
        return new e51(this);
    }

    public final h51 d() {
        if (this.i) {
            hm.v("Cannot start a writer when another writer is pending");
            throw null;
        }
        if (this.h > 0) {
            hm.v("Cannot start a writer when a reader is pending");
            throw null;
        }
        this.i = true;
        this.j++;
        return new h51(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new n30(this, 0, this.e);
    }
}
