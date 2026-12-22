package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ks0 extends h0 implements ls0 {
    public static final ks0 g;
    public final Object d;
    public final Object e;
    public final as0 f;

    static {
        d2 d2Var = d2.y;
        g = new ks0(d2Var, d2Var, as0.f);
    }

    public ks0(Object obj, Object obj2, as0 as0Var) {
        this.d = obj;
        this.e = obj2;
        this.f = as0Var;
    }

    @Override // defpackage.m
    public final int a() {
        as0 as0Var = this.f;
        as0Var.getClass();
        return as0Var.e;
    }

    @Override // defpackage.m, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new r20(this.d, this.f);
    }
}
