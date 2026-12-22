package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class yy0 extends bz0 implements Iterator {
    public zy0 d;
    public zy0 e;
    public final /* synthetic */ int f;

    public yy0(zy0 zy0Var, zy0 zy0Var2, int i) {
        this.f = i;
        this.d = zy0Var2;
        this.e = zy0Var;
    }

    @Override // defpackage.bz0
    public final void a(zy0 zy0Var) {
        zy0 zy0Var2;
        zy0 zy0VarB = null;
        if (this.d == zy0Var && zy0Var == this.e) {
            this.e = null;
            this.d = null;
        }
        zy0 zy0Var3 = this.d;
        if (zy0Var3 == zy0Var) {
            switch (this.f) {
                case 0:
                    zy0Var2 = zy0Var3.g;
                    break;
                default:
                    zy0Var2 = zy0Var3.f;
                    break;
            }
            this.d = zy0Var2;
        }
        zy0 zy0Var4 = this.e;
        if (zy0Var4 == zy0Var) {
            zy0 zy0Var5 = this.d;
            if (zy0Var4 != zy0Var5 && zy0Var5 != null) {
                zy0VarB = b(zy0Var4);
            }
            this.e = zy0VarB;
        }
    }

    public final zy0 b(zy0 zy0Var) {
        switch (this.f) {
            case 0:
                return zy0Var.f;
            default:
                return zy0Var.g;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.e != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        zy0 zy0Var = this.e;
        zy0 zy0Var2 = this.d;
        this.e = (zy0Var == zy0Var2 || zy0Var2 == null) ? null : b(zy0Var);
        return zy0Var;
    }
}
