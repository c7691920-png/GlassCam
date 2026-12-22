package defpackage;

import android.view.Choreographer;
import java.util.ArrayList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class u5 implements vk0 {
    public final /* synthetic */ int d;
    public final Object e;
    public final Object f;

    public u5(Choreographer choreographer, s5 s5Var) {
        this.d = 0;
        this.e = choreographer;
        this.f = s5Var;
    }

    @Override // defpackage.pl
    public final nl c(ol olVar) {
        switch (this.d) {
            case 0:
                break;
        }
        return g60.J(this, olVar);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // defpackage.vk0
    public final Object l(ex exVar, il ilVar) {
        ur0 ur0Var;
        boolean z;
        Object objQ;
        u5 u5Var;
        switch (this.d) {
            case 0:
                s5 s5Var = (s5) this.f;
                if (s5Var == null) {
                    nl nlVarC = ilVar.m().c(d2.s);
                    s5Var = nlVarC instanceof s5 ? (s5) nlVarC : null;
                }
                pd pdVar = new pd(1, f60.t(ilVar));
                pdVar.r();
                t5 t5Var = new t5(pdVar, this, exVar);
                if (s5Var == null || !g60.p(s5Var.f, (Choreographer) this.e)) {
                    ((Choreographer) this.e).postFrameCallback(t5Var);
                    pdVar.t(new f4(4, this, t5Var));
                } else {
                    synchronized (s5Var.h) {
                        s5Var.j.add(t5Var);
                        if (!s5Var.m) {
                            s5Var.m = true;
                            s5Var.f.postFrameCallback(s5Var.n);
                        }
                        break;
                    }
                    pdVar.t(new f4(3, s5Var, t5Var));
                }
                return pdVar.q();
            default:
                if (ilVar instanceof ur0) {
                    ur0Var = (ur0) ilVar;
                    int i = ur0Var.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        ur0Var.k = i - Integer.MIN_VALUE;
                    } else {
                        ur0Var = new ur0(this, ilVar);
                    }
                } else {
                    ur0Var = new ur0(this, ilVar);
                }
                Object objL = ur0Var.i;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
                int i2 = ur0Var.k;
                if (i2 != 0) {
                    if (i2 == 1) {
                        exVar = ur0Var.h;
                        u5Var = ur0Var.g;
                        k2.B(objL);
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        k2.B(objL);
                    }
                    return objL;
                }
                k2.B(objL);
                t70 t70Var = (t70) this.f;
                ur0Var.g = this;
                ur0Var.h = exVar;
                ur0Var.k = 1;
                synchronized (t70Var.b) {
                    z = t70Var.a;
                }
                if (z) {
                    objQ = ie1.a;
                } else {
                    pd pdVar2 = new pd(1, f60.t(ur0Var));
                    pdVar2.r();
                    synchronized (t70Var.b) {
                        ((ArrayList) t70Var.c).add(pdVar2);
                    }
                    pdVar2.t(new f4(15, t70Var, pdVar2));
                    objQ = pdVar2.q();
                    if (objQ != coroutineSingletons) {
                        objQ = ie1.a;
                    }
                }
                if (objQ == coroutineSingletons) {
                    return coroutineSingletons;
                }
                u5Var = this;
                vk0 vk0Var = (vk0) u5Var.e;
                ur0Var.g = null;
                ur0Var.h = null;
                ur0Var.k = 2;
                objL = vk0Var.l(exVar, ur0Var);
                if (objL == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return objL;
        }
    }

    @Override // defpackage.pl
    public final pl q(ol olVar) {
        switch (this.d) {
            case 0:
                break;
        }
        return g60.Q(this, olVar);
    }

    @Override // defpackage.pl
    public final Object s(Object obj, gx gxVar) {
        switch (this.d) {
            case 0:
                break;
        }
        return gxVar.f(obj, this);
    }

    @Override // defpackage.pl
    public final pl u(pl plVar) {
        switch (this.d) {
            case 0:
                break;
        }
        return g60.R(this, plVar);
    }

    public u5(vk0 vk0Var) {
        this.d = 1;
        this.e = vk0Var;
        this.f = new t70();
    }
}
