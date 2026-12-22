package defpackage;

import android.view.ViewGroup;
import androidx.compose.ui.node.LayoutNode$UsageByParent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b90 implements cj {
    public final l80 d;
    public vj e;
    public q7 f;
    public int g;
    public int h;
    public int q;
    public int r;
    public final HashMap i = new HashMap();
    public final HashMap j = new HashMap();
    public final w80 k = new w80(this);
    public final u80 l = new u80(this);
    public final HashMap m = new HashMap();
    public final s81 n = new s81();
    public final LinkedHashMap o = new LinkedHashMap();
    public final lm0 p = new lm0(new Object[16]);
    public final String s = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    public b90(l80 l80Var, q7 q7Var) {
        this.d = l80Var;
        this.f = q7Var;
    }

    public static yj i(yj yjVar, l80 l80Var, boolean z, vj vjVar, ri riVar) {
        if (yjVar == null || yjVar.u) {
            ViewGroup.LayoutParams layoutParams = ti1.a;
            yjVar = new yj(vjVar, new p7(l80Var));
        }
        if (z) {
            sj sjVar = yjVar.t;
            sjVar.y = 100;
            sjVar.x = true;
            yjVar.j(riVar);
            if (sjVar.E || sjVar.y != 100) {
                k2.z("Cannot disable reuse from root if it was caused by other groups");
                throw null;
            }
            sjVar.y = -1;
            sjVar.x = false;
        } else {
            yjVar.j(riVar);
        }
        return yjVar;
    }

    public final void a(int i) {
        boolean z;
        boolean z2 = false;
        this.q = 0;
        int i2 = (((im0) this.d.p()).d.f - this.r) - 1;
        if (i <= i2) {
            this.n.clear();
            if (i <= i2) {
                int i3 = i;
                while (true) {
                    Object obj = this.i.get((l80) ((im0) this.d.p()).get(i3));
                    g60.s(obj);
                    this.n.d.add(((t80) obj).a);
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            q7 q7Var = this.f;
            s81 s81Var = this.n;
            LinkedHashMap linkedHashMap = (LinkedHashMap) q7Var.f;
            linkedHashMap.clear();
            Iterator it = s81Var.d.iterator();
            while (it.hasNext()) {
                Object objB = ((p90) q7Var.e).b(it.next());
                Integer num = (Integer) linkedHashMap.get(objB);
                int iIntValue = num != null ? num.intValue() : 0;
                if (iIntValue == 7) {
                    it.remove();
                } else {
                    linkedHashMap.put(objB, Integer.valueOf(iIntValue + 1));
                }
            }
            r51 r51VarM = en0.m();
            ex exVarF = r51VarM != null ? r51VarM.f() : null;
            r51 r51VarS = en0.s(r51VarM);
            z = false;
            while (i2 >= i) {
                try {
                    l80 l80Var = (l80) ((im0) this.d.p()).get(i2);
                    Object obj2 = this.i.get(l80Var);
                    g60.s(obj2);
                    t80 t80Var = (t80) obj2;
                    Object obj3 = t80Var.a;
                    if (this.n.d.contains(obj3)) {
                        this.q++;
                        if (((Boolean) t80Var.f.getValue()).booleanValue()) {
                            s80 s80Var = l80Var.C;
                            r80 r80Var = s80Var.r;
                            LayoutNode$UsageByParent layoutNode$UsageByParent = LayoutNode$UsageByParent.f;
                            r80Var.n = layoutNode$UsageByParent;
                            q80 q80Var = s80Var.s;
                            if (q80Var != null) {
                                q80Var.l = layoutNode$UsageByParent;
                            }
                            t80Var.f.setValue(Boolean.FALSE);
                            z = true;
                        }
                    } else {
                        l80 l80Var2 = this.d;
                        l80Var2.o = true;
                        this.i.remove(l80Var);
                        yj yjVar = t80Var.c;
                        if (yjVar != null) {
                            yjVar.l();
                        }
                        this.d.L(i2, 1);
                        l80Var2.o = false;
                    }
                    this.j.remove(obj3);
                    i2--;
                } catch (Throwable th) {
                    en0.A(r51VarM, r51VarS, exVarF);
                    throw th;
                }
            }
            en0.A(r51VarM, r51VarS, exVarF);
        } else {
            z = false;
        }
        if (z) {
            synchronized (x51.b) {
                em0 em0Var = ((y20) x51.i.get()).h;
                if (em0Var != null && em0Var.h()) {
                    z2 = true;
                }
            }
            if (z2) {
                x51.a();
            }
        }
        b();
    }

    public final void b() {
        int i = ((im0) this.d.p()).d.f;
        HashMap map = this.i;
        if (map.size() != i) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + map.size() + ") and the children count on the SubcomposeLayout (" + i + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if ((i - this.q) - this.r < 0) {
            throw new IllegalArgumentException(("Incorrect state. Total children " + i + ". Reusable children " + this.q + ". Precomposed children " + this.r).toString());
        }
        HashMap map2 = this.m;
        if (map2.size() == this.r) {
            return;
        }
        throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.r + ". Map size " + map2.size()).toString());
    }

    @Override // defpackage.cj
    public final void c() {
        d(true);
    }

    public final void d(boolean z) {
        this.r = 0;
        this.m.clear();
        l80 l80Var = this.d;
        int i = ((im0) l80Var.p()).d.f;
        if (this.q != i) {
            this.q = i;
            r51 r51VarM = en0.m();
            ex exVarF = r51VarM != null ? r51VarM.f() : null;
            r51 r51VarS = en0.s(r51VarM);
            for (int i2 = 0; i2 < i; i2++) {
                try {
                    l80 l80Var2 = (l80) ((im0) l80Var.p()).get(i2);
                    t80 t80Var = (t80) this.i.get(l80Var2);
                    if (t80Var != null && ((Boolean) t80Var.f.getValue()).booleanValue()) {
                        s80 s80Var = l80Var2.C;
                        r80 r80Var = s80Var.r;
                        LayoutNode$UsageByParent layoutNode$UsageByParent = LayoutNode$UsageByParent.f;
                        r80Var.n = layoutNode$UsageByParent;
                        q80 q80Var = s80Var.s;
                        if (q80Var != null) {
                            q80Var.l = layoutNode$UsageByParent;
                        }
                        if (z) {
                            yj yjVar = t80Var.c;
                            if (yjVar != null) {
                                yjVar.k();
                            }
                            t80Var.f = wk0.E(Boolean.FALSE, d2.M);
                        } else {
                            t80Var.f.setValue(Boolean.FALSE);
                        }
                        t80Var.a = wi0.h;
                    }
                } catch (Throwable th) {
                    en0.A(r51VarM, r51VarS, exVarF);
                    throw th;
                }
            }
            en0.A(r51VarM, r51VarS, exVarF);
            this.j.clear();
        }
        b();
    }

    @Override // defpackage.cj
    public final void e() {
        d(false);
    }

    @Override // defpackage.cj
    public final void f() {
        l80 l80Var = this.d;
        l80Var.o = true;
        HashMap map = this.i;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            yj yjVar = ((t80) it.next()).c;
            if (yjVar != null) {
                yjVar.l();
            }
        }
        l80Var.K();
        l80Var.o = false;
        map.clear();
        this.j.clear();
        this.r = 0;
        this.q = 0;
        this.m.clear();
        b();
    }

    public final o81 g(Object obj, gx gxVar) {
        l80 l80Var = this.d;
        if (!l80Var.D()) {
            return new z80();
        }
        b();
        if (!this.j.containsKey(obj)) {
            this.o.remove(obj);
            HashMap map = this.m;
            Object objJ = map.get(obj);
            if (objJ == null) {
                objJ = j(obj);
                if (objJ != null) {
                    int iJ = ((im0) l80Var.p()).d.j(objJ);
                    int i = ((im0) l80Var.p()).d.f;
                    l80Var.o = true;
                    l80Var.H(iJ, i, 1);
                    l80Var.o = false;
                    this.r++;
                } else {
                    int i2 = ((im0) l80Var.p()).d.f;
                    l80 l80Var2 = new l80(2, 0, true);
                    l80Var.o = true;
                    l80Var.x(i2, l80Var2);
                    l80Var.o = false;
                    this.r++;
                    objJ = l80Var2;
                }
                map.put(obj, objJ);
            }
            h((l80) objJ, obj, gxVar);
        }
        return new a90(this, obj);
    }

    public final void h(l80 l80Var, Object obj, gx gxVar) {
        boolean z;
        HashMap map = this.i;
        Object obj2 = map.get(l80Var);
        Object obj3 = obj2;
        if (obj2 == null) {
            ri riVar = zi.a;
            t80 t80Var = new t80();
            t80Var.a = obj;
            t80Var.b = riVar;
            t80Var.c = null;
            t80Var.f = wk0.E(Boolean.TRUE, d2.M);
            map.put(l80Var, t80Var);
            obj3 = t80Var;
        }
        t80 t80Var2 = (t80) obj3;
        yj yjVar = t80Var2.c;
        if (yjVar != null) {
            synchronized (yjVar.g) {
                z = ((am0) yjVar.q.e).e > 0;
            }
        } else {
            z = true;
        }
        if (t80Var2.b != gxVar || z || t80Var2.d) {
            t80Var2.b = gxVar;
            r51 r51VarM = en0.m();
            ex exVarF = r51VarM != null ? r51VarM.f() : null;
            r51 r51VarS = en0.s(r51VarM);
            try {
                l80 l80Var2 = this.d;
                l80Var2.o = true;
                gx gxVar2 = t80Var2.b;
                yj yjVar2 = t80Var2.c;
                vj vjVar = this.e;
                if (vjVar == null) {
                    throw new IllegalStateException("parent composition reference not set");
                }
                t80Var2.c = i(yjVar2, l80Var, t80Var2.e, vjVar, new ri(-1750409193, new rp(1, t80Var2, gxVar2), true));
                t80Var2.e = false;
                l80Var2.o = false;
                en0.A(r51VarM, r51VarS, exVarF);
                t80Var2.d = false;
            } catch (Throwable th) {
                en0.A(r51VarM, r51VarS, exVarF);
                throw th;
            }
        }
    }

    public final l80 j(Object obj) {
        HashMap map;
        int i;
        if (this.q == 0) {
            return null;
        }
        l80 l80Var = this.d;
        int i2 = ((im0) l80Var.p()).d.f - this.r;
        int i3 = i2 - this.q;
        int i4 = i2 - 1;
        int i5 = i4;
        while (true) {
            map = this.i;
            if (i5 < i3) {
                i = -1;
                break;
            }
            Object obj2 = map.get((l80) ((im0) l80Var.p()).get(i5));
            g60.s(obj2);
            if (g60.p(((t80) obj2).a, obj)) {
                i = i5;
                break;
            }
            i5--;
        }
        if (i == -1) {
            while (true) {
                if (i4 < i3) {
                    i5 = i4;
                    break;
                }
                Object obj3 = map.get((l80) ((im0) l80Var.p()).get(i4));
                g60.s(obj3);
                t80 t80Var = (t80) obj3;
                Object obj4 = t80Var.a;
                if (obj4 != wi0.h) {
                    p90 p90Var = (p90) this.f.e;
                    if (!g60.p(p90Var.b(obj), p90Var.b(obj4))) {
                        i4--;
                    }
                }
                t80Var.a = obj;
                i5 = i4;
                i = i5;
                break;
            }
        }
        if (i == -1) {
            return null;
        }
        if (i5 != i3) {
            l80Var.o = true;
            l80Var.H(i5, i3, 1);
            l80Var.o = false;
        }
        this.q--;
        l80 l80Var2 = (l80) ((im0) l80Var.p()).get(i3);
        Object obj5 = map.get(l80Var2);
        g60.s(obj5);
        t80 t80Var2 = (t80) obj5;
        t80Var2.f = wk0.E(Boolean.TRUE, d2.M);
        t80Var2.e = true;
        t80Var2.d = true;
        return l80Var2;
    }
}
