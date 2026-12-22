package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v80 implements dj0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ w80 d;
    public final /* synthetic */ b90 e;
    public final /* synthetic */ ex f;

    public v80(int i, int i2, Map map, w80 w80Var, b90 b90Var, ex exVar) {
        this.a = i;
        this.b = i2;
        this.c = map;
        this.d = w80Var;
        this.e = b90Var;
        this.f = exVar;
    }

    @Override // defpackage.dj0
    public final Map a() {
        return this.c;
    }

    @Override // defpackage.dj0
    public final void b() {
        d50 d50Var;
        boolean z = this.d.z();
        ex exVar = this.f;
        b90 b90Var = this.e;
        if (!z || (d50Var = ((e50) b90Var.d.B.c).M) == null) {
            exVar.g(((e50) b90Var.d.B.c).l);
        } else {
            exVar.g(d50Var.l);
        }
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
