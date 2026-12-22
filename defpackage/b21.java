package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b21 {
    public final ok0 a;
    public final boolean b;
    public final l80 c;
    public final x11 d;
    public boolean e;
    public b21 f;
    public final int g;

    public b21(ok0 ok0Var, boolean z, l80 l80Var, x11 x11Var) {
        this.a = ok0Var;
        this.b = z;
        this.c = l80Var;
        this.d = x11Var;
        this.g = l80Var.e;
    }

    public static /* synthetic */ List h(b21 b21Var, boolean z, int i) {
        boolean z2 = (i & 1) != 0 ? !b21Var.b : false;
        if ((i & 2) != 0) {
            z = false;
        }
        return b21Var.g(z2, z, false);
    }

    public final b21 a(hy0 hy0Var, ex exVar) {
        x11 x11Var = new x11();
        x11Var.e = false;
        x11Var.f = false;
        exVar.g(x11Var);
        b21 b21Var = new b21(new a21(exVar), false, new l80(this.g + (hy0Var != null ? 1000000000 : 2000000000), true), x11Var);
        b21Var.e = true;
        b21Var.f = this;
        return b21Var;
    }

    public final void b(l80 l80Var, ArrayList arrayList, boolean z) {
        lm0 lm0VarU = l80Var.u();
        int i = lm0VarU.f;
        if (i > 0) {
            Object[] objArr = lm0VarU.d;
            int i2 = 0;
            do {
                l80 l80Var2 = (l80) objArr[i2];
                if (l80Var2.D() && (z || !l80Var2.L)) {
                    if (l80Var2.B.f(8)) {
                        arrayList.add(k2.a(l80Var2, this.b));
                    } else {
                        b(l80Var2, arrayList, z);
                    }
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final un0 c() {
        if (this.e) {
            b21 b21VarJ = j();
            if (b21VarJ != null) {
                return b21VarJ.c();
            }
            return null;
        }
        mn mnVarU = k2.u(this.c);
        if (mnVarU == null) {
            mnVarU = this.a;
        }
        return g60.S(mnVarU, 8);
    }

    public final void d(List list) {
        List listN = n(false, false);
        int size = listN.size();
        for (int i = 0; i < size; i++) {
            b21 b21Var = (b21) listN.get(i);
            if (b21Var.l()) {
                list.add(b21Var);
            } else if (!b21Var.d.f) {
                b21Var.d(list);
            }
        }
    }

    public final vv0 e() {
        un0 un0VarC = c();
        if (un0VarC != null) {
            if (!un0VarC.B0().p) {
                un0VarC = null;
            }
            if (un0VarC != null) {
                return wi0.D(un0VarC).q(un0VarC, true);
            }
        }
        return vv0.e;
    }

    public final vv0 f() {
        un0 un0VarC = c();
        if (un0VarC != null) {
            if (!un0VarC.B0().p) {
                un0VarC = null;
            }
            if (un0VarC != null) {
                return wi0.q(un0VarC);
            }
        }
        return vv0.e;
    }

    public final List g(boolean z, boolean z2, boolean z3) {
        if (!z && this.d.f) {
            return qr.d;
        }
        if (!l()) {
            return n(z2, z3);
        }
        ArrayList arrayList = new ArrayList();
        d(arrayList);
        return arrayList;
    }

    public final x11 i() {
        boolean zL = l();
        x11 x11Var = this.d;
        if (!zL) {
            return x11Var;
        }
        x11 x11Var2 = new x11();
        x11Var2.e = x11Var.e;
        x11Var2.f = x11Var.f;
        x11Var2.d.putAll(x11Var.d);
        m(x11Var2);
        return x11Var2;
    }

    public final b21 j() {
        l80 l80VarS;
        b21 b21Var = this.f;
        if (b21Var != null) {
            return b21Var;
        }
        l80 l80Var = this.c;
        boolean z = this.b;
        if (!z) {
            l80VarS = null;
            break;
        }
        yz0 yz0Var = yz0.s;
        l80VarS = l80Var.s();
        while (true) {
            if (l80VarS == null) {
                l80VarS = null;
                break;
            }
            if (((Boolean) yz0Var.g(l80VarS)).booleanValue()) {
                break;
            }
            l80VarS = l80VarS.s();
        }
        if (l80VarS == null) {
            for (l80 l80VarS2 = l80Var.s(); l80VarS2 != null; l80VarS2 = l80VarS2.s()) {
                if (l80VarS2.B.f(8)) {
                    l80VarS = l80VarS2;
                }
            }
            l80VarS = null;
        }
        if (l80VarS == null) {
            return null;
        }
        return k2.a(l80VarS, z);
    }

    public final x11 k() {
        return this.d;
    }

    public final boolean l() {
        return this.b && this.d.e;
    }

    public final void m(x11 x11Var) {
        if (this.d.f) {
            return;
        }
        List listN = n(false, false);
        int size = listN.size();
        for (int i = 0; i < size; i++) {
            b21 b21Var = (b21) listN.get(i);
            if (!b21Var.l()) {
                for (Map.Entry entry : b21Var.d.d.entrySet()) {
                    i21 i21Var = (i21) entry.getKey();
                    Object value = entry.getValue();
                    LinkedHashMap linkedHashMap = x11Var.d;
                    Object obj = linkedHashMap.get(i21Var);
                    g60.t(i21Var, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                    Object objF = i21Var.b.f(obj, value);
                    if (objF != null) {
                        linkedHashMap.put(i21Var, objF);
                    }
                }
                b21Var.m(x11Var);
            }
        }
    }

    public final List n(boolean z, boolean z2) {
        if (this.e) {
            return qr.d;
        }
        ArrayList arrayList = new ArrayList();
        b(this.c, arrayList, z2);
        if (z) {
            i21 i21Var = f21.q;
            x11 x11Var = this.d;
            LinkedHashMap linkedHashMap = x11Var.d;
            Object obj = linkedHashMap.get(i21Var);
            if (obj == null) {
                obj = null;
            }
            hy0 hy0Var = (hy0) obj;
            if (hy0Var != null && x11Var.e && !arrayList.isEmpty()) {
                arrayList.add(a(hy0Var, new we1(16, hy0Var)));
            }
            i21 i21Var2 = f21.a;
            if (linkedHashMap.containsKey(i21Var2) && !arrayList.isEmpty() && x11Var.e) {
                Object obj2 = linkedHashMap.get(i21Var2);
                if (obj2 == null) {
                    obj2 = null;
                }
                List list = (List) obj2;
                String str = list != null ? (String) lg.j0(list) : null;
                if (str != null) {
                    arrayList.add(0, a(null, new h2(27, str)));
                }
            }
        }
        return arrayList;
    }
}
