package defpackage;

import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.layout.b;
import androidx.compose.ui.node.a;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class y8 extends ok0 implements a, mq, z11, rt0, rk0, tk0, rr0, y70, t20, fv, ov, rv, wq0, db {
    public nk0 q;
    public w8 r;
    public HashSet s;

    public final void A0() {
        if (this.p) {
            this.s.clear();
            g60.V(this).getSnapshotObserver().a(this, i1.r, new x8(this, 1));
        }
    }

    @Override // defpackage.t20
    public final void B(un0 un0Var) {
        nk0 nk0Var = this.q;
        g60.t(nk0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        s8 s8Var = (s8) nk0Var;
        if (s8Var.a) {
            return;
        }
        s8Var.a = true;
        xy0 xy0Var = s8Var.b;
        if (xy0Var != null) {
            xy0Var.o(ie1.a);
        }
        s8Var.b = null;
    }

    @Override // defpackage.wq0
    public final boolean M() {
        return this.p;
    }

    @Override // defpackage.fv
    public final void N(FocusStateImpl focusStateImpl) {
        g60.Z("onFocusEvent called on wrong node");
        throw null;
    }

    @Override // defpackage.rt0
    public final void R() {
        nk0 nk0Var = this.q;
        g60.t(nk0Var, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((st0) nk0Var).d.b();
    }

    @Override // androidx.compose.ui.node.a
    public final dj0 W(ej0 ej0Var, zi0 zi0Var, long j) {
        nk0 nk0Var = this.q;
        g60.t(nk0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((n50) ((b) nk0Var)).i(ej0Var, zi0Var, j);
    }

    @Override // defpackage.rr0
    public final Object Z(Object obj) {
        g60.t(this.q, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        throw new ClassCastException();
    }

    @Override // androidx.compose.ui.node.a
    public final int a(he0 he0Var, zi0 zi0Var, int i) {
        nk0 nk0Var = this.q;
        g60.t(nk0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((b) nk0Var).a(he0Var, zi0Var, i);
    }

    @Override // defpackage.mq
    public final void a0() {
        f60.u(this);
    }

    @Override // androidx.compose.ui.node.a
    public final int b(he0 he0Var, zi0 zi0Var, int i) {
        nk0 nk0Var = this.q;
        g60.t(nk0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((b) nk0Var).b(he0Var, zi0Var, i);
    }

    @Override // defpackage.rt0
    public final void b0() {
        nk0 nk0Var = this.q;
        g60.t(nk0Var, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [cx, s70] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [ok0] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [ok0] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [lm0] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // defpackage.rk0, defpackage.tk0
    public final Object c(cv0 cv0Var) {
        xj xjVar;
        this.s.add(cv0Var);
        ok0 ok0Var = this.d;
        if (!ok0Var.p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        ok0 ok0Var2 = ok0Var.h;
        l80 l80VarU = g60.U(this);
        while (l80VarU != null) {
            if ((((ok0) l80VarU.B.f).g & 32) != 0) {
                while (ok0Var2 != null) {
                    if ((ok0Var2.f & 32) != 0) {
                        ?? N = ok0Var2;
                        ?? lm0Var = 0;
                        while (N != 0) {
                            if (N instanceof rk0) {
                                rk0 rk0Var = (rk0) N;
                                if (rk0Var.i().n(cv0Var)) {
                                    return rk0Var.i().s(cv0Var);
                                }
                            } else if ((N.f & 32) != 0 && (N instanceof nn)) {
                                ok0 ok0Var3 = ((nn) N).r;
                                int i = 0;
                                N = N;
                                lm0Var = lm0Var;
                                while (ok0Var3 != null) {
                                    if ((ok0Var3.f & 32) != 0) {
                                        i++;
                                        lm0Var = lm0Var;
                                        if (i == 1) {
                                            N = ok0Var3;
                                        } else {
                                            if (lm0Var == 0) {
                                                lm0Var = new lm0(new ok0[16]);
                                            }
                                            if (N != 0) {
                                                lm0Var.b(N);
                                                N = 0;
                                            }
                                            lm0Var.b(ok0Var3);
                                        }
                                    }
                                    ok0Var3 = ok0Var3.i;
                                    N = N;
                                    lm0Var = lm0Var;
                                }
                                if (i == 1) {
                                }
                            }
                            N = g60.n(lm0Var);
                        }
                    }
                    ok0Var2 = ok0Var2.h;
                }
            }
            l80VarU = l80VarU.s();
            ok0Var2 = (l80VarU == null || (xjVar = l80VarU.B) == null) ? null : (o91) xjVar.e;
        }
        return cv0Var.a.a();
    }

    @Override // androidx.compose.ui.node.a
    public final int d(he0 he0Var, zi0 zi0Var, int i) {
        nk0 nk0Var = this.q;
        g60.t(nk0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((b) nk0Var).d(he0Var, zi0Var, i);
    }

    @Override // androidx.compose.ui.node.a
    public final int e(he0 he0Var, zi0 zi0Var, int i) {
        nk0 nk0Var = this.q;
        g60.t(nk0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((b) nk0Var).e(he0Var, zi0Var, i);
    }

    @Override // defpackage.db
    public final long f() {
        return wi0.i0(g60.S(this, 128).f);
    }

    @Override // defpackage.mq
    public final void g(n80 n80Var) {
        nk0 nk0Var = this.q;
        g60.t(nk0Var, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        ((lq) nk0Var).g(n80Var);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [ex, s70] */
    @Override // defpackage.z11
    public final void g0(x11 x11Var) {
        nk0 nk0Var = this.q;
        g60.t(nk0Var, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) nk0Var;
        x11 x11Var2 = new x11();
        x11Var2.e = appendedSemanticsElement.a;
        appendedSemanticsElement.b.g(x11Var2);
        g60.t(x11Var, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        if (x11Var2.e) {
            x11Var.e = true;
        }
        if (x11Var2.f) {
            x11Var.f = true;
        }
        for (Map.Entry entry : x11Var2.d.entrySet()) {
            i21 i21Var = (i21) entry.getKey();
            Object value = entry.getValue();
            LinkedHashMap linkedHashMap = x11Var.d;
            if (!linkedHashMap.containsKey(i21Var)) {
                linkedHashMap.put(i21Var, value);
            } else if (value instanceof k0) {
                Object obj = linkedHashMap.get(i21Var);
                g60.t(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                k0 k0Var = (k0) obj;
                String str = k0Var.a;
                if (str == null) {
                    str = ((k0) value).a;
                }
                kx kxVar = k0Var.b;
                if (kxVar == null) {
                    kxVar = ((k0) value).b;
                }
                linkedHashMap.put(i21Var, new k0(str, kxVar));
            }
        }
    }

    @Override // defpackage.db
    public final rn getDensity() {
        return g60.U(this).u;
    }

    @Override // defpackage.db
    public final LayoutDirection getLayoutDirection() {
        return g60.U(this).v;
    }

    @Override // defpackage.rt0
    public final void h0(jt0 jt0Var, PointerEventPass pointerEventPass, long j) {
        nk0 nk0Var = this.q;
        g60.t(nk0Var, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((st0) nk0Var).d.c(jt0Var, pointerEventPass);
    }

    @Override // defpackage.rk0
    public final vi1 i() {
        w8 w8Var = this.r;
        return w8Var != null ? w8Var : sr.j;
    }

    @Override // defpackage.ov
    public final void n(lv lvVar) {
        g60.Z("applyFocusProperties called on wrong node");
        throw null;
    }

    @Override // defpackage.ok0
    public final void q0() {
        y0(true);
    }

    @Override // defpackage.y70
    public final void r(a80 a80Var) {
    }

    @Override // defpackage.ok0
    public final void r0() {
        z0();
    }

    public final String toString() {
        return this.q.toString();
    }

    @Override // defpackage.rt0
    public final boolean w() {
        nk0 nk0Var = this.q;
        g60.t(nk0Var, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((st0) nk0Var).d.getClass();
        return true;
    }

    @Override // defpackage.y70
    public final void y(long j) {
    }

    public final void y0(boolean z) {
        if (!this.p) {
            g60.Z("initializeModifier called on unattached node");
            throw null;
        }
        nk0 nk0Var = this.q;
        if ((this.f & 32) != 0) {
            if (nk0Var instanceof n50) {
                x8 x8Var = new x8(this, 0);
                lm0 lm0Var = ((AndroidComposeView) g60.V(this)).s0;
                if (!lm0Var.h(x8Var)) {
                    lm0Var.b(x8Var);
                }
            }
            if (nk0Var instanceof sk0) {
                sk0 sk0Var = (sk0) nk0Var;
                w8 w8Var = this.r;
                if (w8Var == null || !w8Var.n(sk0Var.getKey())) {
                    w8 w8Var2 = new w8();
                    w8Var2.j = sk0Var;
                    this.r = w8Var2;
                    if (g60.l(this)) {
                        qk0 modifierLocalManager = g60.V(this).getModifierLocalManager();
                        cv0 key = sk0Var.getKey();
                        modifierLocalManager.b.b(this);
                        modifierLocalManager.c.b(key);
                        modifierLocalManager.a();
                    }
                } else {
                    w8Var.j = sk0Var;
                    qk0 modifierLocalManager2 = g60.V(this).getModifierLocalManager();
                    cv0 key2 = sk0Var.getKey();
                    modifierLocalManager2.b.b(this);
                    modifierLocalManager2.c.b(key2);
                    modifierLocalManager2.a();
                }
            }
        }
        if ((this.f & 4) != 0 && !z) {
            g60.S(this, 2).H0();
        }
        if ((this.f & 2) != 0) {
            if (g60.l(this)) {
                un0 un0Var = this.k;
                g60.s(un0Var);
                ((h80) un0Var).V0(this);
                uq0 uq0Var = un0Var.G;
                if (uq0Var != null) {
                    uq0Var.invalidate();
                }
            }
            if (!z) {
                g60.S(this, 2).H0();
                g60.U(this).A();
            }
        }
        if (nk0Var instanceof ua0) {
            ((ua0) nk0Var).a.j = g60.U(this);
        }
        if ((this.f & 256) != 0 && (nk0Var instanceof s8) && g60.l(this)) {
            g60.U(this).A();
        }
        int i = this.f;
        if ((i & 16) != 0 && (nk0Var instanceof st0)) {
            ((st0) nk0Var).d.a = this.k;
        }
        if ((i & 8) != 0) {
            ((AndroidComposeView) g60.V(this)).A();
        }
    }

    public final void z0() {
        if (!this.p) {
            g60.Z("unInitializeModifier called on unattached node");
            throw null;
        }
        nk0 nk0Var = this.q;
        if ((this.f & 32) != 0) {
            if (nk0Var instanceof sk0) {
                qk0 modifierLocalManager = g60.V(this).getModifierLocalManager();
                cv0 key = ((sk0) nk0Var).getKey();
                modifierLocalManager.d.b(g60.U(this));
                modifierLocalManager.e.b(key);
                modifierLocalManager.a();
            }
            if (nk0Var instanceof n50) {
                ((n50) nk0Var).j(g60.a);
            }
        }
        if ((this.f & 8) != 0) {
            ((AndroidComposeView) g60.V(this)).A();
        }
    }
}
