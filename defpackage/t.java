package defpackage;

import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class t extends u implements RandomAccess {
    public final u d;
    public final int e;
    public final int f;

    public t(u uVar, int i, int i2) {
        g60.v(uVar, "list");
        this.d = uVar;
        this.e = i;
        yi0.f(i, i2, uVar.a());
        this.f = i2 - i;
    }

    @Override // defpackage.m
    public final int a() {
        return this.f;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.f;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(z1.n("index: ", i, ", size: ", i2));
        }
        return this.d.get(this.e + i);
    }
}
