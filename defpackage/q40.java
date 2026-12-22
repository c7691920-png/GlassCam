package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q40 extends u {
    public final z d;
    public final int e;
    public final int f;

    public q40(z zVar, int i, int i2) {
        this.d = zVar;
        this.e = i;
        g60.y(i, i2, zVar.a());
        this.f = i2 - i;
    }

    @Override // defpackage.m
    public final int a() {
        return this.f;
    }

    @Override // java.util.List
    public final Object get(int i) {
        g60.r(i, this.f);
        return this.d.get(this.e + i);
    }

    @Override // defpackage.u, java.util.List
    public final List subList(int i, int i2) {
        g60.y(i, i2, this.f);
        int i3 = this.e;
        return new q40(this.d, i + i3, i3 + i2);
    }
}
