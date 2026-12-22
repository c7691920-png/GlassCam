package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class fe0 implements dj0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ ex d;
    public final /* synthetic */ he0 e;

    public fe0(int i, int i2, Map map, ex exVar, he0 he0Var) {
        this.a = i;
        this.b = i2;
        this.c = map;
        this.d = exVar;
        this.e = he0Var;
    }

    @Override // defpackage.dj0
    public final Map a() {
        return this.c;
    }

    @Override // defpackage.dj0
    public final void b() {
        this.d.g(this.e.l);
    }

    @Override // defpackage.dj0
    public final ex c() {
        return null;
    }

    @Override // defpackage.dj0
    public final int f() {
        return this.a;
    }

    @Override // defpackage.dj0
    public final int g() {
        return this.b;
    }
}
