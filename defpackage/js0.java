package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class js0 extends m {
    public final as0 d;

    public js0(as0 as0Var) {
        this.d = as0Var;
    }

    @Override // defpackage.m
    public final int a() {
        as0 as0Var = this.d;
        as0Var.getClass();
        return as0Var.e;
    }

    @Override // defpackage.m, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.d.containsValue(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        as0 as0Var = this.d;
        kd1[] kd1VarArr = new kd1[8];
        for (int i = 0; i < 8; i++) {
            kd1VarArr[i] = new ld1(2);
        }
        return new is0(as0Var.d, kd1VarArr);
    }
}
