package defpackage;

import androidx.compose.ui.node.LayoutNode$UsageByParent;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.viewinterop.ViewFactoryHolder;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l80 implements cj, wq0, lj {
    public static final jy0 M = new jy0("Undefined intrinsics block and it is required", 1);
    public static final i80 N = new i80();
    public static final i3 O = new i3(7);
    public boolean A;
    public final xj B;
    public final s80 C;
    public b90 D;
    public un0 E;
    public boolean F;
    public pk0 G;
    public pk0 H;
    public x5 I;
    public y5 J;
    public boolean K;
    public boolean L;
    public final boolean d;
    public int e;
    public l80 f;
    public int g;
    public final q7 h;
    public lm0 i;
    public boolean j;
    public l80 k;
    public AndroidComposeView l;
    public ViewFactoryHolder m;
    public int n;
    public boolean o;
    public x11 p;
    public final lm0 q;
    public boolean r;
    public cj0 s;
    public q7 t;
    public rn u;
    public LayoutDirection v;
    public ag1 w;
    public bk x;
    public LayoutNode$UsageByParent y;
    public LayoutNode$UsageByParent z;

    public l80(int i, int i2, boolean z) {
        this(y11.a.addAndGet(1), (i & 1) != 0 ? false : z);
    }

    public static void P(l80 l80Var, boolean z, int i) {
        l80 l80VarS;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (l80Var.f == null) {
            g60.Z("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
            throw null;
        }
        AndroidComposeView androidComposeView = l80Var.l;
        if (androidComposeView == null || l80Var.o || l80Var.d) {
            return;
        }
        androidComposeView.y(l80Var, true, z, z2);
        if (z3) {
            q80 q80Var = l80Var.C.s;
            g60.s(q80Var);
            s80 s80Var = q80Var.z;
            l80 l80VarS2 = s80Var.a.s();
            LayoutNode$UsageByParent layoutNode$UsageByParent = s80Var.a.y;
            if (l80VarS2 == null || layoutNode$UsageByParent == LayoutNode$UsageByParent.f) {
                return;
            }
            while (l80VarS2.y == layoutNode$UsageByParent && (l80VarS = l80VarS2.s()) != null) {
                l80VarS2 = l80VarS;
            }
            int iOrdinal = layoutNode$UsageByParent.ordinal();
            if (iOrdinal == 0) {
                if (l80VarS2.f != null) {
                    P(l80VarS2, z, 6);
                    return;
                } else {
                    R(l80VarS2, z, 6);
                    return;
                }
            }
            if (iOrdinal != 1) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            if (l80VarS2.f != null) {
                l80VarS2.O(z);
            } else {
                l80VarS2.Q(z);
            }
        }
    }

    public static void R(l80 l80Var, boolean z, int i) {
        AndroidComposeView androidComposeView;
        l80 l80VarS;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (l80Var.o || l80Var.d || (androidComposeView = l80Var.l) == null) {
            return;
        }
        androidComposeView.y(l80Var, false, z, z2);
        if (z3) {
            s80 s80Var = l80Var.C.r.H;
            l80 l80VarS2 = s80Var.a.s();
            LayoutNode$UsageByParent layoutNode$UsageByParent = s80Var.a.y;
            if (l80VarS2 == null || layoutNode$UsageByParent == LayoutNode$UsageByParent.f) {
                return;
            }
            while (l80VarS2.y == layoutNode$UsageByParent && (l80VarS = l80VarS2.s()) != null) {
                l80VarS2 = l80VarS;
            }
            int iOrdinal = layoutNode$UsageByParent.ordinal();
            if (iOrdinal == 0) {
                R(l80VarS2, z, 6);
            } else {
                if (iOrdinal != 1) {
                    throw new IllegalStateException("Intrinsics isn't used by the parent");
                }
                l80VarS2.Q(z);
            }
        }
    }

    public static void S(l80 l80Var) {
        int i = k80.a[l80Var.C.c.ordinal()];
        s80 s80Var = l80Var.C;
        if (i != 1) {
            throw new IllegalStateException("Unexpected state " + s80Var.c);
        }
        if (s80Var.g) {
            P(l80Var, true, 6);
            return;
        }
        if (s80Var.h) {
            l80Var.O(true);
        }
        if (s80Var.d) {
            R(l80Var, true, 6);
        } else if (s80Var.e) {
            l80Var.Q(true);
        }
    }

    public final void A() {
        if (this.f != null) {
            P(this, false, 7);
        } else {
            R(this, false, 7);
        }
    }

    public final void B() {
        this.p = null;
        ((AndroidComposeView) o80.a(this)).A();
    }

    public final void C() {
        l80 l80Var;
        if (this.g > 0) {
            this.j = true;
        }
        if (!this.d || (l80Var = this.k) == null) {
            return;
        }
        l80Var.C();
    }

    public final boolean D() {
        return this.l != null;
    }

    public final boolean E() {
        return this.C.r.t;
    }

    public final Boolean F() {
        q80 q80Var = this.C.s;
        if (q80Var != null) {
            return Boolean.valueOf(q80Var.r);
        }
        return null;
    }

    public final void G() {
        l80 l80VarS;
        if (this.y == LayoutNode$UsageByParent.f) {
            g();
        }
        q80 q80Var = this.C.s;
        g60.s(q80Var);
        try {
            q80Var.i = true;
            if (!q80Var.m) {
                g60.Z("replace() called on item that was not placed");
                throw null;
            }
            q80Var.y = false;
            boolean z = q80Var.r;
            q80Var.f0(q80Var.p, q80Var.q);
            if (z && !q80Var.y && (l80VarS = q80Var.z.a.s()) != null) {
                l80VarS.O(false);
            }
            q80Var.i = false;
        } catch (Throwable th) {
            q80Var.i = false;
            throw th;
        }
    }

    public final void H(int i, int i2, int i3) {
        if (i == i2) {
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i > i2 ? i + i4 : i;
            int i6 = i > i2 ? i2 + i4 : (i2 + i3) - 2;
            q7 q7Var = this.h;
            Object objN = ((lm0) q7Var.e).n(i5);
            b bVar = (b) q7Var.f;
            bVar.a();
            ((lm0) q7Var.e).a(i6, (l80) objN);
            bVar.a();
        }
        J();
        C();
        A();
    }

    public final void I(l80 l80Var) {
        if (l80Var.C.n > 0) {
            s80 s80Var = this.C;
            s80Var.b(s80Var.n - 1);
        }
        if (this.l != null) {
            l80Var.i();
        }
        l80Var.k = null;
        ((un0) l80Var.B.d).q = null;
        if (l80Var.d) {
            this.g--;
            lm0 lm0Var = (lm0) l80Var.h.e;
            int i = lm0Var.f;
            if (i > 0) {
                Object[] objArr = lm0Var.d;
                int i2 = 0;
                do {
                    ((un0) ((l80) objArr[i2]).B.d).q = null;
                    i2++;
                } while (i2 < i);
            }
        }
        C();
        J();
    }

    public final void J() {
        if (!this.d) {
            this.r = true;
            return;
        }
        l80 l80VarS = s();
        if (l80VarS != null) {
            l80VarS.J();
        }
    }

    public final void K() {
        q7 q7Var = this.h;
        int i = ((lm0) q7Var.e).f;
        while (true) {
            i--;
            lm0 lm0Var = (lm0) q7Var.e;
            if (-1 >= i) {
                lm0Var.g();
                ((b) q7Var.f).a();
                return;
            }
            I((l80) lm0Var.d[i]);
        }
    }

    public final void L(int i, int i2) {
        if (i2 < 0) {
            g60.Y("count (" + i2 + ") must be greater than 0");
            throw null;
        }
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            q7 q7Var = this.h;
            I((l80) ((lm0) q7Var.e).d[i3]);
            Object objN = ((lm0) q7Var.e).n(i3);
            ((b) q7Var.f).a();
            if (i3 == i) {
                return;
            } else {
                i3--;
            }
        }
    }

    @Override // defpackage.wq0
    public final boolean M() {
        return D();
    }

    public final void N() {
        l80 l80VarS;
        if (this.y == LayoutNode$UsageByParent.f) {
            g();
        }
        r80 r80Var = this.C.r;
        r80Var.getClass();
        try {
            r80Var.i = true;
            if (!r80Var.m) {
                g60.Z("replace called on unplaced item");
                throw null;
            }
            boolean z = r80Var.t;
            r80Var.g0(r80Var.o, r80Var.q, r80Var.p);
            if (z && !r80Var.B && (l80VarS = r80Var.H.a.s()) != null) {
                l80VarS.Q(false);
            }
            r80Var.i = false;
        } catch (Throwable th) {
            r80Var.i = false;
            throw th;
        }
    }

    public final void O(boolean z) {
        AndroidComposeView androidComposeView;
        if (this.d || (androidComposeView = this.l) == null) {
            return;
        }
        androidComposeView.z(this, true, z);
    }

    public final void Q(boolean z) {
        AndroidComposeView androidComposeView;
        if (this.d || (androidComposeView = this.l) == null) {
            return;
        }
        androidComposeView.z(this, false, z);
    }

    public final void T() {
        lm0 lm0VarV = v();
        int i = lm0VarV.f;
        if (i > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                l80 l80Var = (l80) objArr[i2];
                LayoutNode$UsageByParent layoutNode$UsageByParent = l80Var.z;
                l80Var.y = layoutNode$UsageByParent;
                if (layoutNode$UsageByParent != LayoutNode$UsageByParent.f) {
                    l80Var.T();
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void U(rn rnVar) {
        if (g60.p(this.u, rnVar)) {
            return;
        }
        this.u = rnVar;
        A();
        l80 l80VarS = s();
        if (l80VarS != null) {
            l80VarS.y();
        }
        z();
        for (ok0 ok0Var = (ok0) this.B.f; ok0Var != null; ok0Var = ok0Var.i) {
            if ((ok0Var.f & 16) != 0) {
                ((rt0) ok0Var).j();
            } else if (ok0Var instanceof eb) {
                ((eb) ok0Var).y0();
            }
        }
    }

    public final void V(l80 l80Var) {
        if (g60.p(l80Var, this.f)) {
            return;
        }
        this.f = l80Var;
        if (l80Var != null) {
            s80 s80Var = this.C;
            if (s80Var.s == null) {
                s80Var.s = new q80(s80Var);
            }
            xj xjVar = this.B;
            un0 un0Var = ((e50) xjVar.c).p;
            for (un0 un0Var2 = (un0) xjVar.d; !g60.p(un0Var2, un0Var) && un0Var2 != null; un0Var2 = un0Var2.p) {
                un0Var2.w0();
            }
        }
        A();
    }

    public final void W(cj0 cj0Var) {
        if (g60.p(this.s, cj0Var)) {
            return;
        }
        this.s = cj0Var;
        q7 q7Var = this.t;
        if (q7Var != null) {
            ((qr0) q7Var.f).setValue(cj0Var);
        }
        A();
    }

    public final void X(pk0 pk0Var) {
        if (!(!this.d || this.G == mk0.a)) {
            g60.Y("Modifiers are not supported on virtual LayoutNodes");
            throw null;
        }
        if (this.L) {
            g60.Y("modifier is updated when deactivated");
            throw null;
        }
        if (D()) {
            a(pk0Var);
        } else {
            this.H = pk0Var;
        }
    }

    public final void Y() {
        if (this.g <= 0 || !this.j) {
            return;
        }
        int i = 0;
        this.j = false;
        lm0 lm0Var = this.i;
        if (lm0Var == null) {
            lm0Var = new lm0(new l80[16]);
            this.i = lm0Var;
        }
        lm0Var.g();
        lm0 lm0Var2 = (lm0) this.h.e;
        int i2 = lm0Var2.f;
        if (i2 > 0) {
            Object[] objArr = lm0Var2.d;
            do {
                l80 l80Var = (l80) objArr[i];
                if (l80Var.d) {
                    lm0Var.c(lm0Var.f, l80Var.v());
                } else {
                    lm0Var.b(l80Var);
                }
                i++;
            } while (i < i2);
        }
        s80 s80Var = this.C;
        s80Var.r.x = true;
        q80 q80Var = s80Var.s;
        if (q80Var != null) {
            q80Var.u = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(pk0 pk0Var) {
        this.G = pk0Var;
        xj xjVar = this.B;
        ok0 ok0Var = (ok0) xjVar.f;
        ok0 ok0VarB = rn0.a;
        if (ok0Var == ok0VarB) {
            g60.Z("padChain called on already padded chain");
            throw null;
        }
        ok0Var.h = ok0VarB;
        ok0VarB.i = ok0Var;
        lm0 lm0Var = (lm0) xjVar.g;
        int i = 0;
        int i2 = lm0Var != null ? lm0Var.f : 0;
        lm0 lm0Var2 = (lm0) xjVar.h;
        if (lm0Var2 == null) {
            lm0Var2 = new lm0(new nk0[16]);
        }
        lm0 lm0Var3 = lm0Var2;
        int i3 = lm0Var3.f;
        if (i3 < 16) {
            i3 = 16;
        }
        lm0 lm0Var4 = new lm0(new pk0[i3]);
        lm0Var4.b(pk0Var);
        h2 h2Var = null;
        while (lm0Var4.l()) {
            pk0 pk0Var2 = (pk0) lm0Var4.n(lm0Var4.f - 1);
            if (pk0Var2 instanceof lh) {
                lh lhVar = (lh) pk0Var2;
                lm0Var4.b(lhVar.b);
                lm0Var4.b(lhVar.a);
            } else if (pk0Var2 instanceof nk0) {
                lm0Var3.b(pk0Var2);
            } else {
                if (h2Var == null) {
                    h2Var = new h2(18, lm0Var3);
                }
                pk0Var2.c(h2Var);
                h2Var = h2Var;
            }
        }
        int i4 = lm0Var3.f;
        ok0 ok0Var2 = (o91) xjVar.e;
        l80 l80Var = (l80) xjVar.b;
        if (i4 == i2) {
            ok0 ok0Var3 = ok0VarB.i;
            int i5 = 0;
            while (ok0Var3 != null && i5 < i2) {
                if (lm0Var == null) {
                    g60.a0("expected prior modifier list to be non-empty");
                    throw null;
                }
                nk0 nk0Var = (nk0) lm0Var.d[i5];
                nk0 nk0Var2 = (nk0) lm0Var3.d[i5];
                char c = g60.p(nk0Var, nk0Var2) ? (char) 2 : hm.o(nk0Var, nk0Var2) ? (char) 1 : (char) 0;
                if (c == 0) {
                    ok0Var3 = ok0Var3.h;
                    break;
                }
                if (c == 1) {
                    xj.l(nk0Var, nk0Var2, ok0Var3);
                }
                ok0Var3 = ok0Var3.i;
                i5++;
            }
            ok0 ok0Var4 = ok0Var3;
            if (i5 < i2) {
                if (lm0Var == null) {
                    g60.a0("expected prior modifier list to be non-empty");
                    throw null;
                }
                if (ok0Var4 == null) {
                    g60.a0("structuralUpdate requires a non-null tail");
                    throw null;
                }
                xjVar.j(i5, lm0Var, lm0Var3, ok0Var4, (l80Var.H != null ? 1 : 0) ^ 1);
                i = 1;
            }
        } else {
            pk0 pk0Var3 = l80Var.H;
            if (pk0Var3 != null && i2 == 0) {
                for (int i6 = 0; i6 < lm0Var3.f; i6++) {
                    ok0VarB = xj.b((nk0) lm0Var3.d[i6], ok0VarB);
                }
                for (ok0 ok0Var5 = ok0Var2.h; ok0Var5 != null && ok0Var5 != rn0.a; ok0Var5 = ok0Var5.h) {
                    i |= ok0Var5.f;
                    ok0Var5.g = i;
                }
            } else if (i4 != 0) {
                if (lm0Var == null) {
                    lm0Var = new lm0(new nk0[16]);
                }
                xjVar.j(0, lm0Var, lm0Var3, ok0VarB, (pk0Var3 != null ? 1 : 0) ^ 1);
            } else {
                if (lm0Var == null) {
                    g60.a0("expected prior modifier list to be non-empty");
                    throw null;
                }
                ok0 ok0Var6 = ok0VarB.i;
                for (int i7 = 0; ok0Var6 != null && i7 < lm0Var.f; i7++) {
                    ok0Var6 = xj.c(ok0Var6).i;
                }
                l80 l80VarS = l80Var.s();
                e50 e50Var = l80VarS != null ? (e50) l80VarS.B.c : null;
                e50 e50Var2 = (e50) xjVar.c;
                e50Var2.q = e50Var;
                xjVar.d = e50Var2;
            }
            i = 1;
        }
        xjVar.g = lm0Var3;
        if (lm0Var != null) {
            lm0Var.g();
        } else {
            lm0Var = null;
        }
        xjVar.h = lm0Var;
        qn0 qn0Var = rn0.a;
        ok0 ok0Var7 = qn0Var.i;
        if (ok0Var7 != null) {
            ok0Var2 = ok0Var7;
        }
        ok0Var2.h = null;
        qn0Var.i = null;
        qn0Var.g = -1;
        qn0Var.k = null;
        if (ok0Var2 == qn0Var) {
            g60.Z("trimChain did not update the head");
            throw null;
        }
        xjVar.f = ok0Var2;
        if (i != 0) {
            xjVar.k();
        }
        this.C.h();
        if (this.f == null && xjVar.f(512)) {
            V(this);
        }
    }

    public final void b(AndroidComposeView androidComposeView) {
        l80 l80Var;
        if (!(this.l == null)) {
            g60.Z("Cannot attach " + this + " as it already is attached.  Tree: " + h(0));
            throw null;
        }
        l80 l80Var2 = this.k;
        if (l80Var2 != null && !g60.p(l80Var2.l, androidComposeView)) {
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(androidComposeView);
            sb.append(") than the parent's owner(");
            l80 l80VarS = s();
            sb.append(l80VarS != null ? l80VarS.l : null);
            sb.append("). This tree: ");
            sb.append(h(0));
            sb.append(" Parent tree: ");
            l80 l80Var3 = this.k;
            sb.append(l80Var3 != null ? l80Var3.h(0) : null);
            g60.Z(sb.toString());
            throw null;
        }
        l80 l80VarS2 = s();
        s80 s80Var = this.C;
        if (l80VarS2 == null) {
            s80Var.r.t = true;
            q80 q80Var = s80Var.s;
            if (q80Var != null) {
                q80Var.r = true;
            }
        }
        xj xjVar = this.B;
        ((un0) xjVar.d).q = l80VarS2 != null ? (e50) l80VarS2.B.c : null;
        this.l = androidComposeView;
        this.n = (l80VarS2 != null ? l80VarS2.n : -1) + 1;
        pk0 pk0Var = this.H;
        if (pk0Var != null) {
            a(pk0Var);
        }
        this.H = null;
        if (xjVar.f(8)) {
            B();
        }
        androidComposeView.getClass();
        l80 l80Var4 = this.k;
        if (l80Var4 == null || (l80Var = l80Var4.f) == null) {
            l80Var = this.f;
        }
        V(l80Var);
        if (this.f == null && xjVar.f(512)) {
            V(this);
        }
        if (!this.L) {
            for (ok0 ok0Var = (ok0) xjVar.f; ok0Var != null; ok0Var = ok0Var.i) {
                ok0Var.o0();
            }
        }
        lm0 lm0Var = (lm0) this.h.e;
        int i = lm0Var.f;
        if (i > 0) {
            Object[] objArr = lm0Var.d;
            int i2 = 0;
            do {
                ((l80) objArr[i2]).b(androidComposeView);
                i2++;
            } while (i2 < i);
        }
        if (!this.L) {
            xjVar.i();
        }
        A();
        if (l80VarS2 != null) {
            l80VarS2.A();
        }
        un0 un0Var = ((e50) xjVar.c).p;
        for (un0 un0Var2 = (un0) xjVar.d; !g60.p(un0Var2, un0Var) && un0Var2 != null; un0Var2 = un0Var2.p) {
            un0Var2.T0(un0Var2.t, true);
            uq0 uq0Var = un0Var2.G;
            if (uq0Var != null) {
                uq0Var.invalidate();
            }
        }
        x5 x5Var = this.I;
        if (x5Var != null) {
            x5Var.g(androidComposeView);
        }
        s80Var.h();
        if (this.L) {
            return;
        }
        ok0 ok0Var2 = (ok0) xjVar.f;
        if ((ok0Var2.g & 7168) != 0) {
            while (ok0Var2 != null) {
                int i3 = ok0Var2.f;
                if (((i3 & 4096) != 0) | ((i3 & 1024) != 0) | ((i3 & 2048) != 0)) {
                    wn0.a(ok0Var2);
                }
                ok0Var2 = ok0Var2.i;
            }
        }
    }

    @Override // defpackage.cj
    public final void c() {
        ViewFactoryHolder viewFactoryHolder = this.m;
        if (viewFactoryHolder != null) {
            viewFactoryHolder.c();
        }
        b90 b90Var = this.D;
        if (b90Var != null) {
            b90Var.d(true);
        }
        this.L = true;
        xj xjVar = this.B;
        for (ok0 ok0Var = (o91) xjVar.e; ok0Var != null; ok0Var = ok0Var.h) {
            if (ok0Var.p) {
                ok0Var.t0();
            }
        }
        ok0 ok0Var2 = (o91) xjVar.e;
        for (ok0 ok0Var3 = ok0Var2; ok0Var3 != null; ok0Var3 = ok0Var3.h) {
            if (ok0Var3.p) {
                ok0Var3.v0();
            }
        }
        while (ok0Var2 != null) {
            if (ok0Var2.p) {
                ok0Var2.p0();
            }
            ok0Var2 = ok0Var2.h;
        }
        if (D()) {
            B();
        }
    }

    public final void d() {
        this.z = this.y;
        LayoutNode$UsageByParent layoutNode$UsageByParent = LayoutNode$UsageByParent.f;
        this.y = layoutNode$UsageByParent;
        lm0 lm0VarV = v();
        int i = lm0VarV.f;
        if (i > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                l80 l80Var = (l80) objArr[i2];
                if (l80Var.y != layoutNode$UsageByParent) {
                    l80Var.d();
                }
                i2++;
            } while (i2 < i);
        }
    }

    @Override // defpackage.cj
    public final void e() {
        if (!D()) {
            g60.Y("onReuse is only expected on attached node");
            throw null;
        }
        ViewFactoryHolder viewFactoryHolder = this.m;
        if (viewFactoryHolder != null) {
            viewFactoryHolder.e();
        }
        b90 b90Var = this.D;
        if (b90Var != null) {
            b90Var.d(false);
        }
        boolean z = this.L;
        xj xjVar = this.B;
        if (z) {
            this.L = false;
            B();
        } else {
            for (ok0 ok0Var = (o91) xjVar.e; ok0Var != null; ok0Var = ok0Var.h) {
                if (ok0Var.p) {
                    ok0Var.t0();
                }
            }
            ok0 ok0Var2 = (o91) xjVar.e;
            for (ok0 ok0Var3 = ok0Var2; ok0Var3 != null; ok0Var3 = ok0Var3.h) {
                if (ok0Var3.p) {
                    ok0Var3.v0();
                }
            }
            while (ok0Var2 != null) {
                if (ok0Var2.p) {
                    ok0Var2.p0();
                }
                ok0Var2 = ok0Var2.h;
            }
        }
        this.e = y11.a.addAndGet(1);
        for (ok0 ok0Var4 = (ok0) xjVar.f; ok0Var4 != null; ok0Var4 = ok0Var4.i) {
            ok0Var4.o0();
        }
        xjVar.i();
        S(this);
    }

    @Override // defpackage.cj
    public final void f() {
        ViewFactoryHolder viewFactoryHolder = this.m;
        if (viewFactoryHolder != null) {
            viewFactoryHolder.f();
        }
        b90 b90Var = this.D;
        if (b90Var != null) {
            b90Var.f();
        }
        xj xjVar = this.B;
        un0 un0Var = ((e50) xjVar.c).p;
        for (un0 un0Var2 = (un0) xjVar.d; !g60.p(un0Var2, un0Var) && un0Var2 != null; un0Var2 = un0Var2.p) {
            un0Var2.r = true;
            un0Var2.E.a();
            if (un0Var2.G != null) {
                un0Var2.T0(null, false);
                un0Var2.o.Q(false);
            }
        }
    }

    public final void g() {
        this.z = this.y;
        this.y = LayoutNode$UsageByParent.f;
        lm0 lm0VarV = v();
        int i = lm0VarV.f;
        if (i > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                l80 l80Var = (l80) objArr[i2];
                if (l80Var.y == LayoutNode$UsageByParent.e) {
                    l80Var.g();
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final String h(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        lm0 lm0VarV = v();
        int i3 = lm0VarV.f;
        if (i3 > 0) {
            Object[] objArr = lm0VarV.d;
            int i4 = 0;
            do {
                sb.append(((l80) objArr[i4]).h(i + 1));
                i4++;
            } while (i4 < i3);
        }
        String string = sb.toString();
        if (i != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        g60.u(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final void i() {
        m80 m80Var;
        AndroidComposeView androidComposeView = this.l;
        if (androidComposeView == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            l80 l80VarS = s();
            sb.append(l80VarS != null ? l80VarS.h(0) : null);
            g60.a0(sb.toString());
            throw null;
        }
        l80 l80VarS2 = s();
        s80 s80Var = this.C;
        if (l80VarS2 != null) {
            l80VarS2.y();
            l80VarS2.A();
            r80 r80Var = s80Var.r;
            LayoutNode$UsageByParent layoutNode$UsageByParent = LayoutNode$UsageByParent.f;
            r80Var.n = layoutNode$UsageByParent;
            q80 q80Var = s80Var.s;
            if (q80Var != null) {
                q80Var.l = layoutNode$UsageByParent;
            }
        }
        m80 m80Var2 = s80Var.r.v;
        m80Var2.b = true;
        m80Var2.c = false;
        m80Var2.d = false;
        m80Var2.e = false;
        m80Var2.f = null;
        q80 q80Var2 = s80Var.s;
        if (q80Var2 != null && (m80Var = q80Var2.s) != null) {
            m80Var.b = true;
            m80Var.c = false;
            m80Var.d = false;
            m80Var.e = false;
            m80Var.f = null;
        }
        y5 y5Var = this.J;
        if (y5Var != null) {
            y5Var.g(androidComposeView);
        }
        xj xjVar = this.B;
        if (xjVar.f(8)) {
            B();
        }
        ok0 ok0Var = (o91) xjVar.e;
        for (ok0 ok0Var2 = ok0Var; ok0Var2 != null; ok0Var2 = ok0Var2.h) {
            if (ok0Var2.p) {
                ok0Var2.v0();
            }
        }
        this.o = true;
        lm0 lm0Var = (lm0) this.h.e;
        int i = lm0Var.f;
        if (i > 0) {
            Object[] objArr = lm0Var.d;
            int i2 = 0;
            do {
                ((l80) objArr[i2]).i();
                i2++;
            } while (i2 < i);
        }
        this.o = false;
        while (ok0Var != null) {
            if (ok0Var.p) {
                ok0Var.p0();
            }
            ok0Var = ok0Var.h;
        }
        bj0 bj0Var = androidComposeView.K;
        q7 q7Var = bj0Var.b;
        ((q7) q7Var.e).n(this);
        ((q7) q7Var.f).n(this);
        ((lm0) bj0Var.e.e).m(this);
        androidComposeView.C = true;
        this.l = null;
        V(null);
        this.n = 0;
        r80 r80Var2 = s80Var.r;
        r80Var2.k = Integer.MAX_VALUE;
        r80Var2.j = Integer.MAX_VALUE;
        r80Var2.t = false;
        q80 q80Var3 = s80Var.s;
        if (q80Var3 != null) {
            q80Var3.k = Integer.MAX_VALUE;
            q80Var3.j = Integer.MAX_VALUE;
            q80Var3.r = false;
        }
    }

    public final void j(rd rdVar, d30 d30Var) {
        ((un0) this.B.d).t0(rdVar, d30Var);
    }

    public final void k() {
        if (this.f != null) {
            P(this, false, 5);
        } else {
            R(this, false, 5);
        }
        r80 r80Var = this.C.r;
        rk rkVar = r80Var.l ? new rk(r80Var.g) : null;
        if (rkVar != null) {
            AndroidComposeView androidComposeView = this.l;
            if (androidComposeView != null) {
                androidComposeView.t(this, rkVar.a);
                return;
            }
            return;
        }
        AndroidComposeView androidComposeView2 = this.l;
        if (androidComposeView2 != null) {
            androidComposeView2.s(true);
        }
    }

    public final List l() {
        q80 q80Var = this.C.s;
        g60.s(q80Var);
        s80 s80Var = q80Var.z;
        s80Var.a.n();
        boolean z = q80Var.u;
        lm0 lm0Var = q80Var.t;
        if (!z) {
            return lm0Var.f();
        }
        l80 l80Var = s80Var.a;
        lm0 lm0VarV = l80Var.v();
        int i = lm0VarV.f;
        if (i > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                l80 l80Var2 = (l80) objArr[i2];
                if (lm0Var.f <= i2) {
                    q80 q80Var2 = l80Var2.C.s;
                    g60.s(q80Var2);
                    lm0Var.b(q80Var2);
                } else {
                    q80 q80Var3 = l80Var2.C.s;
                    g60.s(q80Var3);
                    Object[] objArr2 = lm0Var.d;
                    Object obj = objArr2[i2];
                    objArr2[i2] = q80Var3;
                }
                i2++;
            } while (i2 < i);
        }
        lm0Var.o(((im0) l80Var.n()).d.f, lm0Var.f);
        q80Var.u = false;
        return lm0Var.f();
    }

    public final List m() {
        return this.C.r.U();
    }

    public final List n() {
        return v().f();
    }

    public final x11 o() {
        if (!D() || this.L) {
            return null;
        }
        if (!this.B.f(8) || this.p != null) {
            return this.p;
        }
        aw0 aw0Var = new aw0();
        aw0Var.d = new x11();
        xq0 snapshotObserver = o80.a(this).getSnapshotObserver();
        snapshotObserver.a(this, snapshotObserver.d, new z2(7, this, aw0Var));
        x11 x11Var = (x11) aw0Var.d;
        this.p = x11Var;
        return x11Var;
    }

    public final List p() {
        return ((lm0) this.h.e).f();
    }

    public final LayoutNode$UsageByParent q() {
        LayoutNode$UsageByParent layoutNode$UsageByParent;
        q80 q80Var = this.C.s;
        return (q80Var == null || (layoutNode$UsageByParent = q80Var.l) == null) ? LayoutNode$UsageByParent.f : layoutNode$UsageByParent;
    }

    public final q7 r() {
        q7 q7Var = this.t;
        if (q7Var != null) {
            return q7Var;
        }
        q7 q7Var2 = new q7(this, this.s);
        this.t = q7Var2;
        return q7Var2;
    }

    public final l80 s() {
        l80 l80Var = this.k;
        while (l80Var != null && l80Var.d) {
            l80Var = l80Var.k;
        }
        return l80Var;
    }

    public final int t() {
        return this.C.r.k;
    }

    public final String toString() {
        return od1.U(this) + " children: " + ((im0) n()).d.f + " measurePolicy: " + this.s;
    }

    public final lm0 u() {
        boolean z = this.r;
        lm0 lm0Var = this.q;
        if (z) {
            lm0Var.g();
            lm0Var.c(lm0Var.f, v());
            lm0Var.p(O);
            this.r = false;
        }
        return lm0Var;
    }

    public final lm0 v() {
        Y();
        if (this.g == 0) {
            return (lm0) this.h.e;
        }
        lm0 lm0Var = this.i;
        g60.s(lm0Var);
        return lm0Var;
    }

    public final void w(long j, y30 y30Var, boolean z, boolean z2) {
        xj xjVar = this.B;
        un0 un0Var = (un0) xjVar.d;
        gx0 gx0Var = un0.H;
        ((un0) xjVar.d).F0(un0.J, un0Var.y0(j, true), y30Var, z, z2);
    }

    public final void x(int i, l80 l80Var) {
        if (!(l80Var.k == null)) {
            StringBuilder sb = new StringBuilder("Cannot insert ");
            sb.append(l80Var);
            sb.append(" because it already has a parent. This tree: ");
            sb.append(h(0));
            sb.append(" Other tree: ");
            l80 l80Var2 = l80Var.k;
            sb.append(l80Var2 != null ? l80Var2.h(0) : null);
            g60.Z(sb.toString());
            throw null;
        }
        if (l80Var.l != null) {
            g60.Z("Cannot insert " + l80Var + " because it already has an owner. This tree: " + h(0) + " Other tree: " + l80Var.h(0));
            throw null;
        }
        l80Var.k = this;
        q7 q7Var = this.h;
        ((lm0) q7Var.e).a(i, l80Var);
        ((b) q7Var.f).a();
        J();
        if (l80Var.d) {
            this.g++;
        }
        C();
        AndroidComposeView androidComposeView = this.l;
        if (androidComposeView != null) {
            l80Var.b(androidComposeView);
        }
        if (l80Var.C.n > 0) {
            s80 s80Var = this.C;
            s80Var.b(s80Var.n + 1);
        }
    }

    public final void y() {
        if (this.F) {
            xj xjVar = this.B;
            un0 un0Var = (e50) xjVar.c;
            un0 un0Var2 = ((un0) xjVar.d).q;
            this.E = null;
            while (!g60.p(un0Var, un0Var2)) {
                if ((un0Var != null ? un0Var.G : null) != null) {
                    this.E = un0Var;
                    break;
                }
                un0Var = un0Var != null ? un0Var.q : null;
            }
        }
        un0 un0Var3 = this.E;
        if (un0Var3 != null && un0Var3.G == null) {
            g60.a0("layer was not set");
            throw null;
        }
        if (un0Var3 != null) {
            un0Var3.H0();
            return;
        }
        l80 l80VarS = s();
        if (l80VarS != null) {
            l80VarS.y();
        }
    }

    public final void z() {
        xj xjVar = this.B;
        un0 un0Var = (un0) xjVar.d;
        e50 e50Var = (e50) xjVar.c;
        while (un0Var != e50Var) {
            g60.t(un0Var, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            h80 h80Var = (h80) un0Var;
            uq0 uq0Var = h80Var.G;
            if (uq0Var != null) {
                uq0Var.invalidate();
            }
            un0Var = h80Var.p;
        }
        uq0 uq0Var2 = ((e50) xjVar.c).G;
        if (uq0Var2 != null) {
            uq0Var2.invalidate();
        }
    }

    public l80(int i, boolean z) {
        this.d = z;
        this.e = i;
        this.h = new q7(12, new lm0(new l80[16]), new b(5, this));
        this.q = new lm0(new l80[16]);
        this.r = true;
        this.s = M;
        this.u = o80.a;
        this.v = LayoutDirection.d;
        this.w = N;
        bk.c.getClass();
        this.x = ak.b;
        LayoutNode$UsageByParent layoutNode$UsageByParent = LayoutNode$UsageByParent.f;
        this.y = layoutNode$UsageByParent;
        this.z = layoutNode$UsageByParent;
        this.B = new xj(this);
        this.C = new s80(this);
        this.F = true;
        this.G = mk0.a;
    }
}
