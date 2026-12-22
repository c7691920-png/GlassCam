package defpackage;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.input.pointer.PointerEventPass;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public abstract class zp extends nn implements rt0, zj {
    public Orientation s;
    public s70 t;
    public boolean u;
    public ol0 v;
    public ab w;
    public bq x;
    public boolean y;
    public g91 z;

    /* JADX WARN: Multi-variable type inference failed */
    public zp(ex exVar, boolean z, ol0 ol0Var, Orientation orientation) {
        this.s = orientation;
        this.t = (s70) exVar;
        this.u = z;
        this.v = ol0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object B0(zp zpVar, il ilVar) {
        up upVar;
        zpVar.getClass();
        if (ilVar instanceof up) {
            upVar = (up) ilVar;
            int i = upVar.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                upVar.j = i - Integer.MIN_VALUE;
            } else {
                upVar = new up(zpVar, ilVar);
            }
        } else {
            upVar = new up(zpVar, ilVar);
        }
        Object obj = upVar.h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = upVar.j;
        if (i2 == 0) {
            k2.B(obj);
            bq bqVar = zpVar.x;
            if (bqVar != null) {
                ol0 ol0Var = zpVar.v;
                if (ol0Var != null) {
                    aq aqVar = new aq(bqVar);
                    upVar.g = zpVar;
                    upVar.j = 1;
                    if (ol0Var.a(aqVar, upVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            zpVar.H0(0L);
            return ie1.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        zpVar = upVar.g;
        k2.B(obj);
        zpVar.x = null;
        zpVar.H0(0L);
        return ie1.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object C0(zp zpVar, kp kpVar, il ilVar) {
        vp vpVar;
        ol0 ol0Var;
        bq bqVar;
        zp zpVar2;
        bq bqVar2;
        zpVar.getClass();
        if (ilVar instanceof vp) {
            vpVar = (vp) ilVar;
            int i = vpVar.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                vpVar.l = i - Integer.MIN_VALUE;
            } else {
                vpVar = new vp(zpVar, ilVar);
            }
        } else {
            vpVar = new vp(zpVar, ilVar);
        }
        Object obj = vpVar.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = vpVar.l;
        if (i2 != 0) {
            if (i2 == 1) {
                kpVar = vpVar.h;
                zpVar = vpVar.g;
                k2.B(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bqVar2 = vpVar.i;
                kpVar = vpVar.h;
                zpVar2 = vpVar.g;
                k2.B(obj);
            }
            bqVar = bqVar2;
            zpVar = zpVar2;
            zpVar.x = bqVar;
            zpVar.G0(kpVar.a);
            return ie1.a;
        }
        k2.B(obj);
        bq bqVar3 = zpVar.x;
        if (bqVar3 != null && (ol0Var = zpVar.v) != null) {
            aq aqVar = new aq(bqVar3);
            vpVar.g = zpVar;
            vpVar.h = kpVar;
            vpVar.l = 1;
            if (ol0Var.a(aqVar, vpVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        bqVar = new bq();
        ol0 ol0Var2 = zpVar.v;
        if (ol0Var2 != null) {
            vpVar.g = zpVar;
            vpVar.h = kpVar;
            vpVar.i = bqVar;
            vpVar.l = 2;
            if (ol0Var2.a(bqVar, vpVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            zpVar2 = zpVar;
            bqVar2 = bqVar;
            bqVar = bqVar2;
            zpVar = zpVar2;
        }
        zpVar.x = bqVar;
        zpVar.G0(kpVar.a);
        return ie1.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object D0(zp zpVar, lp lpVar, il ilVar) {
        wp wpVar;
        zpVar.getClass();
        if (ilVar instanceof wp) {
            wpVar = (wp) ilVar;
            int i = wpVar.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                wpVar.k = i - Integer.MIN_VALUE;
            } else {
                wpVar = new wp(zpVar, ilVar);
            }
        } else {
            wpVar = new wp(zpVar, ilVar);
        }
        Object obj = wpVar.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = wpVar.k;
        if (i2 == 0) {
            k2.B(obj);
            bq bqVar = zpVar.x;
            if (bqVar != null) {
                ol0 ol0Var = zpVar.v;
                if (ol0Var != null) {
                    cq cqVar = new cq(bqVar);
                    wpVar.g = zpVar;
                    wpVar.h = lpVar;
                    wpVar.k = 1;
                    if (ol0Var.a(cqVar, wpVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            zpVar.H0(lpVar.a);
            return ie1.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        lpVar = wpVar.h;
        zpVar = wpVar.g;
        k2.B(obj);
        zpVar.x = null;
        zpVar.H0(lpVar.a);
        return ie1.a;
    }

    public final void E0() {
        bq bqVar = this.x;
        if (bqVar != null) {
            ol0 ol0Var = this.v;
            if (ol0Var != null) {
                ol0Var.b(new aq(bqVar));
            }
            this.x = null;
        }
    }

    public abstract Object F0(xp xpVar, yp ypVar);

    public abstract void G0(long j);

    public abstract void H0(long j);

    public abstract boolean I0();

    /* JADX WARN: Multi-variable type inference failed */
    public final void J0(ex exVar, boolean z, ol0 ol0Var, Orientation orientation, boolean z2) {
        g91 g91Var;
        this.t = (s70) exVar;
        boolean z3 = true;
        if (this.u != z) {
            this.u = z;
            if (!z) {
                E0();
                g91 g91Var2 = this.z;
                if (g91Var2 != null) {
                    z0(g91Var2);
                }
                this.z = null;
            }
            z2 = true;
        }
        if (!g60.p(this.v, ol0Var)) {
            E0();
            this.v = ol0Var;
        }
        if (this.s != orientation) {
            this.s = orientation;
        } else {
            z3 = z2;
        }
        if (!z3 || (g91Var = this.z) == null) {
            return;
        }
        g91Var.z0();
    }

    @Override // defpackage.rt0
    public final void R() {
        g91 g91Var = this.z;
        if (g91Var != null) {
            g91Var.R();
        }
    }

    public void h0(jt0 jt0Var, PointerEventPass pointerEventPass, long j) {
        if (this.u && this.z == null) {
            tp tpVar = new tp(this, null);
            jt0 jt0Var2 = a91.a;
            g91 g91Var = new g91(null, null, null, tpVar);
            y0(g91Var);
            this.z = g91Var;
        }
        g91 g91Var2 = this.z;
        if (g91Var2 != null) {
            g91Var2.h0(jt0Var, pointerEventPass, j);
        }
    }

    @Override // defpackage.ok0
    public final void r0() {
        this.y = false;
        E0();
    }
}
