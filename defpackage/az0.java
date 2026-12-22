package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class az0 extends bz0 implements Iterator {
    public zy0 d;
    public boolean e = true;
    public final /* synthetic */ cz0 f;

    public az0(cz0 cz0Var) {
        this.f = cz0Var;
    }

    @Override // defpackage.bz0
    public final void a(zy0 zy0Var) {
        zy0 zy0Var2 = this.d;
        if (zy0Var == zy0Var2) {
            zy0 zy0Var3 = zy0Var2.g;
            this.d = zy0Var3;
            this.e = zy0Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.e) {
            return this.f.d != null;
        }
        zy0 zy0Var = this.d;
        return (zy0Var == null || zy0Var.f == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.e) {
            this.e = false;
            this.d = this.f.d;
        } else {
            zy0 zy0Var = this.d;
            this.d = zy0Var != null ? zy0Var.f : null;
        }
        return this.d;
    }
}
