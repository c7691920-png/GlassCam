package defpackage;

import java.util.Arrays;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {
    public j0[] d;
    public int e;
    public int f;
    public t81 g;

    public final j0 a() {
        j0 j0VarD;
        t81 t81Var;
        synchronized (this) {
            try {
                j0[] j0VarArrF = this.d;
                if (j0VarArrF == null) {
                    j0VarArrF = f();
                    this.d = j0VarArrF;
                } else if (this.e >= j0VarArrF.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(j0VarArrF, j0VarArrF.length * 2);
                    g60.u(objArrCopyOf, "copyOf(...)");
                    this.d = (j0[]) objArrCopyOf;
                    j0VarArrF = (j0[]) objArrCopyOf;
                }
                int i = this.f;
                do {
                    j0VarD = j0VarArrF[i];
                    if (j0VarD == null) {
                        j0VarD = d();
                        j0VarArrF[i] = j0VarD;
                    }
                    i++;
                    if (i >= j0VarArrF.length) {
                        i = 0;
                    }
                } while (!j0VarD.a(this));
                this.f = i;
                this.e++;
                t81Var = this.g;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (t81Var != null) {
            t81Var.w(1);
        }
        return j0VarD;
    }

    public abstract j0 d();

    public abstract j0[] f();

    public final void g(j0 j0Var) {
        t81 t81Var;
        int i;
        hl[] hlVarArrB;
        synchronized (this) {
            try {
                int i2 = this.e - 1;
                this.e = i2;
                t81Var = this.g;
                if (i2 == 0) {
                    this.f = 0;
                }
                g60.t(j0Var, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                hlVarArrB = j0Var.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (hl hlVar : hlVarArrB) {
            if (hlVar != null) {
                hlVar.o(ie1.a);
            }
        }
        if (t81Var != null) {
            t81Var.w(-1);
        }
    }

    public final t81 h() {
        t81 t81Var;
        synchronized (this) {
            t81Var = this.g;
            if (t81Var == null) {
                int i = this.e;
                t81Var = new t81(1, Integer.MAX_VALUE, BufferOverflow.e);
                t81Var.q(Integer.valueOf(i));
                this.g = t81Var;
            }
        }
        return t81Var;
    }
}
