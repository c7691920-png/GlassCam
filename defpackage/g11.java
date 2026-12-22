package defpackage;

import android.view.KeyEvent;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.a;
import androidx.compose.ui.input.pointer.PointerEventPass;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class g11 extends zp implements fo0, ov, p70, z11 {
    public tq0 A;
    public um B;
    public final dn0 C;
    public final r01 D;
    public final um E;
    public final p11 F;
    public final x01 G;
    public final dl H;
    public d2 I;
    public n J;
    public f11 K;

    public g11(oa oaVar, um umVar, ol0 ol0Var, tq0 tq0Var, h11 h11Var, Orientation orientation, boolean z, boolean z2) {
        super(yz0.r, z, ol0Var, orientation);
        this.A = tq0Var;
        this.B = umVar;
        dn0 dn0Var = new dn0();
        this.C = dn0Var;
        r01 r01Var = new r01();
        r01Var.q = z;
        y0(r01Var);
        this.D = r01Var;
        um umVar2 = new um(new jm(new d1(a.c)));
        this.E = umVar2;
        tq0 tq0Var2 = this.A;
        um umVar3 = this.B;
        p11 p11Var = new p11(h11Var, tq0Var2, umVar3 == null ? umVar2 : umVar3, orientation, z2, dn0Var);
        this.F = p11Var;
        x01 x01Var = new x01(p11Var, z);
        this.G = x01Var;
        dl dlVar = new dl(orientation, p11Var, z2, oaVar);
        y0(dlVar);
        this.H = dlVar;
        y0(new hn0(x01Var, dn0Var));
        y0(new sv());
        ka kaVar = new ka();
        kaVar.q = dlVar;
        y0(kaVar);
        h2 h2Var = new h2(25, this);
        dw dwVar = new dw();
        dwVar.q = h2Var;
        y0(dwVar);
    }

    @Override // defpackage.zp
    public final Object F0(xp xpVar, yp ypVar) {
        MutatePriority mutatePriority = MutatePriority.e;
        p11 p11Var = this.F;
        Object objE = p11Var.e(mutatePriority, new y01(xpVar, p11Var, null), ypVar);
        return objE == CoroutineSingletons.d ? objE : ie1.a;
    }

    @Override // defpackage.zp
    public final void G0(long j) {
    }

    @Override // defpackage.zp
    public final void H0(long j) {
        yi0.y(this.C.c(), null, null, new z01(this, j, null), 3);
    }

    @Override // defpackage.zp
    public final boolean I0() {
        p11 p11Var = this.F;
        if (!p11Var.a.e()) {
            tq0 tq0Var = p11Var.b;
            if (!(tq0Var != null ? tq0Var.m() : false)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.fo0
    public final void f0() {
        go0.l(this, new b(17, this));
    }

    @Override // defpackage.z11
    public final void g0(x11 x11Var) {
        if (this.u && (this.J == null || this.K == null)) {
            this.J = new n(5, this);
            this.K = new f11(this, null);
        }
        n nVar = this.J;
        if (nVar != null) {
            k70[] k70VarArr = h21.a;
            x11Var.c(w11.d, new k0(null, nVar));
        }
        f11 f11Var = this.K;
        if (f11Var != null) {
            k70[] k70VarArr2 = h21.a;
            x11Var.c(w11.e, f11Var);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [ex, s70] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.List] */
    @Override // defpackage.zp, defpackage.rt0
    public final void h0(jt0 jt0Var, PointerEventPass pointerEventPass, long j) {
        long j2;
        ?? r0 = jt0Var.a;
        int size = r0.size();
        for (int i = 0; i < size; i++) {
            if (((Boolean) this.t.g((ot0) r0.get(i))).booleanValue()) {
                super.h0(jt0Var, pointerEventPass, j);
                break;
            }
        }
        if (pointerEventPass == PointerEventPass.e && eo0.e(jt0Var.c, 6)) {
            ?? r8 = jt0Var.a;
            int size2 = r8.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (((ot0) r8.get(i2)).b()) {
                    return;
                }
            }
            g60.s(this.I);
            rn rnVar = g60.U(this).u;
            io0 io0Var = new io0(0L);
            int size3 = r8.size();
            int i3 = 0;
            while (true) {
                j2 = io0Var.a;
                if (i3 >= size3) {
                    break;
                }
                io0Var = new io0(io0.h(j2, ((ot0) r8.get(i3)).j));
                i3++;
            }
            yi0.y(m0(), null, null, new d11(this, io0.i(-rnVar.J(64), j2), null), 3);
            int size4 = r8.size();
            for (int i4 = 0; i4 < size4; i4++) {
                ((ot0) r8.get(i4)).a();
            }
        }
    }

    @Override // defpackage.p70
    public final boolean m(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.ov
    public final void n(lv lvVar) {
        lvVar.c(false);
    }

    @Override // defpackage.ok0
    public final boolean n0() {
        return false;
    }

    @Override // defpackage.p70
    public final boolean q(KeyEvent keyEvent) {
        long jA;
        if (!this.u) {
            return false;
        }
        if ((!m70.a(g60.c(keyEvent.getKeyCode()), m70.l) && !m70.a(g60.c(keyEvent.getKeyCode()), m70.k)) || !hm.F(f60.r(keyEvent), 2) || keyEvent.isCtrlPressed()) {
            return false;
        }
        boolean z = this.F.d == Orientation.d;
        dl dlVar = this.H;
        if (z) {
            int i = (int) (dlVar.y & 4294967295L);
            jA = wk0.a(0.0f, m70.a(g60.c(keyEvent.getKeyCode()), m70.k) ? i : -i);
        } else {
            int i2 = (int) (dlVar.y >> 32);
            jA = wk0.a(m70.a(g60.c(keyEvent.getKeyCode()), m70.k) ? i2 : -i2, 0.0f);
        }
        yi0.y(m0(), null, null, new b11(this, jA, null), 3);
        return true;
    }

    @Override // defpackage.ok0
    public final void q0() {
        go0.l(this, new b(17, this));
        this.I = d2.r;
    }
}
