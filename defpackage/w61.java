package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class w61 implements Iterable, e70 {
    public final f51 d;
    public final int e;
    public final k2 f;

    public w61(f51 f51Var, int i, o30 o30Var, k2 k2Var) {
        this.d = f51Var;
        this.e = i;
        this.f = k2Var;
        o30Var.getClass();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new n30(this.d, this.e, null, this.f);
    }
}
