package defpackage;

import androidx.compose.ui.input.pointer.PointerEventPass;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class g40 extends ok0 implements rt0 {
    public ol0 q;
    public a40 r;

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object y0(g40 g40Var, il ilVar) {
        c40 c40Var;
        a40 a40Var;
        g40Var.getClass();
        if (ilVar instanceof c40) {
            c40Var = (c40) ilVar;
            int i = c40Var.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                c40Var.k = i - Integer.MIN_VALUE;
            } else {
                c40Var = new c40(g40Var, ilVar);
            }
        } else {
            c40Var = new c40(g40Var, ilVar);
        }
        Object obj = c40Var.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = c40Var.k;
        if (i2 == 0) {
            k2.B(obj);
            if (g40Var.r == null) {
                a40Var = new a40();
                ol0 ol0Var = g40Var.q;
                c40Var.g = g40Var;
                c40Var.h = a40Var;
                c40Var.k = 1;
                if (ol0Var.a(a40Var, c40Var) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return ie1.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a40 a40Var2 = c40Var.h;
        g40 g40Var2 = c40Var.g;
        k2.B(obj);
        a40Var = a40Var2;
        g40Var = g40Var2;
        g40Var.r = a40Var;
        return ie1.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object z0(g40 g40Var, il ilVar) {
        d40 d40Var;
        g40Var.getClass();
        if (ilVar instanceof d40) {
            d40Var = (d40) ilVar;
            int i = d40Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                d40Var.j = i - Integer.MIN_VALUE;
            } else {
                d40Var = new d40(g40Var, ilVar);
            }
        } else {
            d40Var = new d40(g40Var, ilVar);
        }
        Object obj = d40Var.h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = d40Var.j;
        if (i2 == 0) {
            k2.B(obj);
            a40 a40Var = g40Var.r;
            if (a40Var != null) {
                b40 b40Var = new b40(a40Var);
                ol0 ol0Var = g40Var.q;
                d40Var.g = g40Var;
                d40Var.j = 1;
                if (ol0Var.a(b40Var, d40Var) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return ie1.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g40Var = d40Var.g;
        k2.B(obj);
        g40Var.r = null;
        return ie1.a;
    }

    public final void A0() {
        a40 a40Var = this.r;
        if (a40Var != null) {
            this.q.b(new b40(a40Var));
            this.r = null;
        }
    }

    @Override // defpackage.rt0
    public final void R() {
        A0();
    }

    @Override // defpackage.rt0
    public final void h0(jt0 jt0Var, PointerEventPass pointerEventPass, long j) {
        if (pointerEventPass == PointerEventPass.e) {
            int i = jt0Var.c;
            if (eo0.e(i, 4)) {
                yi0.y(m0(), null, null, new e40(this, null), 3);
            } else if (eo0.e(i, 5)) {
                yi0.y(m0(), null, null, new f40(this, null), 3);
            }
        }
    }

    @Override // defpackage.ok0
    public final void r0() {
        A0();
    }
}
