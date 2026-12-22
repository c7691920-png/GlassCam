package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class r30 extends ti0 implements ln {
    public final Handler f;
    public final String g;
    public final boolean h;
    public final r30 i;

    public r30(Handler handler, String str, boolean z) {
        this.f = handler;
        this.g = str;
        this.h = z;
        this.i = z ? this : new r30(handler, str, true);
    }

    @Override // defpackage.ln
    public final void d(long j, pd pdVar) {
        q30 q30Var = new q30(pdVar, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f.postDelayed(q30Var, j)) {
            pdVar.t(new ed(3, this, q30Var));
        } else {
            m(pdVar.h, q30Var);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r30) {
            r30 r30Var = (r30) obj;
            if (r30Var.f == this.f && r30Var.h == this.h) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.rl
    public final void f(pl plVar, Runnable runnable) {
        if (this.f.post(runnable)) {
            return;
        }
        m(plVar, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.f) ^ (this.h ? 1231 : 1237);
    }

    @Override // defpackage.rl
    public final boolean i(pl plVar) {
        return (this.h && g60.p(Looper.myLooper(), this.f.getLooper())) ? false : true;
    }

    public final void m(pl plVar, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        r60 r60Var = (r60) plVar.c(d2.B);
        if (r60Var != null) {
            r60Var.a(cancellationException);
        }
        fn fnVar = mo.a;
        zm.f.f(plVar, runnable);
    }

    @Override // defpackage.rl
    public final String toString() {
        r30 r30Var;
        String str;
        fn fnVar = mo.a;
        ti0 ti0Var = ui0.a;
        if (this == ti0Var) {
            str = "Dispatchers.Main";
        } else {
            try {
                r30Var = ((r30) ti0Var).i;
            } catch (UnsupportedOperationException unused) {
                r30Var = null;
            }
            str = this == r30Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.g;
        if (string == null) {
            string = this.f.toString();
        }
        if (!this.h) {
            return string;
        }
        return string + ".immediate";
    }

    public r30(Handler handler) {
        this(handler, null, false);
    }
}
