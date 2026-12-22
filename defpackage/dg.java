package defpackage;

import android.view.KeyEvent;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.input.pointer.PointerEventPass;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class dg extends nn implements rt0, p70, fv, z11, fd1 {
    public static final d2 J = new d2(26);
    public g91 A;
    public mn B;
    public ju0 C;
    public a40 D;
    public ol0 G;
    public boolean H;
    public final d2 I;
    public ol0 s;
    public a50 t;
    public String u;
    public hy0 v;
    public boolean w;
    public cx x;
    public final aw z;
    public final wv y = new wv();
    public final LinkedHashMap E = new LinkedHashMap();
    public long F = 0;

    public dg(ol0 ol0Var, a50 a50Var, boolean z, String str, hy0 hy0Var, cx cxVar) {
        this.s = ol0Var;
        this.t = a50Var;
        this.u = str;
        this.v = hy0Var;
        this.w = z;
        this.x = cxVar;
        this.z = new aw(ol0Var);
        ol0 ol0Var2 = this.s;
        this.G = ol0Var2;
        this.H = ol0Var2 == null && this.t != null;
        this.I = J;
    }

    public void B0(x11 x11Var) {
    }

    public final void C0() {
        ol0 ol0Var = this.s;
        LinkedHashMap linkedHashMap = this.E;
        if (ol0Var != null) {
            ju0 ju0Var = this.C;
            if (ju0Var != null) {
                ol0Var.b(new iu0(ju0Var));
            }
            a40 a40Var = this.D;
            if (a40Var != null) {
                ol0Var.b(new b40(a40Var));
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                ol0Var.b(new iu0((ju0) it.next()));
            }
        }
        this.C = null;
        this.D = null;
        linkedHashMap.clear();
    }

    public final void D0() {
        a50 a50Var;
        if (this.B == null && (a50Var = this.t) != null) {
            if (this.s == null) {
                this.s = new ol0();
            }
            this.z.B0(this.s);
            ol0 ol0Var = this.s;
            g60.s(ol0Var);
            mn mnVarB = a50Var.b(ol0Var);
            y0(mnVarB);
            this.B = mnVarB;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0079  */
    public final void E0(ol0 ol0Var, a50 a50Var, boolean z, String str, hy0 hy0Var, cx cxVar) {
        boolean z2;
        boolean z3;
        mn mnVar;
        boolean z4 = false;
        if (g60.p(this.G, ol0Var)) {
            z2 = false;
        } else {
            C0();
            this.G = ol0Var;
            this.s = ol0Var;
            z2 = true;
        }
        if (!g60.p(this.t, a50Var)) {
            this.t = a50Var;
            z2 = true;
        }
        boolean z5 = this.w;
        aw awVar = this.z;
        if (z5 != z) {
            mn mnVar2 = this.y;
            if (z) {
                y0(mnVar2);
                y0(awVar);
            } else {
                z0(mnVar2);
                z0(awVar);
                C0();
            }
            hl0.h(this);
            this.w = z;
        }
        if (!g60.p(this.u, str)) {
            this.u = str;
            hl0.h(this);
        }
        if (!g60.p(this.v, hy0Var)) {
            this.v = hy0Var;
            hl0.h(this);
        }
        this.x = cxVar;
        boolean z6 = this.H;
        ol0 ol0Var2 = this.G;
        if (z6 != (ol0Var2 == null && this.t != null)) {
            if (ol0Var2 == null && this.t != null) {
                z4 = true;
            }
            this.H = z4;
            z3 = (z4 || this.B != null) ? z2 : true;
        }
        if (z3 && ((mnVar = this.B) != null || !this.H)) {
            if (mnVar != null) {
                z0(mnVar);
            }
            this.B = null;
            D0();
        }
        awVar.B0(this.s);
    }

    @Override // defpackage.fv
    public final void N(FocusStateImpl focusStateImpl) {
        if (focusStateImpl.a()) {
            D0();
        }
        if (this.w) {
            this.z.N(focusStateImpl);
        }
    }

    @Override // defpackage.rt0
    public final void R() {
        a40 a40Var;
        ol0 ol0Var = this.s;
        if (ol0Var != null && (a40Var = this.D) != null) {
            ol0Var.b(new b40(a40Var));
        }
        this.D = null;
        g91 g91Var = this.A;
        if (g91Var != null) {
            g91Var.R();
        }
    }

    @Override // defpackage.z11
    public final boolean U() {
        return true;
    }

    @Override // defpackage.z11
    public final void g0(x11 x11Var) {
        if (this.v != null) {
            k70[] k70VarArr = h21.a;
            i21 i21Var = f21.q;
            k70 k70Var = h21.a[12];
            i21Var.a(x11Var, new hy0());
        }
        String str = this.u;
        b bVar = new b(0, this);
        k70[] k70VarArr2 = h21.a;
        x11Var.c(w11.b, new k0(str, bVar));
        if (this.w) {
            this.z.g0(x11Var);
        } else {
            x11Var.c(f21.i, ie1.a);
        }
        B0(x11Var);
    }

    @Override // defpackage.rt0
    public final void h0(jt0 jt0Var, PointerEventPass pointerEventPass, long j) {
        long j2 = ((j >> 33) << 32) | (((j << 32) >> 33) & 4294967295L);
        this.F = wk0.a((int) (j2 >> 32), (int) (j2 & 4294967295L));
        D0();
        if (this.w && pointerEventPass == PointerEventPass.e) {
            int i = jt0Var.c;
            if (eo0.e(i, 4)) {
                yi0.y(m0(), null, null, new i(this, null), 3);
            } else if (eo0.e(i, 5)) {
                yi0.y(m0(), null, null, new j(this, null), 3);
            }
        }
        if (this.A == null) {
            k kVar = new k(this, null);
            jt0 jt0Var2 = a91.a;
            g91 g91Var = new g91(null, null, null, kVar);
            y0(g91Var);
            this.A = g91Var;
        }
        g91 g91Var2 = this.A;
        if (g91Var2 != null) {
            g91Var2.h0(jt0Var, pointerEventPass, j);
        }
    }

    @Override // defpackage.p70
    public final boolean m(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.ok0
    public final boolean n0() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0073  */
    /* JADX WARN: Code duplicated, block: B:21:0x007f  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.p70
    public final boolean q(KeyEvent keyEvent) {
        int iC;
        ju0 ju0Var;
        int iC2;
        D0();
        boolean z = this.w;
        LinkedHashMap linkedHashMap = this.E;
        if (z) {
            int i = eg.b;
            if (hm.F(f60.r(keyEvent), 2) && ((iC2 = (int) (g60.c(keyEvent.getKeyCode()) >> 32)) == 23 || iC2 == 66 || iC2 == 160)) {
                if (linkedHashMap.containsKey(new m70(g60.c(keyEvent.getKeyCode())))) {
                    return false;
                }
                ju0 ju0Var2 = new ju0(this.F);
                linkedHashMap.put(new m70(g60.c(keyEvent.getKeyCode())), ju0Var2);
                if (this.s != null) {
                    yi0.y(m0(), null, null, new g(this, ju0Var2, null), 3);
                }
            } else {
                if (this.w) {
                    return false;
                }
                int i2 = eg.b;
                if (hm.F(f60.r(keyEvent), 1)) {
                    return false;
                }
                iC = (int) (g60.c(keyEvent.getKeyCode()) >> 32);
                if (iC == 23 && iC != 66 && iC != 160) {
                    return false;
                }
                ju0Var = (ju0) linkedHashMap.remove(new m70(g60.c(keyEvent.getKeyCode())));
                if (ju0Var != null && this.s != null) {
                    yi0.y(m0(), null, null, new h(this, ju0Var, null), 3);
                }
                this.x.a();
            }
        } else {
            if (this.w) {
                return false;
            }
            int i3 = eg.b;
            if (hm.F(f60.r(keyEvent), 1)) {
                return false;
            }
            iC = (int) (g60.c(keyEvent.getKeyCode()) >> 32);
            if (iC == 23) {
            }
            ju0Var = (ju0) linkedHashMap.remove(new m70(g60.c(keyEvent.getKeyCode())));
            if (ju0Var != null) {
                yi0.y(m0(), null, null, new h(this, ju0Var, null), 3);
            }
            this.x.a();
        }
        return true;
    }

    @Override // defpackage.ok0
    public final void q0() {
        if (!this.H) {
            D0();
        }
        if (this.w) {
            y0(this.y);
            y0(this.z);
        }
    }

    @Override // defpackage.ok0
    public final void r0() {
        C0();
        if (this.G == null) {
            this.s = null;
        }
        mn mnVar = this.B;
        if (mnVar != null) {
            z0(mnVar);
        }
        this.B = null;
    }

    @Override // defpackage.fd1
    public final Object s() {
        return this.I;
    }
}
